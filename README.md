# Depo Mal Kabul ve Stok Takip Sistemi

Depoya gelen kolilerin kaydedildiği, onaylandığında ürün stoğunun otomatik arttığı bir web uygulaması. Backend Spring Boot ile yazılmış bir REST API, frontend ise React paneli.

![Depo paneli](docs/panel.png)

## Özellikler

- Ürün ve koli listeleri
- Koli kabulü: ürün ve adet seçerek yeni koli kaydı
- Onay akışı: koli onaylanınca stok artar, aynı koli ikinci kez onaylanamaz
- Özet kartları: ürün çeşidi, toplam stok, bekleyen koli
- Kritik stok uyarısı (stok 30'un altındaysa)
- Sunucu taraflı doğrulama ve anlaşılır hata mesajları
- Swagger UI ile API dokümantasyonu

## Teknolojiler

| Katman | Kullanılanlar |
| --- | --- |
| Backend | Java 17, Spring Boot 4, Spring Data JPA, Bean Validation |
| Veritabanı | PostgreSQL 16 (Docker) |
| Frontend | React, Vite |
| Dokümantasyon | springdoc-openapi (Swagger UI) |

## Mimari

```
React (5173) ──► Vite proxy ──► Controller ──► Service ──► Repository ──► PostgreSQL
```

## Mühendislik kararları

- **Onay tek transaction:** koli durumu ve stok birlikte değişir. `@Transactional` sayesinde biri kaydedilip diğeri kaydedilmez.
- **Çift onaya karşı koruma:** onaylı bir koli tekrar onaylanmak istenirse API `409 Conflict` döner.
- **Kurallar entity içinde:** onay kuralı `Receipt`, stok artırma kuralı `Product` sınıfındadır.
- **DTO kullanımı:** koli kaydında istemciden yalnızca `productId` ve `quantity` alınır.
- **Enum metin olarak saklanır:** `EnumType.STRING` kullanıldığı için araya yeni durum eklemek eski kayıtları bozmaz.
- **CORS:** geliştirme ortamında Vite proxy ile çözüldü.

## API

| Metot | Adres | Açıklama |
| --- | --- | --- |
| GET | `/products` | Ürünleri listeler |
| POST | `/products` | Ürün ekler |
| GET | `/receipts` | Kolileri listeler (en yeni üstte) |
| POST | `/receipts` | Koli kaydeder |
| PUT | `/receipts/{id}/approve` | Koliyi onaylar, stoğu artırır |

Uygulama çalışırken tüm endpoint'ler `http://localhost:8080/swagger-ui.html` adresinden denenebilir.

## Çalıştırma

Gerekenler: Java 17+, Docker, Node.js 22.12+

```bash
# 1. Veritabanı (yalnızca yerel geliştirme için örnek şifre)
docker run --name depo-kiler -e POSTGRES_PASSWORD=depo123 -e POSTGRES_DB=warehouse -p 5432:5432 -d postgres:16

# 2. Backend (8080)
./mvnw spring-boot:run

# 3. Frontend (5173), ayrı terminalde
cd frontend
npm install
npm run dev
```

## Yol haritası

- [ ] Eksik / hasarlı koli işaretleme
- [ ] Giriş ve yetkilendirme
- [ ] Testler
- [ ] Docker Compose ile tek komutla çalıştırma