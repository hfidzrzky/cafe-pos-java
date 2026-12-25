# Checklist Task Tim — Cafe POS OOP

Dokumen ini menjadi daftar tugas tunggal (**SSOT**) untuk pengerjaan paralel 6 anggota di tahap implementasi. Seluruh aturan bisnis dan kontrak method merujuk ke [PRD.md](PRD.md) dan [class-diagram.md](class-diagram.md), serta standar kebersihan implementasi merujuk ke [CODING_STANDARDS.md](CODING_STANDARDS.md).

## Aturan Kerja Paralel (Wajib)

1. **Isolasi file:** Hanya edit file yang tercantum pada kolom *Ownership* masing-masing.
2. **Jangan ubah kontrak sepihak:** Jika butuh perubahan method di package anggota lain, koordinasikan dulu dengan pemilik package dan Tech Lead (Anggota 1).
3. **Arah dependensi bersih:** `ui/` dilarang mengimpor `repository/`; `model/` dilarang mengimpor `ui/`, `service/`, `repository/`, atau `discount/`.
4. **Alur Git:** Buat branch dari `dev`, commit dengan format Conventional Commits, lalu `git pull origin dev` sebelum membuka Pull Request.
5. **Syarat sebelum buka PR:** Proyek wajib lulus kompilasi lokal tanpa error:
   ```powershell
   $files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
   javac --release 17 -encoding UTF-8 -Xlint:all -Werror -d out $files
   ```

---

## Anggota 1 — Tech Lead & Integrator

- **Nama / NIM:** Muhammad Hafidz Rizki Suparlan (`25552011044`)
- **Branch:** `main`, `dev`, `chore/setup`
- **File Ownership:** `Main.java`, `src/com/cafepos/config/AppConfig.java`, `src/com/cafepos/exception/*`, `src/com/cafepos/seed/DataSeeder.java`, `docs/README.md`, `docs/TASKS.md`
- **Jangan disentuh anggota lain:** `Main.java` dan `DataSeeder.java`

### Checklist
- [x] Buat initial commit pada branch `main`, lalu buat branch integrasi `dev`.
- [x] Implementasikan `DataSeeder.seedIfEmpty()`:
  - Seed akun demo (`kasir` / `kasir123` dan `manager` / `manager123`) memakai `AuthService.hashPassword()`.
  - Seed contoh katalog awal (`DrinkItem` dan `FoodItem`) hanya saat repository masih kosong.
- [x] Pastikan `Main.java` memanggil `loadFromCsv()`, `seedIfEmpty()`, dan constructor injection dengan urutan yang benar.
- [ ] Review & merge seluruh PR dari Anggota 2–6 ke branch `dev` (cek aturan dependensi & kompilasi).
- [ ] Merge `dev` ke `main` setelah Tahap 3 (happy path) dan Tahap 4 (QA) lulus.

### Definition of Done
- Aplikasi dapat dijalankan dari kondisi folder `data/` kosong dan otomatis terisi data awal tanpa error.
- Seluruh branch fitur terintegrasi bersih di `dev`.

---

## Anggota 2 — Domain Menu & Katalog

- **Nama / NIM:** Mohammad Rafi Al-Qinthara (`25552011316`)
- **Branch:** `feat/menu`
- **File Ownership:** `src/com/cafepos/model/enums/DrinkSize.java`, `src/com/cafepos/model/enums/Temperature.java`, `src/com/cafepos/model/menu/*`, `src/com/cafepos/service/MenuService.java`
- **Boleh langsung dikerjakan paralel:** Ya

### Checklist
- [ ] Implementasikan `DrinkItem.calculateFinalPrice()` (`basePrice + size.getExtraPrice() + total extraPrice addOns`).
- [ ] Implementasikan `FoodItem.calculateFinalPrice()` (mengembalikan `basePrice`, tanpa `addOns`).
- [ ] Lengkapi `toString()` yang rapi pada `DrinkItem` dan `FoodItem` untuk tampilan CLI.
- [ ] Implementasikan method `MenuService`:
  - `listAvailableMenu()` (hanya menu aktif)
  - `filterByCategory(String category)`
  - `searchMenu(String keyword)` (case-insensitive)
  - `addMenu(MenuItem item)` (pastikan `authService.requireManagerRole()` tetap terpanggil)
  - `updatePrice(String menuId, long newPrice)` (tolak harga negatif)
  - `restockMenu(String menuId, int qty)` (tolak qty <= 0)
  - `deleteMenu(String menuId)`
- [ ] Pastikan `copy()` pada `DrinkItem` dan `FoodItem` menghasilkan salinan independen (tidak memutasi objek katalog).

### Definition of Done
- `TC-04` terpenuhi: harga negatif dan stok minus ditolak dengan `IllegalArgumentException`.
- `TC-02` untuk manajemen menu terpenuhi: akun `CASHIER` tertolak dengan `UnauthorizedAccessException`.

---

## Anggota 3 — Engine Transaksi

