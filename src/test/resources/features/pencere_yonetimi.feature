# language: tr

@pencere_yonetimi
Özellik: Tarayıcı pencere yönetimi
  Kullanıcı yeni bir pencere açabilmeli ve
  ana pencereye güvenli şekilde dönebilmelidir.

  @UI27 @pozitif
  Senaryo: Yeni pencerenin açılması
    Diyelim ki kullanıcı pencere yönetimi sayfasındadır
    Eğer ki kullanıcı yeni pencere açarsa
    O zaman açık pencere sayısı 2 olmalıdır
    Eğer ki kullanıcı yeni pencereye geçerse
    O zaman pencere başlığı "New Window" olmalıdır

  @UI28 @pozitif
  Senaryo: Yeni pencerenin kapatılması
    Diyelim ki kullanıcı pencere yönetimi sayfasındadır
    Ve kullanıcı yeni pencere açmıştır
    Ve kullanıcı yeni pencereye geçmiştir
    Eğer ki kullanıcı yeni pencereyi kapatıp ana pencereye dönerse
    O zaman açık pencere sayısı 1 olmalıdır
    Ve pencere başlığı "Opening a new window" olmalıdır