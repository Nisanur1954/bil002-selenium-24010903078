# BIL002 - Selenium ve Cucumber Web Test Otomasyonu

**Öğrenci:** Nisanur Çelik  
**Öğrenci No:** 24010903078  
**Ders:** Yazılım Doğrulama ve Sınama  
**Proje:** Kısım 2 - Web Otomasyonu

## Test Edilen Uygulama

https://the-internet.herokuapp.com

The Internet uygulaması üzerinde Selenium WebDriver ve
Cucumber kullanılarak kullanıcı arayüzü testleri gerçekleştirilmiştir.

## Kullanılan Teknolojiler

- Java 17
- Apache Maven
- Selenium WebDriver 4.27.0
- Cucumber 7.18.1
- JUnit 5.10.3
- Page Object Model
- GitHub Actions

## Test Kapsamı

| Test Alanı | Senaryo Sayısı |
|---|---:|
| Kullanıcı kimlik doğrulama | 8 |
| Dinamik içerik yükleme | 4 |
| Dinamik form kontrolleri | 4 |
| Form elemanları | 4 |
| Dosya yükleme | 2 |
| JavaScript uyarıları | 4 |
| Pencere yönetimi | 2 |
| Veri tabloları | 2 |
| Toplam | 30 |

## Proje Yapısı

- `driver/`: WebDriver yönetimi
- `pages/`: Page Object Model sınıfları
- `stepdefs/`: Cucumber adım tanımları
- `hooks/`: Test başlangıç ve bitiş işlemleri
- `runner/`: Cucumber test çalıştırıcısı
- `features/`: Gherkin test senaryoları
- `testdata/`: Test veri dosyaları

## Testlerin Çalıştırılması

Java 17, Maven ve desteklenen tarayıcılardan biri
kurulu olmalıdır.

### Chrome

```bash
mvn clean test -Dbrowser=chrome
```

### Microsoft Edge

```bash
mvn clean test -Dbrowser=edge
```

Gerekirse yerel EdgeDriver yolu
`webdriver.edge.driver` parametresiyle belirtilebilir.

### Headless Mod

```bash
mvn clean test -Dbrowser=firefox -Dheadless=true
```

## Test Raporları

Test çalıştırıldıktan sonra aşağıdaki raporlar oluşturulur:

- `target/cucumber.html`
- `target/cucumber.json`
- `target/cucumber.xml`
- `target/surefire-reports/`

Başarısız senaryolarda ekran görüntüleri
`target/screenshots/` klasörüne kaydedilir.

Yerel test sonuçları `docs/test-sonuclari/`
klasöründe bulunmaktadır.

## CI/CD

GitHub Actions ile testler Ubuntu ortamında,
Java 17 ve Firefox Headless kullanılarak otomatik çalıştırılır.

Test raporları pipeline artifact olarak saklanır.

## Kısım 1 - BankAccount API

https://github.com/Nisanur1954/-bil002-bankaccount--24010903078-