- **Nama / NIM:** Mochammad Dava Ghifary (`25552011317`)
- **Branch:** `feat/order`
- **File Ownership:** `src/com/cafepos/model/order/*`, `src/com/cafepos/service/OrderService.java`
- **Boleh langsung dikerjakan paralel:** Ya

### Checklist
- [ ] Implementasikan `Order.addItem(MenuItem item, int qty, String notes)`:
  - Validasi `item != null` dan `qty > 0`.
  - Gunakan defensive copy (`item.copy()`) dan simpan `unitPriceSnapshot` dari `calculateFinalPrice()`.
  - Gabungkan kuantitas hanya jika `menuId`, `customizationSummary`, dan `notes` identik; selain itu buat baris `OrderItem` baru.
- [ ] Implementasikan `Order.removeItem(int index)` dengan validasi batas index.
- [ ] Implementasikan `Order.getSubtotal()` dan `Order.calculateTotal(long discountAmount, double taxRate)` sesuai rumus PRD:
  - `taxableBase = Math.max(0L, subtotal - clamp(discountAmount, 0L, subtotal))`
  - `taxAmount = Math.round(taxableBase * taxRate)`
  - `totalAmount = taxableBase + taxAmount`
- [ ] Implementasikan `OrderService`:
  - `startNewOrder(User user)` (buat `orderId` unik, status `DRAFT`, reset diskon ke `NoDiscount`)
  - `addItemToOrder(MenuItem customizedItem, int qty, String notes)` (cek stok katalog di `menuRepository`)
  - `removeItem(int index)`
  - `applyDiscount(DiscountRule discountRule)` (fallback `NoDiscount` jika `null`)
  - `calculateCurrentTotal()` (panggil `activeDiscount.calculateDiscount(currentOrder)` lalu teruskan ke `currentOrder.calculateTotal(...)`)
  - `checkout(PaymentMethod paymentMethod)` secara atomik: cek semua stok -> proses bayar -> potong stok & simpan menu -> set status `PAID` lalu `COMPLETED` -> simpan order ke `orderRepository`.

### Definition of Done
- `TC-05`, `TC-06`, `TC-07` (sisi batas minimal `Rp 0`), dan `TC-08` (snapshot harga) terpenuhi.
- Jika pembayaran gagal, stok katalog tidak berubah dan isi keranjang tetap utuh.

---

## Anggota 4 — Payment, Promo & Struk

- **Nama / NIM:** Muhammad Hasby Alfuwihabi (`25552011066`)
- **Branch:** `feat/payment`
- **File Ownership:** `src/com/cafepos/payment/*`, `src/com/cafepos/discount/*`, `src/com/cafepos/service/ReceiptService.java`
- **Boleh langsung dikerjakan paralel:** Ya

### Checklist
- [ ] Implementasikan `CashPayment.processPayment(long amountDue)`:
  - Jika `cashReceived < amountDue`, lempar `PaymentFailedException`.
  - Hitung kembalian `cashReceived - amountDue` dan kembalikan `PaymentResult`.
- [ ] Implementasikan `QrisPayment.processPayment(long amountDue)` dengan kode referensi unik.
- [ ] Implementasikan `DebitCardPayment.processPayment(long amountDue)` dengan validasi tepat 4 digit angka.
- [ ] Implementasikan `PercentageDiscount.calculateDiscount(Order order)` menggunakan `Math.round()`.
- [ ] Implementasikan `FixedAmountDiscount.calculateDiscount(Order order)` dibatasi `Math.min(amount, subtotal)`.
- [ ] Implementasikan `ReceiptService`:
  - `generateReceiptText(Order, PaymentResult, DiscountRule)` (memuat item, kustomisasi, catatan, subtotal, diskon, pajak, total, metode bayar, bayar, kembalian, referensi).
  - `saveReceiptToFile(Order, String receiptText)` ke `receipts/<orderId>.txt` (UTF-8, buat folder otomatis jika belum ada).

### Definition of Done
- `TC-06`, `TC-07` (sisi perhitungan promo), dan `TC-09` (file struk `.txt` terbentuk dan cocok) terpenuhi.

---

## Anggota 5 — Auth, Storage & Laporan

- **Nama / NIM:** Muhamad Yusuf (`25552011061`)
- **Branch:** `feat/storage`
- **File Ownership:** `src/com/cafepos/model/enums/UserRole.java`, `src/com/cafepos/model/user/*`, `src/com/cafepos/repository/*`, `src/com/cafepos/service/AuthService.java`, `src/com/cafepos/service/ReportService.java`
- **Boleh langsung dikerjakan paralel:** Ya

