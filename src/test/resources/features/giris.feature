# language: tr

@giris
Özellik: Kullanıcı kimlik doğrulama
  Kullanıcıların güvenli alana yalnızca geçerli
  kimlik bilgileriyle erişebilmesi sağlanmalıdır.

  @UI01 @pozitif
  Senaryo: Geçerli bilgilerle başarılı giriş
    Diyelim ki kullanıcı giriş sayfasındadır
    Eğer ki kullanıcı "tomsmith" kullanıcı adı ve "SuperSecretPassword!" şifresi ile giriş yaparsa
    O zaman kullanıcı güvenli sayfaya yönlendirilmelidir
    Ve "You logged into a secure area!" başarı mesajını görmelidir

  @negatif
  Senaryo taslağı: <testId> - Geçersiz bilgilerle giriş
    Diyelim ki kullanıcı giriş sayfasındadır
    Eğer ki kullanıcı "<kullaniciAdi>" kullanıcı adı ve "<sifre>" şifresi ile giriş yaparsa
    O zaman kullanıcı giriş sayfasında kalmalıdır
    Ve "<hataMesaji>" hata mesajını görmelidir

    Örnekler:
      | testId | kullaniciAdi | sifre                | hataMesaji                |
      | UI-02  | tomsmith     | WrongPassword123     | Your password is invalid! |
      | UI-03  | invaliduser  | SuperSecretPassword! | Your username is invalid! |
      | UI-04  |              | SuperSecretPassword! | Your username is invalid! |
      | UI-05  | tomsmith     |                      | Your password is invalid! |
      | UI-06  |              |                      | Your username is invalid! |

  @UI07 @pozitif
  Senaryo: Başarılı oturum kapatma
    Diyelim ki kullanıcı giriş sayfasındadır
    Ve kullanıcı "tomsmith" kullanıcı adı ve "SuperSecretPassword!" şifresi ile giriş yaparsa
    O zaman kullanıcı güvenli sayfaya yönlendirilmelidir
    Ve "You logged into a secure area!" başarı mesajını görmelidir
    Eğer ki kullanıcı oturumunu kapatırsa
    O zaman kullanıcı giriş sayfasında kalmalıdır
    Ve "You logged out of the secure area!" başarı mesajını görmelidir
    
  @UI08 @negatif
  Senaryo: Yetkisiz güvenli sayfa erişimi
    Diyelim ki kullanıcı oturum açmamıştır
    Eğer ki kullanıcı doğrudan güvenli sayfaya erişirse
    O zaman kullanıcı giriş sayfasında kalmalıdır
    Ve "You must login to view the secure area!" hata mesajını görmelidir