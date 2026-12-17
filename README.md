# Sistem Peminjaman Sepeda

Tugas Besar Alpro, dibuat dengan bahasa Java dan dijalankan di terminal.

## Program ini untuk apa?

Program ini membantu mengatur penyewaan sepeda.

- **Penyewa** (orang yang mau pinjam sepeda) bisa melihat sepeda yang tersedia dan mengajukan peminjaman. Tidak perlu punya akun.
- **Admin** (pengelola) harus login dulu. Admin bisa menambah sepeda, menerima atau menolak pengajuan, dan mencatat sepeda yang sudah dikembalikan.

## Siapa mengerjakan apa?

| Orang | Nama | File yang dikerjakan | Tugasnya |
|---|---|---|---|
| Orang 1 | [Isi nama] | `Main.java` (bagian bawah) | Data sepeda awal, cari sepeda, tambah sepeda, lihat semua sepeda |
| Orang 2 | [Isi nama] | `Penyewa.java` | Lihat sepeda yang tersedia, ajukan pinjam, hitung biaya, cek status pinjam |
| Orang 3 | [Isi nama] | `Admin.java` | Login admin, lihat riwayat, terima atau tolak pengajuan, catat pengembalian |
| Orang 4 | [Isi nama] | `Main.java` (bagian atas) | Menu utama, menyatukan semua bagian, mengecek program, dan menulis laporan |

## Istilah yang perlu diketahui

Sebelum mulai, pahami dulu istilah Git berikut. Git adalah alat untuk menyimpan dan menggabungkan kode bersama-sama.

- **Repository**: tempat kode proyek disimpan di GitHub.
- **Branch**: "cabang" kerja. Setiap orang punya cabang sendiri supaya tidak saling mengganggu.
- **Commit**: menyimpan perubahan yang sudah kamu buat, seperti menyimpan dokumen.
- **Push**: mengirim commit dari komputermu ke GitHub.
- **Pull**: mengambil perubahan terbaru dari GitHub ke komputermu.
- **Pull Request (PR)**: permintaan agar kode dari cabangmu digabung ke `main`. Teman lain akan memeriksa dulu sebelum digabung.

## Langkah kerja setiap hari

Ikuti urutan ini setiap kali mulai mengerjakan:

1. **Ambil kode terbaru.** Pindah ke `main`, lalu ambil perubahan dari GitHub.
2. **Pindah ke cabang sendiri.** Misalnya Orang 1 pindah ke `orang1-sepeda`.
3. **Gabungkan kode terbaru ke cabangmu.** Ini supaya kode di komputermu sama dengan yang terbaru.
4. **Kerjakan fitur.** Tulis kode untuk satu fitur saja dalam satu waktu.
5. **Simpan (commit)** dengan pesan singkat yang menjelaskan fitur, misalnya "Tambah fitur tambah sepeda".
6. **Kirim (push)** ke GitHub.
7. **Buat Pull Request** di GitHub, lalu beri tahu tim.

Contoh perintah untuk Orang 1 (ketik satu per satu di terminal):

```
git checkout main
git pull
git checkout orang1-sepeda
git merge main
```

Setelah selesai menulis kode:

```
git add .
git commit -m "Tambah fitur tambah sepeda"
git push origin orang1-sepeda
```

Nama branch sesuai orangnya:

- Orang 1: `orang1-sepeda`
- Orang 2: `orang2-penyewa`
- Orang 3: `orang3-admin`
- Orang 4: `orang4-main`

## Aturan penting

1. **Jangan langsung kerja di `main`.** Selalu pakai cabang sendiri.
2. **Commit sedikit-sedikit.** Satu commit untuk satu fitur. Lebih mudah dicari kalau ada masalah.
3. **Sebelum mulai coding, selalu ambil kode terbaru** (langkah 1 sampai 3 di atas).
4. **Tanya dulu sebelum mengubah bagian orang lain.** Kalau perlu memanggil fitur milik teman, sepakati nama dan bentuknya dulu.
5. **Orang 4 yang menggabungkan ke `main`.** Setelah Pull Request disetujui, Orang 4 yang klik merge dan mengecek program masih berjalan.
6. **Bagian `Main.java`**: Orang 1 di bagian bawah, Orang 4 di bagian atas. Jangan mengedit area orang lain tanpa bilang.

## Kalau ada konflik

Konflik artinya dua orang mengubah baris yang sama. Git akan menandai bagian itu dengan tanda `<<<<<<<` dan `>>>>>>>`.

Cara mengatasinya:
1. Buka file yang bermasalah.
2. Pilih kode yang benar, atau gabungkan keduanya.
3. Hapus tanda `<<<<<<<`, `=======`, dan `>>>>>>>`.
4. Simpan dengan commit baru.

Kalau tidak yakin, tanya dulu ke orang yang menulis kode tersebut. Jangan asal memilih.

## Cara menjalankan program

Buka terminal di folder proyek, lalu ketik:

```
javac src/*.java
java -cp src Main
```

## Akun admin untuk demo

- Username: `admin`
- Password: `admin123`

Ganti jika kelompok kalian sudah punya akun lain, dan pastikan sama dengan yang ada di kode.
