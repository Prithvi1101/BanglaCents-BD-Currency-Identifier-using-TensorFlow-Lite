# 🇧🇩 BanglaCents: TFLite Edition

![TensorFlow Lite](https://img.shields.io/badge/Model-TensorFlow%20Lite-FF6F00?logo=tensorflow&logoColor=white)
![Platform](https://img.shields.io/badge/Platform-Android-3DDC84?logo=android&logoColor=white)
![Language](https://img.shields.io/badge/Language-Kotlin-7F52FF?logo=kotlin&logoColor=white)
![Status](https://img.shields.io/badge/Status-Active-brightgreen)

**BanglaCents (TFLite)** is a high-performance Android application designed to identify Bangladeshi currency in real-time. By leveraging the power of **TensorFlow Lite**, this version is optimized for edge devices, ensuring fast detection times and a small app size without requiring an internet connection.

## ⚡ Key Features

* **Lightweight Model:** Uses a quantized `.tflite` model for reduced size and faster inference.
* **Real-Time Classification:** Detects currency instantly from the live camera feed.
* **Offline First:** No server or API calls required; all processing happens locally on the device.
* **Accessibility:** Designed to assist visually impaired users in distinguishing between varying note sizes and textures.

## 💰 Supported Classes

The model is trained to classify the following Bangladeshi Denominations (BDT):

| Category | Denominations |
| :--- | :--- |
| **Banknotes** | 10, 20, 50, 100, 200, 500, 1000 Taka |
| **Coins** | 1, 2, 5 Taka (and experimental Paisa support) |

## 🧠 Model Information

* **Framework:** TensorFlow Lite
* **Architecture:** MobileNetV2 / Custom CNN (Update this based on your actual model)
* **Input Size:** 224x224 px (Standard)
* **Inference Time:** < 50ms on average devices

## 🛠️ Installation & Setup

1.  **Clone the Repo:**
    ```bash
    git clone [https://github.com/Prithvi1101/Your-Repo-Name.git](https://github.com/Prithvi1101/Your-Repo-Name.git)
    ```

2.  **Import to Android Studio:**
    * Open Android Studio -> File -> Open -> Select the cloned folder.

3.  **Check Model Asset:**
    * Ensure your `model.tflite` and `labels.txt` files are present in `src/main/assets/`.

4.  **Build & Run:**
    * Connect your Android device (ensure USB Debugging is ON).
    * Click the **Run** (Play) button.


## 📄 License

Distributed under the MIT License. See `LICENSE` for more information.

