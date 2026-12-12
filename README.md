# CepKit

CepKit, GitHub Pages üzerinde çalışacak şekilde hazırlanan modüler bir mobil PWA'dır. Ana ekrandan Mesai Sayacı ve Zikirmatik uygulamalarına erişilir.

## Uygulamalar
- **Mesai Sayacı:** Önceki Mesai Sayacı v7.6.2 kaynak kodu korunmuştur.
- **Zikirmatik:** Zikirmatik v2.4.1 kaynak kodu korunmuştur.

## Veri güvenliği ve geçiş
Her iki uygulama da tarayıcının yerel depolamasını kullanır. Mesai Sayacı'nın mevcut `__ms` anahtarı ve Zikirmatik'in `zikirmatik_2_2_0` anahtarı değiştirilmemiştir. Bu nedenle aynı GitHub Pages adresinde ve aynı tarayıcı verileriyle çalıştırıldığında mevcut kayıtların korunması hedeflenmiştir. Yayına almadan önce mevcut verilerin uygulama içi yedeklerinin alınması önerilir.

## Yayınlama
Depodaki dosyaları mevcut GitHub Pages deposunun kök dizinine yükleyin. `index.html`, `manifest.json`, `service-worker.js`, `assets/` ve `apps/` aynı dizin seviyesinde bulunmalıdır. Depo adı ve Pages adresi bu geçiş sırasında değiştirilmemelidir.

## Çevrimdışı kullanım
Service worker ana sayfayı, iki uygulamayı ve ikonları önbelleğe alır. İlk çevrimiçi açılıştan sonra uygulamalar çevrimdışı kullanılabilir. Yeni sürüm yayımlandığında internet bağlantısıyla uygulamayı yeniden açın.

## License
MIT
