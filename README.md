# Mesai Sayacı

**Mesai Sayacı**, çalışma sürelerini ve mesai kayıtlarını takip etmek için geliştirilmiş, mobil cihazlarda kullanılabilen web tabanlı bir uygulamadır.

Uygulama, Progressive Web App (PWA) teknolojisi sayesinde Android ve iOS cihazların ana ekranına eklenebilir. İlk yüklemeden sonra internet bağlantısı olmadan da kullanılabilir.

**Uygulamayı aç:**  
https://omersaid18.github.io/mobil_uygulama_mesai_sayaci/

## 🇹🇷 Türkçe

### Özellikler

- Mesai kayıtlarını takip etme
- Mobil cihazlarda uygulama benzeri kullanım
- Ana ekrana eklenebilme
- İnternet bağlantısı olmadan çalışma
- GitHub Pages üzerinden güncellenebilme
- Kullanıcı verilerinin cihazda saklanması
- Verilerin yedeklenmesi ve geri yüklenmesi

### Kurulum

**Android**
1. Uygulamayı Google Chrome üzerinden açın.
2. Tarayıcı menüsünden **Uygulamayı yükle** seçeneğini seçin.
3. Kurulumu onaylayın.
4. Uygulama ana ekranda görüntülenecektir.

**iOS**
1. Uygulamayı Safari üzerinden açın.
2. Paylaş simgesine dokunun.
3. **Ana Ekrana Ekle** seçeneğini seçin.
4. Ekleme işlemini onaylayın.

### Çevrimdışı Kullanım

Uygulama, Service Worker teknolojisiyle daha önce indirilen dosyaları önbellekte saklar.

İlk açılış ve gerekli dosyaların indirilmesinden sonra internet bağlantısı kesilse bile uygulama kullanılabilir.

### Güncelleme Sistemi

Uygulamanın dosyaları GitHub Pages üzerinde barındırılır.

Yeni bir sürüm GitHub deposuna yüklendiğinde uygulama, internet bağlantısı bulunduğunda güncel dosyaları sunucudan alarak önbelleğini yeniler. Güncellemenin alınması için uygulamayı yenilemek veya kapatıp yeniden açmak gerekebilir.

### Verilerin Saklanması

Kullanıcı verileri cihazdaki tarayıcı depolama alanında (`localStorage`) tutulur.

- Veriler otomatik olarak GitHub'a gönderilmez.
- Uygulama güncellemeleri normal koşullarda kayıtlı verileri silmez.
- Tarayıcı verilerinin temizlenmesi veya uygulama verilerinin silinmesi kayıtların kaybolmasına neden olabilir.
- Farklı cihazlarda kayıtlar otomatik olarak eşitlenmez.

### Yedekleme ve Geri Yükleme

Cihaz değişikliği veya veri kaybı ihtimaline karşı uygulamadaki yedekleme ve dışa aktarma özelliklerinin kullanılması önerilir.

Yedek dosyası güvenli bir konumda saklanmalıdır. Yeni bir cihazda veya tarayıcıda uygulamanın içe aktarma özelliğiyle geri yükleme yapılabilir.

## 🇬🇧 English

### Overview

**Mesai Sayacı** is a web-based application designed to track working hours and work records.

It uses Progressive Web App (PWA) technology, allowing installation on Android and iOS home screens. After the required files have been downloaded, the application can also work offline.

**Open the application:**  
https://omersaid18.github.io/mobil_uygulama_mesai_sayaci/

### Features

- Work-hour tracking
- App-like experience on mobile devices
- Home screen installation
- Offline functionality
- Updates through GitHub Pages
- Local storage of user data
- Data backup and restoration

### Installation

**Android**
1. Open the application in Google Chrome.
2. Open the browser menu and select **Install app**.
3. Confirm the installation.
4. The application will appear on your home screen.

**iOS**
1. Open the application in Safari.
2. Tap the Share button.
3. Select **Add to Home Screen**.
4. Confirm the installation.

### Offline Usage

The application uses a Service Worker to cache previously downloaded files.

Once the application has been opened and the required files have been cached, it can continue working without an internet connection.

### Update Mechanism

The application files are hosted on GitHub Pages.

When a new version is published to the GitHub repository, the application can retrieve the updated files when an internet connection is available. You may need to refresh or reopen the application to receive the update.

### Data Storage

User data is stored locally in the browser's `localStorage`.

- User data is not automatically uploaded to GitHub.
- Application updates do not normally erase saved records.
- Clearing browser storage or application data may result in data loss.
- Data is not automatically synchronized between different devices.

### Backup and Restore

Users are encouraged to use the application's backup and export features to prevent data loss.

Backup files should be stored in a secure location. They can be restored on another device or browser using the application's import functionality.


---

**Hosting:** GitHub Pages  
**Application type:** Progressive Web App (PWA)  
**Storage:** Browser localStorage  
**Offline support:** Service Worker

License: MIT
