Sistem Pemesanan Tiket — Kereta API

## Ringkasan
Proyek ini adalah aplikasi console-based untuk pemesanan tiket transportasi fokus pada studi kasus kereta api. Aplikasi ditulis menggunakan Java (kompatibel dengan Java 8 dan lebih baru) dan menyertakan struktur OOP lengkap, pengecualian, serta koleksi.

## Cara compile & run
Di Windows PowerShell, dari folder proyek:

cd "C:\KULIAH D4 LANJUT JENJANG\Clean code\tugas 3 app pemesanan tiket java"
javac -d out *.java
java -cp out Main demo   # menjalankan non-interactive demo
java -cp out Main        # menjalankan menu interaktif

## Struktur file (kelas utama dan tujuan singkat)
- `Main.java` — entry point, menyediakan demo non-interaktif dan mode interaktif.
- `Vehicle.java` (abstract) — abstraksi kendaraan.
- `Train.java` — implementasi konkret `Vehicle` (inheritance + polymorphism).
- `Route.java` — objek rute (origin, destination, distance).
- `Station.java` — representasi stasiun.
- `Passenger.java` — data penumpang.
- `Seat.java` — nomor/objek kursi.
- `Booking.java` — menyimpan pemesanan; membuat `Seat` dan `TicketReceipt` (composition).
- `TicketReceipt.java` — bukti pembayaran/struk (composition dari Booking).
- `TicketManager.java` — pengelola alur aplikasi dan menu (aggregation: list bookings).
- `DataStore.java` — penyimpanan sementara vehicles dan routes (HashMap).
- `Payment.java` — interface pembayaran (abstraction/interface).
- `CreditCardPayment.java` — implementasi `Payment`.
- `NotFoundException.java` — custom exception.
- `InputHelper.java` — utilitas input konsol.

Total kelas inti: 15 Class.


1) Bahasa: Java (versi 8 atau lebih baru)
    - Kode dikembangkan agar kompatibel dengan Java 8 (telah diuji dengan `javac --release 8`).

2) Jenis aplikasi: console-based
    - Menu interaktif ada di `TicketManager.run()` (opsi: tambah, hapus, tampilkan, dsb.).

3) Jumlah minimal class: 15
    - Daftar kelas di atas berjumlah 15 kelas inti.

4) Empat jenis relasi (dijelaskan dengan kelas terkait):
    - Inheritance (pewarisan): `Vehicle` (abstract) → `Train` (override `calculateFare`) — lihat `Vehicle.java` dan `Train.java`.
    - Composition (komposisi): `Booking` membuat dan memiliki `Seat` dan `TicketReceipt` (tidak eksis di luar Booking) — lihat `Booking.java` dan `TicketReceipt.java`.
    - Aggregation (agregasi): `TicketManager` menyimpan `List<Booking>`; `DataStore` menyimpan peta `vehicles` dan `routes` — objek-objek ini dapat eksis sendiri (lihat `TicketManager.java`, `DataStore.java`).
    - Association / Interface / Dependency: `Payment` interface dan `CreditCardPayment` implementasinya; bagian pembayaran bergantung pada interface ini — lihat `Payment.java` dan `CreditCardPayment.java`.

5) Konsep OOP: encapsulation, abstraction, polymorphism
    - Encapsulation: fields private + akses melalui getter (`Passenger`, `Route`, `Vehicle`, dll.).
    - Abstraction: `Vehicle` adalah abstract class; `Payment` adalah interface.
    - Polymorphism: `Train.calculateFare()` mengoverride method abstrak di `Vehicle`.

6) Exception handling
    - `NotFoundException` adalah custom exception yang dilempar saat cancel booking tidak ditemukan; `TicketManager.run()` menggunakan try/catch untuk menangani input dan operasi (lihat `TicketManager.java`).

7) Struktur data koleksi
    - `ArrayList<Booking>` di `TicketManager`.
    - `HashMap<String, Vehicle>` dan `HashMap<String, Route>` di `DataStore`.

8) Menu interaktif di console
    - `TicketManager.printMainMenu()` (disebut dari `TicketManager.run()`), pilihan meliputi: tambah booking, cancel booking, list bookings, list vehicles, list routes, exit.

9) Penamaan class & method
    - Mengikuti konvensi Java: PascalCase untuk kelas (`TicketManager`), camelCase untuk method (`seedSampleData`, `listRoutes`).

10) Komentar kode minimal
    - Komentar ditambahkan hanya untuk menjelaskan konsep penting; kode mayoritas self-explanatory.

11) Orisinalitas dan kemampuan menjelaskan
    - Kode dibuat pada sesi ini, Anda bisa menjelaskan struktur dengan merujuk pada README ini dan daftar kelas.


- Studi kasus sekarang difokuskan pada kereta saja (kelas `Train`). Jika di masa mendatang ingin menambah jenis kendaraan lain seperti bis, cukup tambahkan subclass `Bus` extends `Vehicle`.
