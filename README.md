# Split Bill API Challenge

Aplikasi RESTful API berbasis Spring Boot untuk melakukan pencatatan dan perhitungan pembagian tagihan kelompok (Split Bill) secara adil dengan transaksi penyelesaian yang teroptimalisasi secara efisien.

## Cara Instalasi dan Menjalankan Aplikasi

### Persyaratan Sistem
- Java 17 or Latest
- Docker Desktop (Opsional, jika menggunakan Docker)

### 1. Kloning Repositori
Langkah pertama, clone repositori ini ke komputer lokal Anda dan masuk to folder proyek:
```bash
git clone https://github.com/Cobalttt2311/splitapplication
cd <repository-folder>
```

### 2. Cara Menjalankan Aplikasi
Pilih salah satu metode di bawah ini untuk menjalankan aplikasi:

#### Metode A: Menjalankan Secara Lokal (Menggunakan Maven Wrapper)
Jalankan perintah berikut di terminal:
- **Linux / macOS:**
  ```bash
  ./mvnw spring-boot:run
  ```
- **Windows:**
  ```cmd
  .\mvnw.cmd spring-boot:run
  ```

Aplikasi akan aktif di port **4110** (`http://localhost:4110`).
Database konsol H2 dapat diakses di: `http://localhost:4110/h2-console`
- **JDBC URL:** `jdbc:h2:mem:splitdb`
- **Username:** `sa`
- **Password:** *(kosongkan)*

#### Metode B: Menjalankan Menggunakan Docker
Pastikan Docker Desktop sudah aktif di komputer Anda, lalu jalankan perintah berikut:
1. Build docker image proyek:
   ```bash
   docker build -t splitapp .
   ```
2. Jalankan container di port 4110:
   ```bash
   docker run -d -p 4110:4110 --name splitapp-container splitapp
   ```

---

## Personalization

- **GitHub Username:** Cobalttt2311
- **Calculated Service Charge Value:** 0.00% ,karena total dari konversi ASCII `Cobalttt2311` adalah 1060 dan `1060 % 10 = 0`

---

## Design Decisions and Trade-offs

### What was the hardest design decision you made while building this, and what trade-off did you accept?

1. **Penerapan Algoritma Greedy untuk Settlement**
   - **Kesulitannya:** Harus memahami terlebih dahulu bagaimana konsep Algoritma ini dan juga penerapannya di aplikasi ini, terus juga bagaimana di implementasikan di code. Saya lumayan butuh effort ekstra untuk paham alurnya pada awal. 
   - **Trade-off:** Dalam algoritma ini mencari transaksi seminimum mungkin, sebenarnya ada beberapa opsi untuk transaksi namun disini hanya menghasilkan satu opsi transaksi. Namun meskipun hanya satu disini memberikan transaksi yang seminim mungkin. 

2. **Penggunaan `BigDecimal`**
   - **Kesulitannya:** Harus konsisten dalam mendifinisikan untuk setiap variable expense di setiap program dan juga dalam pengolahan operasi perhitungan itu harus menggunakan function bawaan.
   - **Trade-off:** Meskipun perilaku yang harus diterapkan cukup rumit seperti pada kesulitan tapi dengan penggunaan bigdecimal disini memberikan presisi dan akurasi yang lebih tinggi dalam perhitungan terutama untuk case uang yang memiliki desimal.

---

## Dokumentasi API (cURL)

Berikut adalah daftar endpoint API yang tersedia beserta contoh perintah cURL untuk melakukan pengujian:

### 1. Membuat Kelompok Patungan (Create Bill Group)
*   **Method & URL:** `POST http://localhost:4110/api/groups`
*   **cURL:**
    ```bash
    curl -X POST http://localhost:4110/api/groups \
      -H "Content-Type: application/json" \
      -d '{
        "name": "F1 Drivers Trip",
        "participants": ["Leclerc", "Hamilton", "Verstappen", "Piastri"]
      }'
    ```

### 2. Mendapatkan Detail Kelompok (Get Bill Group Detail)
*   **Method & URL:** `GET http://localhost:4110/api/groups/{groupId}`
*   **cURL:**
    ```bash
    curl -X GET http://localhost:4110/api/groups/1
    ```

### 3. Mencatat Pengeluaran Baru (Add Expense)
*   **Method & URL:** `POST http://localhost:4110/api/groups/{groupId}/expenses`
*   **cURL:**
    ```bash
    curl -X POST http://localhost:4110/api/groups/1/expenses \
      -H "Content-Type: application/json" \
      -d '{
        "description": "Dinner at Fairmont",
        "amount": 4000000.00,
        "paidById": 1,
        "sharedWithIds": [1, 2, 3, 4]
      }'
    ```

### 4. Mendapatkan Daftar Pengeluaran (Get Expenses List)
*   **Method & URL:** `GET http://localhost:4110/api/groups/{groupId}/expenses`
*   **cURL:**
    ```bash
    curl -X GET http://localhost:4110/api/groups/1/expenses
    ```

### 5. Perhitungan Penyelesaian Utang (Get Settlement Summary)
*   **Method & URL:** `GET http://localhost:4110/api/groups/{groupId}/settlements?githubUsername={username}`
*   **cURL:**
    ```bash
    curl -X GET "http://localhost:4110/api/groups/1/settlements?githubUsername=Cobalttt2311"
    ```

---
