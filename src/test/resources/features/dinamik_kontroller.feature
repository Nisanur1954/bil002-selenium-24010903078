# language: tr

@dinamik_kontroller
Özellik: Dinamik form kontrolleri
  Sayfadaki form elemanlarının dinamik olarak
  eklenmesi, kaldırılması, etkinleştirilmesi ve
  devre dışı bırakılması sağlanmalıdır.

  @UI13 @pozitif
  Senaryo: Checkbox elemanının kaldırılması
    Diyelim ki kullanıcı dinamik kontroller sayfasındadır
    Eğer ki kullanıcı checkbox elemanını kaldırırsa
    O zaman checkbox elemanı sayfadan kaldırılmalıdır
    Ve "It's gone!" checkbox durum mesajı görüntülenmelidir

  @UI14 @pozitif
  Senaryo: Checkbox elemanının yeniden eklenmesi
    Diyelim ki kullanıcı dinamik kontroller sayfasındadır
    Ve kullanıcı checkbox elemanını kaldırmıştır
    Eğer ki kullanıcı checkbox elemanını yeniden eklerse
    O zaman checkbox elemanı sayfada görünmelidir
    Ve "It's back!" checkbox durum mesajı görüntülenmelidir

  @UI15 @pozitif
  Senaryo: Metin alanının etkinleştirilmesi
    Diyelim ki kullanıcı dinamik kontroller sayfasındadır
    Ve metin alanı devre dışıdır
    Eğer ki kullanıcı metin alanını etkinleştirirse
    O zaman metin alanı etkin olmalıdır
    Ve "It's enabled!" metin alanı durum mesajı görüntülenmelidir
    Eğer ki kullanıcı metin alanına "Selenium Test" yazarsa
    O zaman metin alanının değeri "Selenium Test" olmalıdır

  @UI16 @pozitif
  Senaryo: Metin alanının devre dışı bırakılması
    Diyelim ki kullanıcı dinamik kontroller sayfasındadır
    Ve kullanıcı metin alanını etkinleştirmiştir
    Eğer ki kullanıcı metin alanını devre dışı bırakırsa
    O zaman metin alanı devre dışı olmalıdır
    Ve "It's disabled!" metin alanı durum mesajı görüntülenmelidir