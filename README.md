<div align="center">

# 📒 Grama Khata

**Digital Bookkeeping for Small Businesses**

*Replacing the traditional Khata book with a simple, offline-first Android app*

![Kotlin](https://img.shields.io/badge/Kotlin-7F52FF?style=for-the-badge&logo=kotlin&logoColor=white)
![Android](https://img.shields.io/badge/Android-3DDC84?style=for-the-badge&logo=android&logoColor=white)
![Room](https://img.shields.io/badge/Room_DB-4285F4?style=for-the-badge&logo=google&logoColor=white)
![MVVM](https://img.shields.io/badge/MVVM-Architecture-orange?style=for-the-badge)

</div>

---

## 📌 About the Project

**Grama Khata** is a lightweight Android application built for small shopkeepers, local vendors, and rural businesses to digitally manage customer dues and bookkeeping records.

Traditional *Khata/Udhaar* books are prone to:
- Calculation errors and manual mistakes
- Record loss or damage
- Difficulty tracking pending dues over time

Grama Khata digitizes this process into a clean, intuitive offline solution — no internet required.

---

## ✨ Features

| Feature | Description |
|---|---|
| 👤 Customer Management | Add and manage customer profiles |
| 💳 Credit & Payment Tracking | Record dues and payments easily |
| 🔢 Auto Balance Calculation | Instantly updated balance on every transaction |
| 📲 WhatsApp & SMS Reminders | Send payment reminders with one tap |
| 🔌 Offline-First | Fully functional without internet using Room DB |
| 📜 Transaction History | View complete history per customer |
| 🔍 Search | Quickly find customers or records |

---

## 🛠️ Tech Stack

- **Language:** Kotlin
- **UI:** XML Layouts, RecyclerView
- **Architecture:** MVVM (Model-View-ViewModel)
- **Database:** Room (SQLite abstraction)
- **State Management:** LiveData & ViewModel
- **Communication:** Android Intents (WhatsApp / SMS)
- **IDE:** Android Studio

---

## 📱 Screenshots

<table>
  <tr>
    <td align="center"><b>Dashboard</b></td>
    <td align="center"><b>Add Customer</b></td>
    <td align="center"><b>Customer Details</b></td>
  </tr>
  <tr>
    <td><img src="screenshots/dashboard.png" width="220"/></td>
    <td><img src="screenshots/add_customer.png" width="220"/></td>
    <td><img src="screenshots/customer_details.png" width="220"/></td>
  </tr>
</table>

---

## 🏗️ Architecture

The app follows **MVVM (Model-View-ViewModel)** architecture for clean separation of concerns:
UI Layer (Activities/Fragments)
↕ observes LiveData
ViewModel Layer
↕ calls repository
Repository Layer
↕
Room Database (Local SQLite)

---

## 🚀 Getting Started

### Prerequisites
- Android Studio (Hedgehog or later recommended)
- Android SDK 24+
- Kotlin 1.9+

### Installation

```bash
# Clone the repository
git clone https://github.com/YOUR_USERNAME/grama-khata.git

# Open in Android Studio
# File → Open → select the project folder

# Build and run on emulator or physical device
```

---

## 🔮 Roadmap

- [ ] Cloud Backup
- [ ] PDF Export of statements
- [ ] UPI Payment Integration
- [ ] Analytics Dashboard
- [ ] Multi-language Support (Kannada, Hindi, Tamil, etc.)

---

## 👩‍💻 Developer

**Amrutha M**
Dept. of CSE (AI & ML)
JSS Academy of Technical Education, Bengaluru

---

## 📄 License

This project is open source and available under the [MIT License](LICENSE).
