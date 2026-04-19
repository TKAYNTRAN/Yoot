# Simple Blog API Demo - MySQL Version

Project demo Spring Boot cho case Simple Blog API, runtime chính dùng MySQL.

## Công nghệ
- Java 17
- Spring Boot 3
- Spring Web
- Spring Data JPA
- Spring Security
- JWT
- MySQL 8

## Tài khoản demo sau khi seed data
- ADMIN / 123456
- user1 / 123456

## 1. Cách chạy với MySQL cài sẵn local
Tạo database trước:

```sql
CREATE DATABASE simple_blog_api CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

Cập nhật `src/main/resources/application.properties` nếu username/password MySQL của bạn khác mặc định.

Mặc định project đang dùng:
- username: `root`
- password: `123456`
- database: `simple_blog_api`

Chạy project:

```bash
mvn spring-boot:run
```

## 2. Cách chạy nhanh bằng Docker Compose
Nếu máy có Docker, chạy MySQL bằng:

```bash
docker compose up -d
```

Khi đó có thể chạy app bằng 1 trong 2 cách:

### Dùng root mặc định trong file properties
```bash
mvn spring-boot:run
```

### Hoặc chạy bằng user riêng của docker-compose
```bash
DB_USERNAME=bloguser DB_PASSWORD=blogpass mvn spring-boot:run
```

## 3. Cấu hình datasource hiện tại
Project hỗ trợ override bằng biến môi trường:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

Mặc định:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/simple_blog_api?createDatabaseIfNotExist=true&useSSL=false&allowPublicKeyRetrieval=true&serverTimezone=Asia/Ho_Chi_Minh&characterEncoding=UTF-8
spring.datasource.username=root
spring.datasource.password=123456
```

## 4. Seed data
Khi app khởi động, `DataInitializer` sẽ tự tạo:
- role `ADMIN`, `USER`
- user `admin`, `user1`
- category mẫu
- tag mẫu
- 2 blog mẫu

## 5. Endpoint tiêu biểu
### Public
- `GET /blogs`
- `GET /blogs/{slug}`
- `GET /categories`
- `GET /tags`

### Auth
- `POST /auth/register`
- `POST /auth/login`
- `GET /auth/me`

### User/Admin
- `GET /my/blogs`
- `POST /blogs`
- `PUT /blogs/{id}`
- `DELETE /blogs/{id}`
- `POST /blogs/{id}/comments`
- `DELETE /comments/{id}`

### Admin
- `POST /admin/categories`
- `POST /admin/tags`
- `PUT /admin/blogs/{id}/publish`
- `PUT /admin/comments/{id}/hide`
- `GET /admin/users`
- `PUT /admin/users/{id}/role`

## 6. Ví dụ login
```json
{
  "username": "admin",
  "password": "123456"
}
```

## 7. Ví dụ tạo blog
```json
{
  "title": "Spring Boot Security cho người mới",
  "summary": "Bài viết demo về Spring Security và JWT",
  "content": "Nội dung demo",
  "status": "DRAFT",
  "categoryId": 1,
  "tagIds": [1, 2]
}
```

## 8. Ghi chú cho demo lớp học
- Runtime chính là MySQL.
- Test vẫn có thể chạy với H2 ở `src/test/resources/application.properties` để không phụ thuộc DB thật.
- Nếu muốn reset dữ liệu demo, xóa database `simple_blog_api` rồi chạy lại app.
