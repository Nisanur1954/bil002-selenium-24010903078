# language: tr

@tablo
Özellik: Tablo verilerinin doğrulanması
  Kullanıcılar tablodaki müşteri bilgilerini
  doğru görüntüleyebilmeli ve kayıtları sıralayabilmelidir.

  @UI29 @pozitif
  Senaryo: Müşteri bilgilerinin doğrulanması
    Diyelim ki kullanıcı veri tabloları sayfasındadır
    O zaman "jsmith@gmail.com" e-posta adresli müşterinin adı "John" olmalıdır
    Ve "jsmith@gmail.com" e-posta adresli müşterinin soyadı "Smith" olmalıdır
    Ve "jsmith@gmail.com" e-posta adresli müşterinin borç tutarı "$50.00" olmalıdır

  @UI30 @pozitif
  Senaryo: Müşterilerin soyadına göre sıralanması
    Diyelim ki kullanıcı veri tabloları sayfasındadır
    Eğer ki kullanıcı soyadı sütununa tıklarsa
    O zaman müşteriler artan alfabetik sırada görüntülenmelidir
    Eğer ki kullanıcı soyadı sütununa tekrar tıklarsa
    O zaman müşteriler azalan alfabetik sırada görüntülenmelidir