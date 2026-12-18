# language: tr

@form_elemanlari
Özellik: Form elemanlarının kontrolü
  Kullanıcıların onay kutularını ve açılır menüleri
  doğru şekilde kullanabilmesi sağlanmalıdır.

  @UI17
  Senaryo: Checkbox başlangıç durumlarının doğrulanması
    Diyelim ki kullanıcı checkbox sayfasındadır
    O zaman 1 numaralı checkbox seçili olmamalıdır
    Ve 2 numaralı checkbox seçili olmalıdır

  @UI18 @pozitif
  Senaryo: Checkbox seçim durumlarının değiştirilmesi
    Diyelim ki kullanıcı checkbox sayfasındadır
    Eğer ki kullanıcı 1 numaralı checkbox elemanını seçerse
    Ve kullanıcı 2 numaralı checkbox elemanının seçimini kaldırırsa
    O zaman 1 numaralı checkbox seçili olmalıdır
    Ve 2 numaralı checkbox seçili olmamalıdır

  @pozitif
  Senaryo taslağı: <testId> - Açılır menüden seçenek seçilmesi
    Diyelim ki kullanıcı dropdown sayfasındadır
    Eğer ki kullanıcı açılır menüden "<secenek>" seçeneğini seçerse
    O zaman seçili menü seçeneği "<secenek>" olmalıdır
    Ve seçili menü değeri "<deger>" olmalıdır

    Örnekler:
      | testId | secenek  | deger |
      | UI-19  | Option 1 | 1     |
      | UI-20  | Option 2 | 2     |