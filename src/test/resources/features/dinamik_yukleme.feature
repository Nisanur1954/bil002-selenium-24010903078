# language: tr

@dinamik_yukleme
Özellik: Dinamik içerik yükleme
  Kullanıcı tarafından başlatılan dinamik içeriklerin
  doğru şekilde yüklenmesi ve görüntülenmesi sağlanmalıdır.

  @UI09
  Senaryo: Gizli elemanın başlangıç durumu
    Diyelim ki kullanıcı 1 numaralı dinamik yükleme sayfasındadır
    O zaman sonuç elemanı sayfada bulunmalıdır
    Ve sonuç metni görünür olmamalıdır

  @UI10 @pozitif
  Senaryo: Gizli elemanın görünür hale gelmesi
    Diyelim ki kullanıcı 1 numaralı dinamik yükleme sayfasındadır
    Eğer ki kullanıcı içerik yüklemeyi başlatırsa
    O zaman "Hello World!" sonuç metni görüntülenmelidir
    Ve yükleme göstergesi kaybolmalıdır

  @UI11
  Senaryo: Dinamik elemanın başlangıç durumu
    Diyelim ki kullanıcı 2 numaralı dinamik yükleme sayfasındadır
    O zaman sonuç elemanı sayfada bulunmamalıdır

  @UI12 @pozitif
  Senaryo: Dinamik elemanın sonradan oluşturulması
    Diyelim ki kullanıcı 2 numaralı dinamik yükleme sayfasındadır
    Eğer ki kullanıcı içerik yüklemeyi başlatırsa
    O zaman "Hello World!" sonuç metni görüntülenmelidir
    Ve yükleme göstergesi kaybolmalıdır