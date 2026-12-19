# CepKit

**Günlük kullanım için modüler mini uygulamalar.**

CepKit, farklı amaçlara yönelik pratik mini uygulamaları tek bir platformda bir araya getiren modüler bir Aşamalı Web Uygulamasıdır (PWA). Mobil cihazlarda ve masaüstü tarayıcılarda kullanılabilir.

## Uygulamalar

### 1. Mesai Sayacı

Çalışma sürelerini takip etmek ve mesai kayıtlarını yönetmek için geliştirilmiş bir uygulamadır.

### 2. Zikirmatik

Farklı sayım hedefleri belirlemeye, sayım yapmaya ve istatistikleri takip etmeye imkân sağlayan dijital sayaç uygulamasıdır.

## Özellikler

- **Modüler yapı:** Her uygulama ayrı bir HTML dosyasında çalışır.
- **Çevrimdışı kullanım:** Gerekli dosyalar önbelleğe alındıktan sonra internet bağlantısı olmadan kullanılabilir.
- **PWA desteği:** Desteklenen tarayıcılardan ana ekrana eklenebilir.
- **Otomatik güncelleme:** Güncellemeler GitHub Pages üzerinden yayınlanır.
- **Yerel veri saklama:** Uygulama verileri tarayıcının yerel depolama alanında tutulur.
- **Mobil uyumlu arayüz:** Mobil cihazlar ve masaüstü tarayıcılar için tasarlanmıştır.

## Veri Saklama ve Gizlilik

CepKit, uygulama verilerini tarayıcının `localStorage` alanında yerel olarak saklar.

Kullanılan veri anahtarları:

- Mesai Sayacı: `mesai-sayaci-v7`
- Zikirmatik: `zikirmatik_2_2_0`

Veriler otomatik olarak sunucuya gönderilmez veya cihazlar arasında eşitlenmez. Tarayıcı ya da site verilerinin temizlenmesi kayıtların kaybolmasına neden olabilir. Bu nedenle önemli verilerin yedeklenmesi önerilir.

## Çevrimdışı Kullanım

CepKit, Service Worker teknolojisiyle gerekli uygulama dosyalarını önbelleğe alır. İlk yükleme ve uygulama dosyalarının önbelleğe alınması için internet bağlantısı gerekir. Bu işlem tamamlandıktan sonra uygulamalar çevrimdışı kullanılabilir.

## Kurulum

Uygulamaya aşağıdaki bağlantı üzerinden erişilebilir:

https://omersaid18.github.io/mobil_uygulama_mesai_sayaci/

Android cihazlarda desteklenen tarayıcının menüsünden **Uygulamayı yükle** veya **Ana ekrana ekle** seçeneği kullanılabilir.

## Proje Yapısı

```text
CepKit/
├── index.html
├── apps/
│   ├── mesai-sayaci.html
│   └── zikirmatik.html
├── assets/
│   ├── logo.svg
│   ├── icon-192.png
│   └── icon-512.png
├── manifest.json
├── service-worker.js
├── README.md
└── LICENSE
```

## Platform Desteği

- Web tarayıcıları
- Android PWA
- Yerel iOS uygulaması bu sürüme dahil değildir.

## Sürüm

Mevcut kararlı sürüm: **v1.0.0**

## Lisans

Bu proje MIT Lisansı altında yayınlanmaktadır. Ayrıntılar için `LICENSE` dosyasına bakınız.

## Bağlantılar

- **Canlı Uygulama:** https://omersaid18.github.io/mobil_uygulama_mesai_sayaci/
- **GitHub Deposu:** https://github.com/omersaid18/mobil_uygulama_mesai_sayaci

---

# CepKit

**Modular mini applications for everyday use.**

CepKit is a modular Progressive Web App (PWA) that brings practical applications for different purposes together in one platform. It can be used on mobile devices and desktop browsers.

## Applications

### 1. Mesai Sayacı (Work Time Tracker)

An application designed to track working hours and manage work records.

### 2. Zikirmatik (Digital Counter)

A digital counting application that allows users to set different counting targets, keep count, and track statistics.

## Features

- **Modular architecture:** Each application runs as a separate HTML file.
- **Offline access:** Applications can be used without an internet connection after the required files have been cached.
- **PWA support:** Can be added to the home screen through supported browsers.
- **Automatic updates:** Updates are published through GitHub Pages.
- **Local data storage:** Application data is stored in the browser's local storage.
- **Responsive interface:** Designed for mobile devices and desktop browsers.

## Data Storage and Privacy

CepKit stores application data locally in the browser using `localStorage`.

Data storage keys:

- Mesai Sayacı: `mesai-sayaci-v7`
- Zikirmatik: `zikirmatik_2_2_0`

Data is not automatically sent to a server or synchronized between devices. Clearing browser or website data may result in the loss of stored records. Backing up important data is therefore recommended.

## Offline Usage

CepKit uses Service Worker technology to cache the required application files. An internet connection is required for the initial loading and caching of application files. Once this process is complete, the applications can be used offline.

## Installation

Access the application through the following link:

https://omersaid18.github.io/mobil_uygulama_mesai_sayaci/

On Android devices, select **Install app** or **Add to Home screen** from the menu of a supported browser.

## Project Structure

```text
CepKit/
├── index.html
├── apps/
│   ├── mesai-sayaci.html
│   └── zikirmatik.html
├── assets/
│   ├── logo.svg
│   ├── icon-192.png
│   └── icon-512.png
├── manifest.json
├── service-worker.js
├── README.md
└── LICENSE
```

## Platform Support

- Web browsers
- Android PWA
- A native iOS application is not included in this release.

## Version

Current stable release: **v1.0.0**

## License

This project is distributed under the MIT License. See the `LICENSE` file for details.

## Links

- **Live Application:** https://omersaid18.github.io/mobil_uygulama_mesai_sayaci/
- **GitHub Repository:** https://github.com/omersaid18/mobil_uygulama_mesai_sayaci/
