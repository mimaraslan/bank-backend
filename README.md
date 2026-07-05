# Yapay Zekâ Bank Projesi — Backend

Spring Boot ile geliştirilen REST API. `Account` (hesap) ve `Ledger` (defter) modelleri için tam CRUD işlemleri sunar.

Web arayüzü kardeş projede bulunur: [`../bank-frontend`](../bank-frontend) (Next.js + Ant Design).

## Çalışma Alanı

```
ai/
├── bank-backend/       # Bu repo — Spring Boot API (port 8080)
├── bank-frontend/      # Next.js web arayüzü (port 3000)
└── docker-compose.yml  # PostgreSQL + backend + frontend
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

### Yerel geliştirme (Docker olmadan)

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

## Docker

**Ön koşul:** [Docker Desktop](https://www.docker.com/products/docker-desktop/) kurulu ve çalışır durumda olmalıdır.

Docker dosyaları:
- Backend: [`Dockerfile`](Dockerfile)
- Frontend: [`../bank-frontend/Dockerfile`](../bank-frontend/Dockerfile)
- Tüm yığın: [`../docker-compose.yml`](../docker-compose.yml)

### Yerelde çalıştırma (compose)

PostgreSQL + backend + frontend birlikte:

```powershell
cd ..\                  # ai/ dizinine geçin
docker compose up --build
```

Arka planda çalıştırmak için:

```powershell
docker compose up --build -d
```

Durdurmak için:

```powershell
docker compose down
```

Veritabanı verisini de silmek için:

```powershell
docker compose down -v
```

| Servis | URL |
|--------|-----|
| **Web arayüzü (ana giriş)** | http://localhost:3000 |
| Backend API (Compose içi proxy) | http://localhost:3000/api/... |
| PostgreSQL | `postgres:5432` (yalnızca Docker ağı) |

> Backend artık host'ta 8080 portuna yayınlanmaz; API çağrıları frontend üzerinden `/api` ile proxy edilir. Swagger için backend portunu geçici olarak açmak isterseniz `docker-compose.yml` içinde `backend.ports` ekleyin.

> **Önemli:** Backend konteyneri tek başına `docker run` ile çalıştırılırsa `localhost:5432` kendi konteynerini işaret eder ve PostgreSQL bulunamaz. Tüm yığın için `docker compose up` kullanın veya aşağıdaki ortam değişkenlerini geçirin.

### Yalnızca backend imajı

Bu dizinde:

```powershell
# İmaj oluştur
docker build -t bank-backend:latest .

# Çalıştır (host'taki PostgreSQL'e bağlanır — Docker Desktop)
docker run --rm -p 8080:8080 `
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/bankdb `
  -e SPRING_DATASOURCE_USERNAME=postgres `
  -e SPRING_DATASOURCE_PASSWORD=123456789 `
  bank-backend:latest

# Compose ağındaki postgres servisine bağlanmak için
docker run --rm -p 8080:8080 --network ai_default `
  -e SPRING_PROFILES_ACTIVE=docker `
  bank-backend:latest
```

`Connection to localhost:5432 refused` hatası alırsanız: imajı yeniden build edin (`docker compose up --build`) veya `-e SPRING_DATASOURCE_URL=jdbc:postgresql://postgres:5432/bankdb` ile doğru host adını verin.

### Docker Hub'a gönderme (push)

1. [Docker Hub](https://hub.docker.com/) hesabı oluşturun ve giriş yapın.
2. Hub'da `bank-backend` adında bir repository oluşturun (veya kendi isminizi kullanın).

```powershell
# Docker Hub'a giriş
docker login

# Kullanıcı adınızı aşağıya yazın
$env:DOCKER_USER = "your-dockerhub-username"

# Backend imajını oluştur ve etiketle
cd d:\workspace\ai\bank-backend
docker build -t ${env:DOCKER_USER}/bank-backend:latest .

# Registry'ye gönder
docker push ${env:DOCKER_USER}/bank-backend:latest
```

Frontend imajı için:

```powershell
cd d:\workspace\ai\bank-frontend
docker build -t ${env:DOCKER_USER}/bank-frontend:latest `
  --build-arg NEXT_PUBLIC_API_BASE_URL=http://localhost:8080 .

docker push ${env:DOCKER_USER}/bank-frontend:latest
```

Sürüm etiketi ile göndermek için (`latest` yerine):

```powershell
docker tag ${env:DOCKER_USER}/bank-backend:latest ${env:DOCKER_USER}/bank-backend:1.0.0
docker push ${env:DOCKER_USER}/bank-backend:1.0.0
```

Başka bir makinede çekip çalıştırmak:

```powershell
docker pull your-dockerhub-username/bank-backend:latest
docker run --rm -p 8080:8080 `
  -e SPRING_DATASOURCE_URL=jdbc:postgresql://host.docker.internal:5432/bankdb `
  -e SPRING_DATASOURCE_USERNAME=postgres `
  -e SPRING_DATASOURCE_PASSWORD=123456789 `
  your-dockerhub-username/bank-backend:latest
```

Tüm yığını compose ile build edip etiketlemek:

```powershell
cd d:\workspace\ai
docker compose build

# Compose servis adlarıyla etiketleme örneği
docker tag ai-backend:latest your-dockerhub-username/bank-backend:latest
docker tag ai-frontend:latest your-dockerhub-username/bank-frontend:latest
docker push your-dockerhub-username/bank-backend:latest
docker push your-dockerhub-username/bank-frontend:latest
```

> **Not:** `NEXT_PUBLIC_API_BASE_URL` frontend imajı **build** sırasında gömülür. API farklı bir adreste yayınlanacaksa `--build-arg NEXT_PUBLIC_API_BASE_URL=https://api.ornek.com` ile yeniden build edin.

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

### Transfer (Ledger'lar arası)

Herhangi iki Ledger arasında (farklı Account'lara ait olsa bile) para transferi yapılabilir. Base path: `/transfers`

| Metod | Endpoint | Açıklama | Yanıt |
|-------|----------|----------|-------|
| POST | `/transfers` | Transfer gerçekleştir | 201 |
| GET | `/transfers` | Transfer geçmişi (`?accountId=`, `?ledgerId=` filtre) | 200 |
| GET | `/transfers/{id}` | Tek transfer | 200/404 |

**Transfer body örneği:**

```json
{
  "fromLedgerId": 1,
  "toLedgerId": 3,
  "amount": 250.00
}
```

**İş kuralları:**
- `amount` sıfırdan büyük olmalı
- Kaynak ve hedef ledger farklı olmalı
- Para birimleri (`currency`) eşleşmeli
- Kaynak ledger'da yeterli bakiye olmalı
- İşlem atomiktir; hata durumunda bakiye değişmez
- Tüm transferler `transfers` tablosunda kayıt altına alınır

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
4. Sırasıyla: Health Check → Create Account → Create Ledger → Create Transfer → Get All Transfers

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
├── transfer/
│   ├── Transfer.java
│   ├── TransferController.java
│   ├── TransferService.java
│   ├── TransferServiceImpl.java
│   ├── TransferRepository.java
│   ├── dto/
│   └── exception/
└── config/
    ├── CorsConfig.java
    ├── GlobalExceptionHandler.java
    └── OpenApiConfig.java
```

## Notlar

- Lint/format aracı şu an için konfigüre edilmemiştir.
- Testler de aynı PostgreSQL veritabanını kullanır ([`src/test/resources/application.properties`](src/test/resources/application.properties)).
- Kimlik doğrulama (login/JWT) henüz yoktur; tüm endpoint'ler herkese açıktır.
