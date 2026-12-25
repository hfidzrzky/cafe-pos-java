# Product Requirements Document (PRD)
# Aplikasi Kasir Kedai Kopi/Cafe (Cafe POS OOP)

| Atribut | Keterangan |
| :--- | :--- |
| **Nama Proyek** | Aplikasi Kasir Kedai Kopi/Cafe (`cafe-pos-java`) |
| **Mata Kuliah** | Pemrograman Berorientasi Objek (Java) |
| **Institusi / Kelas** | Universitas Teknologi Bandung — S1 Teknik Informatika (TIF RP 25D) |
| **Tim Pengembang** | 6 Orang (Anggota 1–6) |
| **Arsitektur** | Clean Layered Architecture berbasis Domain-First (SOLID: SRP, OCP, DIP & SSOT) |
| **Target Runtime** | Java **JDK 17+** (`javac --release 17`, kompatibel JDK 17 / 21 / 25), tanpa dependency eksternal |
| **Persistensi** | Cache in-memory (`ArrayList`/`HashMap`) tersinkronisasi ke CSV lokal (`data/*.csv`) |
| **Sumber Blueprint** | [Blueprint Proyek UAS OOP (Google Docs, v1.0)](https://docs.google.com/document/d/140s2pmaMCc2xjTUN8EspOeADK_2azCATdaRgLct8u9g/edit?tab=t.0) |
| **Versi PRD** | v1.0 — 25 Desember 2026 (Audit-hardened) |

---

## 1. Tujuan & Ruang Lingkup

### 1.1 Visi & Tujuan
Membangun aplikasi Point of Sale (POS) kedai kopi/cafe berbasis **Object-Oriented Programming (OOP)** Java yang stabil, mudah dibaca saat ditelaah dosen, menerapkan seluruh pilar OOP secara nyata pada logika bisnis, serta mendukung kolaborasi paralel 6 pengembang di Git dengan risiko *merge conflict* minimal.

### 1.2 In-Scope (MVP)
- Autentikasi berbasis peran (`CASHIER` dan `MANAGER`) dengan hash password `SHA-256`.
- Katalog menu polimorfik: `DrinkItem` (ukuran, suhu, tingkat gula, daftar `AddOn`) dan `FoodItem` (opsi pemanasan & catatan penyajian).
- Manajemen keranjang transaksi (`Order` & `OrderItem`) dengan method overloaded `addItem(...)`, snapshot harga, dan *defensive copy* agar katalog aman dari mutasi.
- Aturan diskon modular (`NoDiscount`, `PercentageDiscount`, `FixedAmountDiscount`) via Strategy Pattern.
- Metode pembayaran modular (`CashPayment`, `QrisPayment`, `DebitCardPayment`) via Strategy Pattern.
- Kalkulasi pajak (PPN default `10%`, terpusat di `AppConfig`) dan nominal Rupiah berbasis `long`.
- Ekspor struk transaksi ke file `.txt` di folder `receipts/`.
- Persistensi CSV lokal (`users.csv`, `menu.csv`, `orders.csv`, `order_items.csv`).
- Laporan Manager: total omzet harian, jumlah transaksi selesai, dan daftar menu terlaris.
- Antarmuka Console CLI yang tahan terhadap salah ketik input (`InputHelper`).

### 1.3 Out-of-Scope (Opsional Lanjutan)
- Antarmuka GUI **Java Swing** (hanya ditambahkan di `ui/` setelah MVP CLI lulus semua QA).
- Integrasi database **MySQL/SQLite via JDBC** (hanya dengan menambah implementasi baru `*Repository` tanpa mengubah `service/`).
- Integrasi payment gateway/printer thermal sungguhan.

---

## 2. Pengguna & Matriks Hak Akses

| Fitur | Cashier (`UserRole.CASHIER`) | Manager (`UserRole.MANAGER`) |
| :--- | :---: | :---: |
| Login / Logout | Ya | Ya |
| Lihat & cari katalog menu | Ya | Ya |
| Buat pesanan, tambah/hapus item, kustomisasi | Ya | Opsional (via `OrderService`) |
| Terapkan diskon & checkout pembayaran | Ya | Opsional (via `OrderService`) |
| Cetak & ekspor struk `.txt` | Ya | Ya |
| Tambah / ubah harga / hapus(nonaktifkan) menu | Tidak (`UnauthorizedAccessException`) | Ya |
| Restock stok menu | Tidak (`UnauthorizedAccessException`) | Ya |
| Lihat laporan omzet & menu terlaris | Tidak (`UnauthorizedAccessException`) | Ya |

---

## 3. Kebutuhan Fungsional (Functional Requirements)

| ID | Kebutuhan | Prioritas | PIC |
| :--- | :--- | :---: | :--- |
| **FR-01** | **Login & Logout:** Sistem memvalidasi username & password (`SHA-256`) via `AuthService`, menyimpan `currentUser`, dan menolak kredensial salah tanpa crash. | Must | Anggota 5 |
| **FR-02** | **Proteksi Akses Peran:** Method manajemen menu/stok/laporan wajib memanggil `authService.requireManagerRole()` dan melempar `UnauthorizedAccessException` jika dipanggil non-manager. | Must | Anggota 5 |
| **FR-03** | **Katalog Menu Polimorfik:** Mendukung `DrinkItem` (`size`, `temperature`, `sugarLevel`, `addOns`) dan `FoodItem` (`isHeated`, `servingNote`), masing-masing meng-override `calculateFinalPrice()`. | Must | Anggota 2 |
| **FR-04** | **Manajemen Menu & Stok (Manager):** Tambah menu baru, ubah harga, nonaktifkan/hapus menu, dan restock stok dengan validasi harga ≥ 0 dan stok ≥ 0. | Must | Anggota 2 |
| **FR-05** | **Pencarian & Filter Menu:** Menampilkan daftar menu aktif/tersedia, filter kategori (`DRINK`/`FOOD`), dan pencarian berdasarkan kata kunci nama. | Must | Anggota 2 |
| **FR-06** | **Keranjang & Overloading:** `Order` menyediakan 3 overload `addItem(MenuItem)`, `addItem(MenuItem, int)`, dan `addItem(MenuItem, int, String)`, serta mendukung hapus/ubah item keranjang. | Must | Anggota 3 |
| **FR-07** | **Kustomisasi Aman & Snapshot Harga:** Setiap penambahan item ke keranjang menyalin nama, harga satuan final, dan ringkasan kustomisasi ke `OrderItem` tanpa memodifikasi objek katalog asli. | Must | Anggota 3 |
| **FR-08** | **Diskon Modular (Strategy):** Mendukung `NoDiscount`, `PercentageDiscount`, dan `FixedAmountDiscount`. Potongan tidak boleh membuat total di bawah `Rp 0`. | Must | Anggota 4 |
| **FR-09** | **Perhitungan Total & Pajak:** `OrderService` menghitung `subtotal`, memanggil `DiscountRule`, lalu memanggil `Order.calculateTotal(long discountAmount, double taxRate)`. | Must | Anggota 3 |
| **FR-10** | **Pembayaran Modular (Strategy):** Mendukung `CashPayment(long cashReceived)`, `QrisPayment()`, dan `DebitCardPayment(String lastFourDigits)`. Gagal bayar melempar `PaymentFailedException` tanpa mengurangi stok maupun mengosongkan keranjang. | Must | Anggota 4 |
| **FR-11** | **Checkout Atomik Sederhana:** Verifikasi stok seluruh item & keberhasilan pembayaran terlebih dahulu sebelum memotong stok, mengubah status order (`PAID` → `COMPLETED`), dan menyimpan ke repository/CSV. | Must | Anggota 3 |
| **FR-12** | **Struk `.txt`:** `ReceiptService` memformat rincian item, kustomisasi, catatan, subtotal, diskon, pajak, total, metode bayar, bayar/kembalian, dan menyimpan ke `receipts/<orderId>.txt`. | Must | Anggota 4 |
| **FR-13** | **Persistensi CSV Lokal:** `InMemory*Repository` memuat data dari `data/*.csv` saat startup dan menyimpannya kembali setiap ada perubahan data. | Must | Anggota 5 |
| **FR-14** | **Laporan Manager:** `ReportService` menghitung total omzet harian, jumlah transaksi selesai pada tanggal tertentu, dan daftar menu terlaris (`limit`). | Must | Anggota 5 |

---

## 4. Kebutuhan Non-Fungsional (NFR)

| ID | Aspek | Kriteria Penerimaan |
| :--- | :--- | :--- |
| **NFR-01** | **Arsitektur & Dependensi** | Dependensi satu arah: `ui/ -> service/ -> {model/, payment/, discount/, repository/}`. Tidak ada *cyclic dependency* (`model/` tidak mengimpor `discount/` maupun `ui/`; `ui/` tidak mengimpor `repository/`). |
| **NFR-02** | **Akurasi Finansial** | Seluruh nilai Rupiah bertipe `long`. Persentase diskon dan pajak dibulatkan dengan `Math.round()`. |
| **NFR-03** | **Keamanan Input & Error Handling** | Tidak ada empty `catch` block. Error bisnis memakai hierarki `CafePosException` (checked exception); input CLI divalidasi oleh `InputHelper` agar tidak crash saat menerima huruf/simbol. |
| **NFR-04** | **Portabilitas JDK** | Kompilasi bersih dengan `javac --release 17 -encoding UTF-8` tanpa Maven/Gradle/library eksternal. |
| **NFR-05** | **Keamanan Kredensial Dasar** | Password disimpan dalam bentuk hash `SHA-256` hex di `users.csv`, bukan plaintext. |
| **NFR-06** | **Keterbacaan & Maintainability** | Penamaan sesuai konvensi Java (`PascalCase`, `camelCase`, `UPPER_SNAKE_CASE`) dan `toString()` yang rapi pada class model. |
| **NFR-07** | **Konsistensi Dokumentasi** | `docs/class-diagram.md` (Mermaid) wajib sinkron dengan kode aktual sebelum demo UAS. |

---

## 5. Aturan Bisnis Final (Hasil Audit)

1. **Urutan Kalkulasi Total (`AUD-06`):**
   - `subtotal` = jumlah `OrderItem.getLineTotal()` (`unitPriceSnapshot * quantity`).
   - `discountAmount` = `Math.min(Math.max(0L, rawDiscount), subtotal)` (dibatasi agar tidak negatif dan tidak melebihi subtotal).
   - `taxableBase` = `Math.max(0L, subtotal - discountAmount)`.
   - `taxAmount` = `Math.round(taxableBase * taxRate)` (default `taxRate = AppConfig.DEFAULT_TAX_RATE = 0.10`).
   - `totalAmount` = `taxableBase + taxAmount`.
   - Jika voucher nominal `>= subtotal`, maka `taxableBase = 0`, `taxAmount = 0`, dan `totalAmount = 0` (**TC-07**).
2. **Surcharge Ukuran Minuman (`DrinkSize`):**
   - `REGULAR`: `+Rp 0` (`0L`).
   - `LARGE`: `+Rp 5.000` (`5000L`).
   - `DrinkItem.calculateFinalPrice()` = `basePrice + size.getExtraPrice() + sum(addOn.getExtraPrice())`.
3. **Aturan `FoodItem` (`AUD-07`):**
   - `FoodItem` tidak memiliki `addOns`; fokus pada atribut `isHeated` (boolean) dan `servingNote` (String).
   - `FoodItem.calculateFinalPrice()` mengembalikan `basePrice`.
4. **Penggabungan Item di Keranjang (`AUD-08`):**
   - Dua item hanya digabung kuantitasnya jika `menuId`, `customizationSummary`, dan `notes` **identik**.
   - Kustomisasi berbeda (misal `HOT Regular Less Sugar` vs `ICED Large Extra Shot`) **wajib** menjadi baris `OrderItem` terpisah.
5. **Defensive Copy (`AUD-05`):**
   - Objek katalog di `MenuRepository` tidak boleh dimutasi oleh transaksi. Saat `DrinkItem` dikustomisasi untuk masuk keranjang, buat salinan/instance baru sebelum mengatur `size`, `temperature`, `sugarLevel`, dan `addOns`.
6. **Semantik Exception (`AUD-09`):**
   - `IllegalArgumentException`: input argumen tidak valid (`qty <= 0`, harga negatif, stok negatif, diskon negatif).
   - `InsufficientStockException`: `qty > stock` saat menambah item atau checkout.
   - `PaymentFailedException`: uang tunai kurang dari tagihan atau validasi pembayaran gagal.
   - `UnauthorizedAccessException`: akun `CASHIER` mengakses fitur `MANAGER`.
7. **Bebas Cyclic Dependency (`AUD-01`):**
   - `Order.calculateTotal(long discountAmount, double taxRate)` menerima nominal `long`, bukan objek `DiscountRule`.
   - `OrderService` mengorkestrasi: `long discount = activeDiscount.calculateDiscount(currentOrder); currentOrder.calculateTotal(discount, AppConfig.DEFAULT_TAX_RATE);`.
8. **Konstruktor Strategi Pembayaran (`AUD-04`):**
   - `new CashPayment(long cashReceived)`
   - `new QrisPayment()` (atau opsional reference prefix)
   - `new DebitCardPayment(String lastFourDigits)`

---

## 6. Kontrak Skema CSV (`data/*.csv`)

Semua file menggunakan encoding **UTF-8**, delimiter koma (`,`), dan quoting RFC 4180 (`"..."` untuk field yang mengandung koma, tanda kutip, atau newline — ditangani di `FileStorageHelper`).

### 6.1 `data/users.csv`
```csv
id,name,username,passwordHash,role
```
- `role`: `CASHIER` atau `MANAGER` (`UserRole`).

### 6.2 `data/menu.csv`
```csv
id,type,name,basePrice,stock,active,size,temperature,sugarLevel,isHeated,servingNote
```
- `type`: `DRINK` atau `FOOD`.
- Kolom khusus `DRINK`: `size` (`REGULAR`/`LARGE`), `temperature` (`HOT`/`ICED`), `sugarLevel`.
- Kolom khusus `FOOD`: `isHeated` (`true`/`false`), `servingNote`.

### 6.3 `data/orders.csv`
```csv
orderId,createdAt,cashierId,status,subtotal,discountRuleName,discountAmount,taxRate,taxAmount,totalAmount,paymentMethodName,amountPaid,changeAmount,paymentReference
```
- `createdAt`: format ISO-8601 (`LocalDateTime.toString()`).
- `status`: `OrderStatus` (`DRAFT`, `PAID`, `PREPARING`, `COMPLETED`, `CANCELLED`).

### 6.4 `data/order_items.csv`
```csv
orderId,lineNumber,menuId,itemNameSnapshot,unitPriceSnapshot,customizationSummary,quantity,notes,lineTotal
```
- Relasi 1-ke-N terhadap `orders.csv` melalui `orderId`.
- Menyimpan snapshot harga & ringkasan kustomisasi agar cetak ulang struk dan laporan historis akurat setelah restart (**TC-08**, **TC-10**).

---

## 7. Kontrak Lengkap Class, Interface & Enum (Pelengkap Bab 4 Blueprint)

| Komponen | Jenis & Hierarki | Kontrak / Method Kunci | PIC |
| :--- | :--- | :--- | :--- |
| `AppConfig` | `public final class` | Path CSV, `RECEIPTS_DIR`, `DEFAULT_TAX_RATE = 0.10`, `CURRENCY_PREFIX = "Rp "` | A1 |
| `CafePosException` | `public class extends Exception` | Base checked exception | A1 |
| `InsufficientStockException` | `public class extends CafePosException` | Error saat `qty > stock` | A1 |
| `PaymentFailedException` | `public class extends CafePosException` | Error saat pembayaran gagal | A1 |
| `UnauthorizedAccessException` | `public class extends CafePosException` | Error saat role tidak berwenang | A1 |
| `DataSeeder` | `public class` | `seedIfEmpty()` (data awal menu kopi, snack, akun demo) | A1 |
| `DrinkSize` | `public enum` | `REGULAR(0L)`, `LARGE(5000L)`, `getExtraPrice()` | A2 |
| `Temperature` | `public enum` | `HOT`, `ICED` | A2 |
| `UserRole` | `public enum` | `CASHIER`, `MANAGER` | A5 |
| `MenuItem` | `public abstract class` | `id`, `name`, `basePrice`, `stock`, `active`; `abstract long calculateFinalPrice()`, `reduceStock(int)`, `restock(int)`, `isAvailable(int)` | A2 |
| `DrinkItem` | `public class extends MenuItem` | `size`, `temperature`, `sugarLevel`, `addOns`; override `calculateFinalPrice()`, `addAddOn(AddOn)`, `copy()` | A2 |
| `FoodItem` | `public class extends MenuItem` | `isHeated`, `servingNote`; override `calculateFinalPrice()`, `copy()` | A2 |
| `AddOn` | `public class` | `id`, `name`, `extraPrice` (validasi `>= 0`) | A2 |
| `OrderStatus` | `public enum` | `DRAFT`, `PAID`, `PREPARING`, `COMPLETED`, `CANCELLED` | A3 |
| `OrderItem` | `public class` | `menuItem`, `itemNameSnapshot`, `unitPriceSnapshot`, `customizationSummary`, `quantity`, `notes`, `getLineTotal()` | A3 |
| `Order` | `public class` | Overloaded `addItem(MenuItem)`, `addItem(MenuItem, int)`, `addItem(MenuItem, int, String)`; `getSubtotal()`, `calculateTotal(long discountAmount, double taxRate)` | A3 |
| `User` | `public abstract class` | `id`, `name`, `username`, `passwordHash`, `role`; `abstract boolean canManageMenu()`, `abstract boolean canViewReports()` | A5 |
| `Cashier` | `public class extends User` | `canManageMenu() -> false`, `canViewReports() -> false` | A5 |
| `Manager` | `public class extends User` | `canManageMenu() -> true`, `canViewReports() -> true` | A5 |
| `PaymentMethod` | `public interface` | `PaymentResult processPayment(long amountDue) throws PaymentFailedException`, `String getMethodName()` | A4 |
| `PaymentResult` | `public class` | `success`, `methodName`, `amountDue`, `amountPaid`, `changeAmount`, `referenceCode`, `message` | A4 |
| `CashPayment` | `public class implements PaymentMethod` | Constructor `(long cashReceived)` | A4 |
| `QrisPayment` | `public class implements PaymentMethod` | Simulasi referensi QRIS | A4 |
| `DebitCardPayment` | `public class implements PaymentMethod` | Constructor `(String lastFourDigits)` | A4 |
| `DiscountRule` | `public interface` | `long calculateDiscount(Order order)`, `String getRuleName()` | A4 |
| `NoDiscount` | `public class implements DiscountRule` | Diskon `0L` | A4 |
| `PercentageDiscount` | `public class implements DiscountRule` | Constructor `(String name, double percentage)` | A4 |
| `FixedAmountDiscount` | `public class implements DiscountRule` | Constructor `(String name, long amount)` | A4 |
| `MenuRepository` | `public interface` | `findAll()`, `findById(String)`, `findByCategory(String)`, `save(MenuItem)`, `update(MenuItem)`, `deleteById(String)` | A5 |
| `OrderRepository` | `public interface` | `save(Order)`, `findById(String)`, `findAll()`, `findByStatus(OrderStatus)`, `findByDate(LocalDate)` | A5 |
| `UserRepository` | `public interface` | `findByUsername(String)`, `findAll()`, `save(User)` | A5 |
| `InMemory*Repository` | `public class implements *Repository` | Cache in-memory tersinkronisasi CSV melalui `FileStorageHelper` | A5 |
| `FileStorageHelper` | `public class` | Utility baca/tulis CSV UTF-8 dengan escaping aman | A5 |
| `AuthService` | `public class` | `login(String, String)`, `logout()`, `getCurrentUser()`, `requireManagerRole()`, `hashPassword(String)` | A5 |
| `MenuService` | `public class` | `listAvailableMenu()`, `searchMenu(String)`, `filterByCategory(String)`, `addMenu(MenuItem)`, `updatePrice(String, long)`, `restockMenu(String, int)`, `deleteMenu(String)` | A2 |
| `OrderService` | `public class` | `startNewOrder(User)`, `addItemToOrder(...)`, `removeItem(int)`, `applyDiscount(DiscountRule)`, `calculateSummary()`, `checkout(PaymentMethod)` | A3 |
| `ReceiptService` | `public class` | `generateReceiptText(Order, PaymentResult, DiscountRule)`, `saveReceiptToFile(Order, String)` | A4 |
| `ReportService` | `public class` | `getDailyRevenue(LocalDate)`, `getTotalTransactions(LocalDate)`, `getTopSellingItems(int)` | A5 |
| `InputHelper` | `public class` | `readString`, `readInt`, `readLong`, `readBoolean` anti-crash | A6 |
| `LoginView` / `CashierView` / `ManagerView` | `public class` | Antarmuka Console CLI (memanggil `service/` saja) | A6 |

---

## 8. Traceability QA (`TC-01` s/d `TC-10`)

| ID | Skenario | Verifikasi Utama | FR Terkait |
| :--- | :--- | :--- | :--- |
| **TC-01** | Login username/password salah | Pesan error jelas, tidak crash | FR-01 |
| **TC-02** | Cashier akses fitur Manager | Lempar `UnauthorizedAccessException` | FR-02 |
| **TC-03** | Input huruf/simbol pada prompt angka | `InputHelper` minta input ulang aman | NFR-03 |
| **TC-04** | Buat/ubah `MenuItem` harga negatif / stok minus | Lempar `IllegalArgumentException` | FR-04 |
| **TC-05** | Tambah item `qty <= 0` atau `qty > stock` | `IllegalArgumentException` (`qty <= 0`), `InsufficientStockException` (`qty > stock`) | FR-06, FR-11 |
| **TC-06** | `CashPayment` dengan uang kurang | `PaymentFailedException`, stok & cart utuh | FR-10, FR-11 |
| **TC-07** | Diskon `%` & voucher nominal (`voucher > subtotal`) | Total minimal `Rp 0`, pajak ikut 0 saat base 0 | FR-08, FR-09 |
| **TC-08** | Ubah harga menu setelah transaksi A selesai | Nominal transaksi A & laporan tetap sama (snapshot) | FR-07, FR-14 |
| **TC-09** | Checkout sukses & ekspor struk | File `receipts/<orderId>.txt` lengkap & cocok | FR-12 |
| **TC-10** | Restart aplikasi | Menu, stok, dan riwayat order termuat ulang dari CSV | FR-13 |
