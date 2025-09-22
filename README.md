📌 Task Tracker

Task Tracker, kullanıcıların görev listeleri oluşturup bu listelerin içerisine görev eklemesini, güncellemesini ve silmesini sağlayan full-stack bir uygulamadır.
Backend Spring Boot, frontend ise React ile geliştirilmiştir. Veritabanı olarak PostgreSQL kullanılmıştır.

    Özellikler:

Görev listeleri oluşturma, güncelleme ve silme

Her listeye özel görev ekleme, güncelleme, silme

Görevlerde başlık, açıklama, durum (status), öncelik (priority) ve bitiş tarihi (due date) takibi

Backend ve frontend ayrık mimari

Docker Compose ile PostgreSQL çalıştırma

REST API yapısı

     Kullanılan Teknolojiler

Backend: Spring Boot, JPA/Hibernate, REST API

Frontend: React, Context API, Axios

Veritabanı: PostgreSQL (Docker üzerinden)

Araçlar: Git, Maven, Docker, VS Code/IntelliJ

     Kurulum
1. Backend
# Projeyi çalıştır
cd task-tracker-backend
mvn spring-boot:run


Backend varsayılan olarak http://localhost:8080
 üzerinde çalışır.

2. Frontend
# Projeyi çalıştır
cd task-tracker-frontend
npm install
npm run dev


Frontend varsayılan olarak http://localhost:5173
 üzerinde çalışır.

3. PostgreSQL (Docker ile)
docker-compose up -d

🔗 API Endpointleri
Task List

    GET /api/task-lists → Tüm task listeleri getir

    GET /api/task-lists/{id} → ID’ye göre task list getir

    POST /api/task-lists → Yeni task list oluştur

    PUT /api/task-lists/{id} → Task list güncelle

    DELETE /api/task-lists/{id} → Task list sil

Task

    GET /api/task-lists/{taskListId}/tasks → Belirli listeye ait görevleri getir

    GET /api/task-lists/{taskListId}/tasks/{taskId} → Tek bir görevi getir

    POST /api/task-lists/{taskListId}/tasks → Yeni görev ekle

    PUT /api/task-lists/{taskListId}/tasks/{taskId} → Görev güncelle

    DELETE /api/task-lists/{taskListId}/tasks/{taskId} → Görev sil