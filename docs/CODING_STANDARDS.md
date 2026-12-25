# Standar Kode dan Kebersihan Implementasi — Cafe POS OOP

Dokumen ini melengkapi [PRD.md](PRD.md) dan [TASKS.md](TASKS.md) sebagai acuan wajib bagi seluruh anggota tim (Anggota 1–6) sebelum membuka Pull Request ke branch `dev`.

## 1. Pembersihan Komentar `TODO`

1. Setelah sebuah method, class, atau fitur selesai diimplementasikan, **hapus komentar `// TODO`** yang sudah tidak relevan.
2. Jangan meninggalkan blok kode lama yang dikomentari (*commented-out code*) di dalam source file.
3. Komentar yang tersisa hanya boleh menjelaskan konteks bisnis atau alasan teknis yang tidak langsung terlihat dari nama method/variabel.
4. Catatan tugas yang belum selesai dikelola di [TASKS.md](TASKS.md) atau issue/PR, bukan dibiarkan menumpuk di file yang sudah dinyatakan selesai.

## 2. Output Fokus pada *Real Use Case*

1. Seluruh teks yang ditampilkan ke konsol (`System.out` / `System.err`) harus jelas, rapi, relevan bagi pengguna akhir (kasir/manager), dan sesuai alur transaksi nyata.
2. **Hapus** sebelum merge ke `dev`:
   - `System.out.println` atau `System.err.println` untuk kebutuhan debugging sementara.
   - Pesan placeholder/scaffold (misalnya pemberitahuan "menunggu implementasi" atau nilai uji coba hardcoded yang tidak digunakan).
   - Output teknis mentah seperti stack trace penuh kepada pengguna akhir di layer `ui/`.
3. Pesan kesalahan sementara yang hanya ada selama masa scaffold (contoh: fallback pesan pada `DataSeeder` saat repository belum diimplementasikan) wajib dihapus atau disesuaikan begitu dependency terkait selesai.

## 3. Penanganan Error dan Validasi

1. Dilarang membuat *empty `catch` block*.
2. Gunakan exception sesuai hierarki bisnis di `com.cafepos.exception` dan `IllegalArgumentException` sesuai aturan pada [PRD.md](PRD.md).
3. Tangkap dan tampilkan pesan error yang mudah dipahami pengguna di layer `ui/` tanpa membuat aplikasi crash.

## 4. Isolasi Ownership dan Arah Dependensi

1. Hanya ubah file yang termasuk dalam *file ownership* masing-masing di [TASKS.md](TASKS.md).
2. Arah dependensi wajib satu arah:
   - `ui/` -> `service/` (dilarang mengakses `repository/` secara langsung).
   - `model/` -> tidak mengimpor `ui/`, `service/`, `repository/`, atau `discount/`.
3. Jangan mengubah kontrak method atau interface yang sudah dikunci tanpa koordinasi dengan Tech Lead (Anggota 1).

## 5. Checklist Wajib Sebelum Pull Request

- [ ] Seluruh komentar `// TODO` pada file yang sudah selesai diimplementasikan telah dihapus.
- [ ] Tidak ada output debug, pesan placeholder, atau log teknis tidak jelas yang tampil saat aplikasi dijalankan.
- [ ] Tidak ada *empty `catch` block* atau kode lama yang dikomentari.
- [ ] Hanya file sesuai ownership yang berubah pada diff PR.
- [ ] Kompilasi lokal lulus tanpa error maupun warning:
  ```powershell
  $files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
  javac --release 17 -encoding UTF-8 -Xlint:all -Werror -d out $files
  ```
- [ ] Alur fitur yang dikerjakan sudah diuji secara langsung untuk memastikan output bersih dan sesuai kebutuhan.
