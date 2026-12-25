# Cafe POS OOP (`cafe-pos-java`)

Aplikasi kasir (Point of Sale) sederhana untuk kedai kopi/cafe berbasis **Java Console CLI** yang dirancang dengan prinsip **Object-Oriented Programming (OOP)** dan arsitektur berlapis yang rapi.

> **Mata Kuliah:** Pemrograman Berorientasi Objek (Java)  
> **Institusi / Kelas:** Universitas Teknologi Bandung — S1 Teknik Informatika (TIF RP 25D)  
> **Tim Pengembang:** 6 Orang

---

## Tentang Proyek

Proyek ini dibuat untuk mempermudah operasional dasar kedai kopi (pemesanan menu, kustomisasi minuman, promo/diskon, pembayaran, cetak struk, kelola stok, dan laporan penjualan), sekaligus menjadi studi kasus nyata penerapan pilar OOP agar kode mudah dibaca, diuji, dan dikembangkan bersama oleh tim.

Data disimpan secara lokal menggunakan file CSV di folder `data/`, sehingga proyek dapat langsung dijalankan di laptop siapa saja **tanpa perlu instalasi database** (MySQL/XAMPP) maupun build tool tambahan (Maven/Gradle).

---

## Fitur Utama

### Peran Kasir (`Cashier`)
- Login ke aplikasi dengan akun kasir.
- Melihat, mencari, dan memfilter katalog menu (minuman & makanan).
- Memilih menu beserta kustomisasi:
  - **Minuman:** ukuran (`REGULAR` / `LARGE`), suhu (`HOT` / `ICED`), tingkat gula, dan `AddOn` (extra shot, oat milk, dll.).
  - **Makanan:** opsi dipanaskan dan catatan penyajian.
- Mengelola keranjang pesanan (tambah, hapus, catatan khusus).
- Menerapkan aturan diskon (tanpa diskon, diskon persentase, atau voucher nominal).
- Melakukan pembayaran dengan 3 metode: **Tunai (`Cash`)**, **QRIS**, dan **Kartu Debit**.
- Mencetak dan menyimpan struk transaksi ke file `.txt` di folder `receipts/`.

### Peran Manager (`Manager`)
- Seluruh akses pengelolaan katalog: tambah menu, ubah harga, hapus/nonaktifkan menu, dan restock stok.
- Melihat laporan penjualan: total omzet harian, jumlah transaksi selesai, dan daftar menu terlaris.
- Hak akses dilindungi otomatis sehingga akun Kasir tidak dapat membuka fitur Manager.

---

## Penerapan Konsep OOP

| Konsep OOP | Penerapan pada Proyek |
| :--- | :--- |
| **Encapsulation** | Seluruh atribut penting (`price`, `stock`, `quantity`, dll.) bersifat `private` dengan validasi di constructor/setter agar data tidak bernilai aneh. |
| **Abstraction** | Menggunakan `abstract class` (`MenuItem`, `User`) dan `interface` (`PaymentMethod`, `DiscountRule`, `*Repository`). |
| **Inheritance** | `DrinkItem` & `FoodItem` mewarisi `MenuItem`; `Cashier` & `Manager` mewarisi `User`; custom exception mewarisi `CafePosException`. |
| **Polymorphism (Overriding)** | `calculateFinalPrice()` berbeda antara `DrinkItem` dan `FoodItem`; `processPayment()` berbeda antara `CashPayment`, `QrisPayment`, dan `DebitCardPayment`. |
| **Polymorphism (Overloading)** | `Order.addItem()` memiliki 3 variasi parameter sesuai kebutuhan input kasir. |
| **Composition** | `Order` memiliki banyak `OrderItem`, dan layanan transaksi bekerja sama dengan `PaymentMethod` & `DiscountRule`. |

Selain itu, proyek menerapkan prinsip **SOLID** (SRP, OCP, DIP) dengan arah dependensi satu arah:

```text
ui/  --->  service/  --->  model/, payment/, discount/, repository/
```

---

## Struktur Folder

