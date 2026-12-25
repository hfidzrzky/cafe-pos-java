# Cafe POS OOP (`cafe-pos-java`)

Proyek UAS Pemrograman Berorientasi Objek (Java) — Universitas Teknologi Bandung, S1 Teknik Informatika (TIF RP 25D).

Dokumen spesifikasi lengkap dapat dilihat di [PRD.md](PRD.md), checklist task paralel di [TASKS.md](TASKS.md), standar kebersihan kode di [CODING_STANDARDS.md](CODING_STANDARDS.md), dan diagram UML di [class-diagram.md](class-diagram.md).

## Prasyarat
- **JDK 17+** (disarankan JDK 17 atau JDK 21; proyek dikompilasi dengan `--release 17` sehingga juga berjalan di JDK 25).
- Tidak membutuhkan Maven, Gradle, atau database eksternal.

## Cara Compile & Run

### Windows (PowerShell)
```powershell
$files = Get-ChildItem -Path src -Recurse -Filter *.java | ForEach-Object { $_.FullName }
New-Item -ItemType Directory -Force -Path out | Out-Null
javac --release 17 -encoding UTF-8 -d out $files
java -cp out com.cafepos.Main
```

### Linux / macOS (Bash)
```bash
mkdir -p out
find src -name "*.java" > sources.txt
javac --release 17 -encoding UTF-8 -d out @sources.txt
rm sources.txt
java -cp out com.cafepos.Main
```

## Akun Demo (Seed Default — Anggota 1)
> Akan di-seed otomatis oleh `DataSeeder` saat `data/users.csv` masih kosong (Tahap 2).
- **Cashier:** username `kasir` | password `kasir123` (disimpan sebagai hash SHA-256)
- **Manager:** username `manager` | password `manager123` (disimpan sebagai hash SHA-256)

## Struktur Folder
- `src/com/cafepos/` — seluruh kode sumber Java per layer (`config`, `exception`, `model`, `payment`, `discount`, `repository`, `service`, `seed`, `ui`)
- `data/` — file CSV lokal (`users.csv`, `menu.csv`, `orders.csv`, `order_items.csv`)
- `receipts/` — folder output struk `.txt` (di-ignore oleh Git kecuali `.gitkeep`)
- `docs/` — PRD, README, dan UML Class Diagram (Mermaid)

## Pembagian Jobdesk Tim (6 Orang)
| Anggota | Nama | NIM | Peran | Ownership File / Package | Branch Disarankan |
| :--- | :--- | :--- | :--- | :--- | :--- |
| Anggota 1 | Muhammad Hafidz Rizki Suparlan | 25552011044 | Tech Lead & Integrator | `Main.java`, `config/`, `exception/`, `seed/`, `docs/README.md`, `docs/TASKS.md` | `main` / `dev` / `chore/setup` |
| Anggota 2 | Mohammad Rafi Al-Qinthara | 25552011316 | Domain Menu & Katalog | `model/menu/`, `model/enums/DrinkSize.java`, `model/enums/Temperature.java`, `service/MenuService.java` | `feat/menu` |
| Anggota 3 | Mochammad Dava Ghifary | 25552011317 | Engine Transaksi | `model/order/`, `service/OrderService.java` | `feat/order` |
| Anggota 4 | Muhammad Hasby Alfuwihabi | 25552011066 | Payment, Promo & Struk | `payment/`, `discount/`, `service/ReceiptService.java` | `feat/payment` |
| Anggota 5 | Muhamad Yusuf | 25552011061 | Auth, Storage & Laporan | `model/user/`, `model/enums/UserRole.java`, `repository/`, `service/AuthService.java`, `service/ReportService.java` | `feat/storage` |
| Anggota 6 | Khaeyla Arsya Wijaya | 25552011299 | UI Layer, QA & UML | `ui/`, `docs/class-diagram.md` | `feat/ui` |

## Aturan Kolaborasi Git
1. Branch `main`: hanya menerima merge stabil dari `dev`.
2. Branch `dev`: branch integrasi seluruh fitur.
3. Buat branch fitur dari `dev` (`feat/menu`, `feat/order`, `feat/payment`, `feat/storage`, `feat/ui`).
4. Gunakan **Conventional Commits**: `feat(...)`, `fix(...)`, `refactor(...)`, `docs(...)`, `test(...)`.
5. Jangan mengedit `Main.java` atau package milik anggota lain tanpa koordinasi dengan Tech Lead (Anggota 1).
6. Jalankan `git pull origin dev` sebelum membuka Pull Request ke `dev`.
