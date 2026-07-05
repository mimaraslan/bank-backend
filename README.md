# Yapay Zekâ Bank Projesi — Backend

Spring Boot ile geliştirilen REST API. `Account` (hesap) ve `Ledger` (defter) modelleri için tam CRUD işlemleri sunar.

Web arayüzü kardeş projede bulunur: [`../bank-frontend`](../bank-frontend) (Next.js + Ant Design).

## Çalışma Alanı

```
ai/
├── bank-backend/     # Bu repo — Spring Boot API (port 8080)
└── bank-frontend/  # Next.js web arayüzü (port 3000)
```

## Teknoloji Yığını

- Java 17
- Spring Boot 4.1.0
- Gradle (wrapper repoya dahil — `gradlew` / `gradlew.bat` kullanın)
- Spring Web MVC, Spring Data JPA, Spring Actuator
- PostgreSQL
- springdoc-openapi (Swagger UI)
- BCrypt ile şifre hashleme
- CORS (`localhost:3000` için frontend erişimi)
- Test: JUnit 5 (JUnit Platform)

## Ön Koşullar

- **PostgreSQL** çalışıyor olmalı
- `bankdb` veritabanı oluşturulmuş olmalı
- Bağlantı bilgileri [`src/main/resources/application.properties`](src/main/resources/application.properties) içinde tanımlıdır:
  - URL: `jdbc:postgresql://localhost:5432/bankdb`
  - Kullanıcı: `postgres`
  - Parola: `123456789`

## Çalıştırma

Windows üzerinde `gradlew.bat` (PowerShell) veya `./gradlew` (Bash) kullanın.

```powershell
gradlew.bat build      # derleme + testler
gradlew.bat bootRun    # uygulamayı yerelde çalıştırır
gradlew.bat test       # tüm testleri çalıştırır
```

Uygulama varsayılan olarak **8080** portunda ayağa kalkar.

### Tam yığın (backend + frontend)

1. PostgreSQL'i başlatın ve `bankdb` veritabanının hazır olduğundan emin olun.
2. Backend: bu dizinde `gradlew.bat bootRun`
3. Frontend: kardeş dizinde `npm install` ve `npm run dev`

```powershell
# Terminal 1 — backend
cd bank-backend
gradlew.bat bootRun

# Terminal 2 — frontend
cd ..\bank-frontend
npm install
npm run dev
```

- API: http://localhost:8080
- Web arayüzü: http://localhost:3000/accounts

Frontend, `NEXT_PUBLIC_API_BASE_URL` ortam değişkeni ile backend'e bağlanır (varsayılan: `http://localhost:8080`). Ayrıntılar için [`../bank-frontend/README.md`](../bank-frontend/README.md) dosyasına bakın.

## REST API

Base path: `/accounts`

| Metod  | Endpoint           | Açıklama              | Yanıt   |
|--------|--------------------|-----------------------|---------|
| POST   | `/accounts`        | Yeni hesap oluştur    | 201     |
| GET    | `/accounts`        | Tüm hesapları listele | 200     |
| GET    | `/accounts/{id}`   | Hesap getir           | 200/404 |
| PUT    | `/accounts/{id}`   | Hesap güncelle        | 200/404 |
| DELETE | `/accounts/{id}`   | Hesap sil             | 204/404 |

**Create / Update body örneği:**

```json
{
  "email": "ali@example.com",
  "password": "secret123",
  "username": "ali",
  "firstName": "Ali",
  "lastName": "Yilmaz",
  "phoneNumber": "5551234567"
}
```

Yanıtta şifre dönmez; yalnızca `id`, `email`, `username`, `firstName`, `lastName`, `phoneNumber` alanları yer alır.

### Ledger (Account altında)

Bir Account'ın birden fazla Ledger'ı olabilir. Base path: `/accounts/{accountId}/ledgers`

| Metod  | Endpoint                                      | Açıklama                       | Yanıt   |
|--------|-----------------------------------------------|--------------------------------|---------|
| POST   | `/accounts/{accountId}/ledgers`               | Yeni ledger oluştur            | 201     |
| GET    | `/accounts/{accountId}/ledgers`               | Hesaba ait ledger'ları listele | 200     |
| GET    | `/accounts/{accountId}/ledgers/{ledgerId}`    | Ledger getir                   | 200/404 |
| PUT    | `/accounts/{accountId}/ledgers/{ledgerId}`    | Ledger güncelle                | 200/404 |
| DELETE | `/accounts/{accountId}/ledgers/{ledgerId}`    | Ledger sil                     | 204/404 |

**Create / Update body örneği:**

```json
{
  "name": "Vadesiz TL",
  "balance": 1500.00,
  "currency": "TRY"
}
```

Account silindiğinde bağlı tüm ledger kayıtları da silinir.

## API Test Etme

### Swagger UI (tarayıcı)

Uygulama çalışırken tarayıcıda açın:

- **Swagger UI:** http://localhost:8080/swagger-ui/index.html
- **OpenAPI spec:** http://localhost:8080/v3/api-docs

Endpoint seçin → **Try it out** → body doldurun → **Execute**.

Adres çubuğu yalnızca GET istekleri için kullanılabilir (ör. `http://localhost:8080/accounts`).

### Postman

1. Postman → **Import**
2. Şu dosyaları içe aktarın:
   - [`postman/Bank-Backend.postman_collection.json`](postman/Bank-Backend.postman_collection.json)
   - [`postman/Bank-Backend.local.postman_environment.json`](postman/Bank-Backend.local.postman_environment.json)
3. **Bank Backend - Local** ortamını seçin
4. Sırasıyla: Health Check → Create Account → Create Ledger → Get All Ledgers → Update → Delete

Alternatif: Postman'e `http://localhost:8080/v3/api-docs` linkini import ederek koleksiyonu otomatik oluşturabilirsiniz.

### Actuator

- **Health:** http://localhost:8080/actuator/health

## Proje Yapısı

```
src/main/java/com/mimaraslan/
├── BankBackendApplication.java
├── account/
│   ├── Account.java              # JPA entity
│   ├── AccountController.java    # REST controller
│   ├── AccountService.java
│   ├── AccountServiceImpl.java
│   ├── AccountRepository.java
│   ├── dto/
│   └── exception/
├── ledger/
│   ├── Ledger.java
│   ├── LedgerController.java
│   ├── LedgerService.java
│   ├── LedgerServiceImpl.java
│   ├── LedgerRepository.java
│   └── dto/
└── config/
    ├── CorsConfig.java
    └── OpenApiConfig.java
```

## Notlar

- Lint/format aracı şu an için konfigüre edilmemiştir.
- Testler de aynı PostgreSQL veritabanını kullanır ([`src/test/resources/application.properties`](src/test/resources/application.properties)).
- Kimlik doğrulama (login/JWT) henüz yoktur; tüm endpoint'ler herkese açıktır.
