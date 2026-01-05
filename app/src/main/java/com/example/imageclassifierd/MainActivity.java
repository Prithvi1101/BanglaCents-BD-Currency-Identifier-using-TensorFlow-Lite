package com.example.imageclassifierd;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import org.tensorflow.lite.Interpreter;
import org.tensorflow.lite.support.tensorbuffer.TensorBuffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.MappedByteBuffer;
import java.nio.channels.FileChannel;
import android.content.res.AssetFileDescriptor;

public class MainActivity extends AppCompatActivity {

    private Interpreter tflite;
    private ImageView imageView;
    private TextView resultTextView;
    private Button captureButton;

    // TensorFlow Lite model file
    private static final int IMAGE_SIZE = 224; // Model input size

    // Method to load the model from the assets folder
    private MappedByteBuffer loadModelFile() throws IOException {
        AssetFileDescriptor fileDescriptor = this.getAssets().openFd("model_unquant.tflite"); // Model file in assets folder
        FileInputStream inputStream = new FileInputStream(fileDescriptor.getFileDescriptor());
        FileChannel fileChannel = inputStream.getChannel();
        long startOffset = fileDescriptor.getStartOffset();
        long declaredLength = fileDescriptor.getDeclaredLength();
        return fileChannel.map(FileChannel.MapMode.READ_ONLY, startOffset, declaredLength);
    }

    // Initialize the TensorFlow Lite interpreter
    private void initializeInterpreter() {
        try {
            MappedByteBuffer model = loadModelFile();
            tflite = new Interpreter(model);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    // Method to classify the image
    private void classifyImage(Bitmap bitmap) {
        try {
            // Resize the bitmap to match model input size (224x224)
            Bitmap resizedBitmap = Bitmap.createScaledBitmap(bitmap, IMAGE_SIZE, IMAGE_SIZE, false);

            // Convert the bitmap into a ByteBuffer
            ByteBuffer byteBuffer = ByteBuffer.allocateDirect(4 * IMAGE_SIZE * IMAGE_SIZE * 3);
            byteBuffer.order(ByteOrder.nativeOrder());

            int[] intValues = new int[IMAGE_SIZE * IMAGE_SIZE];
            resizedBitmap.getPixels(intValues, 0, resizedBitmap.getWidth(), 0, 0, resizedBitmap.getWidth(), resizedBitmap.getHeight());

            // Fill ByteBuffer with pixel data
            int pixel = 0;
            for (int i = 0; i < IMAGE_SIZE; i++) {
                for (int j = 0; j < IMAGE_SIZE; j++) {
                    int val = intValues[pixel++];
                    byteBuffer.putFloat(((val >> 16) & 0xFF) * (1.f / 255.f));  // Red channel
                    byteBuffer.putFloat(((val >> 8) & 0xFF) * (1.f / 255.f));   // Green channel
                    byteBuffer.putFloat((val & 0xFF) * (1.f / 255.f));          // Blue channel
                }
            }

            // Create a TensorBuffer for input and output
            TensorBuffer inputBuffer = TensorBuffer.createFixedSize(new int[]{1, IMAGE_SIZE, IMAGE_SIZE, 3}, org.tensorflow.lite.DataType.FLOAT32);
            inputBuffer.loadBuffer(byteBuffer);

            TensorBuffer outputBuffer = TensorBuffer.createFixedSize(new int[]{1, 2}, org.tensorflow.lite.DataType.FLOAT32); // Assuming binary classification (2 classes)

            // Run inference
            tflite.run(inputBuffer.getBuffer(), outputBuffer.getBuffer());

            // Get the classification results
            float[] confidences = outputBuffer.getFloatArray();
            int maxPos = 0;
            float maxConfidence = 0;
            for (int i = 0; i < confidences.length; i++) {
                if (confidences[i] > maxConfidence) {
                    maxConfidence = confidences[i];
                    maxPos = i;
                }
            }

            // Show result in TextView
            String[] classes = {"1_taka", "2_taka", "5_taka", "10_taka", "20_taka", "50_taka", "100_taka", "200_taka", "500_taka", "1000_taka", "1_coin", "2_coin", "5_coin"};
            resultTextView.setText(classes[maxPos] + ": " + (maxConfidence * 100) + "%");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    // Method to open camera for capturing image
    private void openCamera() {
        // Check if the camera permission is granted
        if (checkSelfPermission(Manifest.permission.CAMERA) == PackageManager.PERMISSION_GRANTED) {
            Intent cameraIntent = new Intent(MediaStore.ACTION_IMAGE_CAPTURE);
            startActivityForResult(cameraIntent, 1);
        } else {
            // Request camera permission if not granted
            requestPermissions(new String[]{Manifest.permission.CAMERA}, 100);
        }
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main); // Inflate the layout

        // Initialize UI components
        imageView = findViewById(R.id.imageView); // ImageView for displaying the captured image
        resultTextView = findViewById(R.id.result); // TextView for showing the classification result
        captureButton = findViewById(R.id.captureButton); // Button for capturing image

        // Initialize the TensorFlow Lite interpreter
        initializeInterpreter();

        // Set up the button to capture image
        captureButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                openCamera(); // Open camera when the button is clicked
            }
        });
    }

    // Handle the captured image result
    @Override
    public void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == 1 && resultCode == RESULT_OK) {
            // Get the captured image (Bitmap)
            Bitmap image = (Bitmap) data.getExtras().get("data");
            imageView.setImageBitmap(image); // Display the captured image

            // Classify the image
            classifyImage(image);
        }
    }
}