### Checklist
- [ ] Implementasikan `FileStorageHelper.readCsv(Path)` dan `writeCsv(Path, String[], List<String[]>)` UTF-8 dengan quoting/escaping aman untuk field yang mengandung koma atau kutip.
- [ ] Implementasikan `InMemoryUserRepository` (`loadFromCsv`, `saveToCsv`, `save`) sesuai skema `data/users.csv`.
- [ ] Implementasikan `InMemoryMenuRepository` (`loadFromCsv`, `saveToCsv`, `findByCategory`, `save`, `update`, `deleteById`) sesuai skema `data/menu.csv`.
- [ ] Implementasikan `InMemoryOrderRepository` (`loadFromCsv`, `saveToCsv`, `save`, `findByStatus`, `findByDate`) sesuai skema `data/orders.csv` dan `data/order_items.csv`.
- [ ] Implementasikan `AuthService.login(String username, String plainPassword)` menggunakan `hashPassword()`.
- [ ] Implementasikan `ReportService`:
  - `getDailyRevenue(LocalDate date)`
  - `getTotalTransactions(LocalDate date)`
  - `getTopSellingItems(int limit)` (urut descending berdasarkan total kuantitas terjual)

### Definition of Done
- `TC-01`, `TC-02` (sisi auth & report), dan `TC-10` (persistensi setelah restart) terpenuhi.
- Tidak ada password plaintext tersimpan di `data/users.csv`.

---

## Anggota 6 — UI Layer, QA & UML

- **Nama / NIM:** Khaeyla Arsya Wijaya (`25552011299`)
- **Branch:** `feat/ui`
- **File Ownership:** `src/com/cafepos/ui/*`, `docs/class-diagram.md`
- **Boleh langsung dikerjakan paralel:** Ya (langsung susun alur CLI di atas kontrak `service/`)

### Checklist
- [ ] Implementasikan `LoginView.show()`:
  - Loop login aman memakai `InputHelper`.
  - Arahkan `Cashier` ke `CashierView.show()` dan `Manager` ke `ManagerView.show()`.
  - Tampilkan pesan jelas saat login gagal tanpa crash.
- [ ] Implementasikan `CashierView.show()`:
  - Lihat/cari/filter menu.
  - Tambah item ke keranjang beserta opsi kustomisasi minuman/makanan dan catatan.
  - Tampilkan/hapus item keranjang.
  - Pilih aturan diskon (`NoDiscount`, `PercentageDiscount`, `FixedAmountDiscount`).
  - Pilih metode bayar (`Cash`, `QRIS`, `Debit`) dan tangani `PaymentFailedException` / `InsufficientStockException` tanpa kehilangan isi keranjang.
  - Tampilkan dan ekspor struk `.txt` via `ReceiptService`.
- [ ] Implementasikan `ManagerView.show()`:
  - Tambah menu, ubah harga, nonaktifkan/hapus menu, restock stok.
  - Lihat laporan omzet harian, jumlah transaksi, dan menu terlaris.
  - Tangani `UnauthorizedAccessException` dan `IllegalArgumentException` dengan pesan rapi.
- [ ] Perbarui `docs/class-diagram.md` di Tahap 4 agar 100% sinkron dengan implementasi akhir.
- [ ] Koordinasikan pengujian `TC-01` s/d `TC-10` sebelum simulasi demo UAS.

### Definition of Done
- `TC-03` terpenuhi (input huruf/simbol pada prompt angka tidak membuat crash).
- Tidak ada perhitungan harga/diskon/pajak atau akses `repository/` di dalam package `ui/`.

---

## Checklist Integrasi & QA Akhir (Bersama)

### Tahap 3 — Integrasi di Branch `dev`
- [ ] PR `feat/menu`, `feat/order`, `feat/payment`, `feat/storage`, dan `feat/ui` selesai di-merge ke `dev`.
- [ ] Kompilasi `--release 17 -Xlint:all -Werror` lulus (`0` error, `0` warning).
- [ ] Happy path berjalan penuh: login kasir -> pilih & kustomisasi menu -> diskon -> bayar -> struk `.txt` -> login manager -> cek laporan -> restart aplikasi & cek CSV.

### Tahap 4 — Verifikasi Edge Cases (`TC-01` s/d `TC-10`)
- [ ] `TC-01` Login salah ditolak aman tanpa crash.
- [ ] `TC-02` Cashier ditolak saat mengakses fitur Manager (`UnauthorizedAccessException`).
- [ ] `TC-03` Input huruf/simbol pada prompt angka ditangani `InputHelper`.
- [ ] `TC-04` Harga negatif / stok minus ditolak model.
- [ ] `TC-05` `qty <= 0` (`IllegalArgumentException`) dan `qty > stock` (`InsufficientStockException`) ditolak.
- [ ] `TC-06` `CashPayment` kurang gagal aman; stok & keranjang utuh.
- [ ] `TC-07` Diskon `%` dan voucher nominal (`voucher > subtotal`) menghasilkan total minimal `Rp 0`.
- [ ] `TC-08` Ubah harga menu tidak mengubah nominal transaksi lama / laporan historis.
- [ ] `TC-09` File struk `.txt` terbentuk di `receipts/` dengan rincian akurat.
- [ ] `TC-10` Data menu, stok, dan riwayat transaksi konsisten setelah aplikasi ditutup dan dibuka ulang.