```text
cafe-pos-java/
├── README.md                 # Ringkasan umum proyek (halaman ini)
├── data/                     # Penyimpanan lokal CSV (users, menu, orders, order_items)
├── receipts/                 # Hasil ekspor struk transaksi (.txt)
├── docs/
│   ├── PRD.md                # Spesifikasi lengkap, aturan bisnis & skema CSV
│   ├── class-diagram.md      # Diagram UML (Mermaid)
│   └── README.md             # Panduan teknis & aturan Git tim
└── src/com/cafepos/
    ├── Main.java             # Titik awal program & penghubung antar layer
    ├── config/               # Konfigurasi terpusat (tarif pajak, path file)
    ├── exception/            # Custom exception bisnis
    ├── model/                # Entitas domain (enum, menu, order, user)
    ├── payment/              # Metode pembayaran (Cash, QRIS, Debit)
    ├── discount/             # Aturan diskon/promo
    ├── repository/           # Akses data in-memory & CSV
    ├── service/              # Alur bisnis utama
    ├── seed/                 # Pengisi data awal demo
    └── ui/                   # Tampilan Console CLI & validasi input
```

---

## Cara Menjalankan

### Prasyarat
- **Java JDK 17+** (kompatibel dengan JDK 17, 21, maupun 25).
- Tidak memerlukan internet, database, Maven, atau Gradle.

### Windows (PowerShell)
```powershell
$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
New-Item -ItemType Directory -Force -Path out | Out-Null
javac --release 17 -encoding UTF-8 -d out $files
java -cp out com.cafepos.Main
```

### Linux / macOS (Terminal)
```bash
mkdir -p out
find src -name "*.java" > sources.txt
javac --release 17 -encoding UTF-8 -d out @sources.txt
rm sources.txt
java -cp out com.cafepos.Main
```

### Akun Demo (Saat `DataSeeder` Sudah Diisi)
| Peran | Username | Password |
| :--- | :--- | :--- |
| Cashier | `kasir` | `kasir123` |
| Manager | `manager` | `manager123` |

---

## Pembagian Tugas Tim (6 Orang)

| Anggota | Nama | NIM | Peran | Tanggung Jawab Utama | Branch |
| :--- | :--- | :--- | :--- | :--- | :--- |
| **Anggota 1** | Muhammad Hafidz Rizki Suparlan | 25552011044 | Tech Lead & Integrator | `Main.java`, `config/`, `exception/`, `seed/`, review PR & integrasi | `main` / `dev` |
| **Anggota 2** | Muhammad Hasby Alfuwihabi | 25552011066 | Domain Menu & Katalog | `model/menu/`, `DrinkSize`, `Temperature`, `MenuService` | `feat/menu` |
| **Anggota 3** | Muhamad Yusuf | 25552011061 | Engine Transaksi | `model/order/`, `OrderService` | `feat/order` |
| **Anggota 4** | Mochammad Dava Ghifary | 25552011317 | Payment, Promo & Struk | `payment/`, `discount/`, `ReceiptService` | `feat/payment` |
| **Anggota 5** | Mohammad Rafi Al-Qinthara | 25552011316 | Auth, Storage & Laporan | `model/user/`, `UserRole`, `repository/`, `AuthService`, `ReportService` | `feat/storage` |
| **Anggota 6** | Khaeyla Arsya Wijaya | 25552011299 | UI Layer, QA & UML | `ui/`, pengujian skenario, `docs/class-diagram.md` | `feat/ui` |

### Alur Kerja Git Singkat
1. Ambil perubahan terbaru dari branch `dev` (`git pull origin dev`).
2. Kerjakan bagian masing-masing di branch fitur (`feat/...`).
3. Jangan mengedit file di luar tanggung jawab sendiri tanpa koordinasi di grup.
4. Kirim **Pull Request** ke branch `dev` untuk ditinjau Anggota 1.
5. Gunakan format pesan commit singkat, misalnya: `feat(payment): tambah logika CashPayment`.

---

## Status Proyek

- **Tahap 1 — PRD, UML & Scaffold Awal:** Selesai (`javac --release 17` lulus tanpa error/warning)
- **Tahap 2 — Implementasi Fitur per Anggota:** Siap dimulai (isi bagian `// TODO - Anggota X`)
- **Tahap 3 — Integrasi & Uji Alur Utama:** Menunggu Tahap 2
- **Tahap 4 — Pengujian Edge Case, Finalisasi UML & Demo UAS:** Menunggu Tahap 3

---

## Dokumentasi Terkait
- [PRD & Aturan Bisnis Lengkap](docs/PRD.md)
- [Checklist Task Tim (SSOT)](docs/TASKS.md)
- [Diagram Class UML (Mermaid)](docs/class-diagram.md)
- [Panduan Teknis & Kolaborasi Tim](docs/README.md)
