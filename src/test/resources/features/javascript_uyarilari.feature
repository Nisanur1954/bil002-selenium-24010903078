# language: tr

@javascript_uyarilari
Özellik: JavaScript uyarı pencereleri
  Kullanıcıların JavaScript iletişim pencereleriyle
  doğru şekilde etkileşim kurabilmesi sağlanmalıdır.

  @UI23 @pozitif
  Senaryo: Alert penceresinin onaylanması
    Diyelim ki kullanıcı JavaScript uyarıları sayfasındadır
    Eğer ki kullanıcı Alert penceresini açarsa
    O zaman uyarı metni "I am a JS Alert" olmalıdır
    Eğer ki kullanıcı uyarıyı onaylarsa
    O zaman JavaScript işlem sonucu "You successfully clicked an alert" olmalıdır

  @UI24 @pozitif
  Senaryo: Confirm penceresinin onaylanması
    Diyelim ki kullanıcı JavaScript uyarıları sayfasındadır
    Eğer ki kullanıcı Confirm penceresini açarsa
    O zaman uyarı metni "I am a JS Confirm" olmalıdır
    Eğer ki kullanıcı uyarıyı onaylarsa
    O zaman JavaScript işlem sonucu "You clicked: Ok" olmalıdır

  @UI25
  Senaryo: Confirm penceresinin iptal edilmesi
    Diyelim ki kullanıcı JavaScript uyarıları sayfasındadır
    Eğer ki kullanıcı Confirm penceresini açarsa
    O zaman uyarı metni "I am a JS Confirm" olmalıdır
    Eğer ki kullanıcı uyarıyı iptal ederse
    O zaman JavaScript işlem sonucu "You clicked: Cancel" olmalıdır

  @UI26 @pozitif
  Senaryo: Prompt penceresine metin girilmesi
    Diyelim ki kullanıcı JavaScript uyarıları sayfasındadır
    Eğer ki kullanıcı Prompt penceresini açarsa
    O zaman uyarı metni "I am a JS prompt" olmalıdır
    Eğer ki kullanıcı Prompt penceresine "BIL002 Selenium Testi" yazıp onaylarsa
    O zaman JavaScript işlem sonucu "You entered: BIL002 Selenium Testi" olmalıdır