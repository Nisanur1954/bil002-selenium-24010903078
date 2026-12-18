# language: tr

@dosya_yukleme
Özellik: Dosya yükleme işlemleri
  Kullanıcıların geçerli dosyaları yükleyebilmesi
  ve dosya seçmeden yükleme yapamaması sağlanmalıdır.

  @UI21 @pozitif
  Senaryo: Geçerli dosyanın başarıyla yüklenmesi
    Diyelim ki kullanıcı dosya yükleme sayfasındadır
    Eğer ki kullanıcı "ornek-dosya.txt" dosyasını seçerse
    Ve kullanıcı dosya yükleme işlemini başlatırsa
    O zaman dosya başarıyla yüklenmelidir
    Ve yüklenen dosyanın adı "ornek-dosya.txt" olmalıdır

  @UI22 @negatif
  Senaryo: Dosya seçmeden yükleme yapılması
    Diyelim ki kullanıcı dosya yükleme sayfasındadır
    Eğer ki kullanıcı dosya seçmeden yükleme yaparsa
    O zaman başarılı dosya yükleme gerçekleşmemelidir