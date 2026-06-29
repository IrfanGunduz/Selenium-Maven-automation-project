# Selenium Maven Automation Project

Bu proje, Java, Maven, Selenium WebDriver ve TestNG kullanılarak hazırlanmış bir web test otomasyonu çalışmasıdır. Proje; web arayüzlerinde kullanılan temel kullanıcı aksiyonlarını otomatik test etmeyi, Page Object Model yaklaşımını uygulamayı ve tekrar kullanılabilir test altyapısı oluşturmayı hedefler.

> Proje aktif olarak geliştirilmektedir ve öğrenme sürecimin bir parçası olarak yeni senaryolarla genişletilmektedir.

## Kullanılan Teknolojiler

- Java 17
- Selenium WebDriver 4
- TestNG
- Maven
- Page Object Model
- ChromeDriver / Selenium Manager

## Proje Kapsamı

Projede iki farklı demo web sitesi üzerinde test otomasyonu pratikleri bulunmaktadır:

### Saucedemo Testleri

`https://www.saucedemo.com` üzerinde temel e-ticaret akışlarına yönelik testler yer alır.

- Hatalı kullanıcı girişi senaryosu
- Login sonrası Products sayfasının doğrulanması
- LoginPage ve ProductsPage için Page Object yapısı

### DemoQA Testleri

`https://demoqa.com` üzerinde farklı UI bileşenlerine yönelik otomasyon senaryoları bulunmaktadır.

- Checkbox seçme / kaldırma testi
- Radio button testi
- Dropdown ve multi-select işlemleri
- Date picker üzerinden tarih seçme
- Web table üzerinde veri güncelleme / doğrulama
- Link response doğrulama
- Alert metni doğrulama
- Modal dialog doğrulama
- JavaScript ile scroll ve click işlemleri
- Başarısız testlerde screenshot alma altyapısı

## Proje Yapısı

```text
src
├── main
│   └── java
│       ├── com.base
│       │   └── BasePage.java
│       ├── com.saucedemo.pages
│       ├── com.demoqa.pages
│       └── utilities
└── test
    └── java
        ├── part2.com.saucedemo
        └── part3_4.com.demo
```

## Öne Çıkan Yapılar

- Ortak işlemler için `BasePage` sınıfı
- Test hazırlık ve kapanış işlemleri için `BaseTest` sınıfları
- Sayfa aksiyonlarını ayırmak için Page Object Model kullanımı
- Explicit wait kullanımı
- JavaScript click / scroll yardımcı metotları
- Dropdown işlemleri için utility sınıfı
- Alert işlemleri için switch utility yapısı
- Test başarısız olduğunda screenshot alma mekanizması

## Kurulum

Projeyi klonlayın:

```bash
git clone https://github.com/IrfanGunduz/Selenium-Maven-automation-project.git
cd Selenium-Maven-automation-project
```

Bağımlılıkları yükleyin:

```bash
mvn clean install
```

Testleri çalıştırın:

```bash
mvn test
```

Testleri IntelliJ IDEA üzerinden ilgili TestNG test sınıflarını çalıştırarak da başlatabilirsiniz.

## Gereksinimler

- Java 17 veya üzeri
- Maven
- Google Chrome
- İnternet bağlantısı

## Geliştirme Planı

- README ve proje dokümantasyonunu geliştirmek
- Test senaryolarını artırmak
- Raporlama altyapısı eklemek
- Test verilerini daha merkezi yönetmek
- CI/CD entegrasyonu eklemek

## Not

Bu proje, Selenium WebDriver ile web otomasyonu pratiği yapmak ve test otomasyon framework mantığını geliştirmek amacıyla hazırlanmıştır.
