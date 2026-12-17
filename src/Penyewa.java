
    static String[] idPenyewa = new String[MAKS];
    static String[] namaPenyewa = new String[MAKS];
    static int jumlahPenyewa = 0;

-

    static int bacaInt(String pesan) {
        while (true) {
            System.out.print(pesan);
            String s = input.nextLine().trim();
            try {
                return Integer.parseInt(s);
            } catch (NumberFormatException e) {
                System.out.println("Input harus berupa angka bulat.");
            }
        }
    }

    static int cariIndexTransaksi(String id) {
        for (int i = 0; i < jumlahTransaksi; i++) {
            if (idTransaksi[i].equalsIgnoreCase(id)) {
                return i;
            }
        }
        return -1;
    }

    static boolean adaPengajuanMenunggu(String idSpd) {
        for (int i = 0; i < jumlahTransaksi; i++) {
            if (idSepedaTrx[i].equalsIgnoreCase(idSpd) && statusTrx[i].equals("Menunggu Verifikasi")) {
                return true;
            }
        }
        return false;
    }



    static void tampilkanSepeda() {
        System.out.println("\n=== DAFTAR SEPEDA TERSEDIA ===");
        boolean ada = false;
        System.out.printf("%-8s %-18s %-12s%n", "ID", "Jenis", "Harga/Hari");
        System.out.println("-----------------------------------------");
        for (int i = 0; i < jumlahSepeda; i++) {
            if (statusSepeda[i].equals("Tersedia")) {
                System.out.printf("%-8s %-18s Rp%-10d%n", idSepeda[i], jenisSepeda[i], hargaSepeda[i]);
                ada = true;
            }
        }
        if (!ada) {
            System.out.println("Belum ada sepeda yang tersedia.");
        }
    }

-

    static void ajukanPeminjaman() {
        System.out.println("\n=== PENGAJUAN PEMINJAMAN ===");
        System.out.print("Nama penyewa : ");
        String nama = input.nextLine().trim();
        if (nama.isEmpty()) {
            System.out.println("Nama tidak boleh kosong.");
            return;
        }
        System.out.print("ID sepeda    : ");
        String idSpd = input.nextLine().trim();
        int durasi = bacaInt("Durasi (hari): ");

        // Validasi 
        int idx = cariIndexSepeda(idSpd);
        if (idx == -1) {
            System.out.println("Pengajuan gagal: ID sepeda tidak ditemukan.");
            return;
        }
        if (!statusSepeda[idx].equals("Tersedia")) {
            System.out.println("Pengajuan gagal: sepeda sedang tidak tersedia.");
            return;
        }
        if (durasi <= 0) {
            System.out.println("Pengajuan gagal: durasi harus lebih dari 0.");
            return;
        }
        if (adaPengajuanMenunggu(idSepeda[idx])) {
            System.out.println("Pengajuan gagal: sepeda ini sedang diajukan penyewa lain.");
            return;
        }
        if (jumlahPenyewa >= MAKS || jumlahTransaksi >= MAKS) {
            System.out.println("Pengajuan gagal: kapasitas data penuh.");
            return;
        }

        // Hitung estimasi biaya
        int total = hargaSepeda[idx] * durasi;

        // Simpan penyewa dan transaksi
        String idP = String.format("P%03d", jumlahPenyewa + 1);
        idPenyewa[jumlahPenyewa] = idP;
        namaPenyewa[jumlahPenyewa] = nama;
        jumlahPenyewa++;

        String idT = String.format("T%03d", jumlahTransaksi + 1);
        idTransaksi[jumlahTransaksi] = idT;
        idPenyewaTrx[jumlahTransaksi] = idP;
        idSepedaTrx[jumlahTransaksi] = idSepeda[idx];
        durasiTrx[jumlahTransaksi] = durasi;
        totalTrx[jumlahTransaksi] = total;
        statusTrx[jumlahTransaksi] = "Menunggu Verifikasi";
        jumlahTransaksi++;

        System.out.println("\nPengajuan berhasil dicatat.");
        System.out.println("ID Transaksi   : " + idT);
        System.out.println("Sepeda         : " + jenisSepeda[idx] + " (" + idSepeda[idx] + ")");
        System.out.println("Durasi         : " + durasi + " hari");
        System.out.println("Estimasi biaya : Rp" + total);
        System.out.println("Status         : Menunggu Verifikasi");
        System.out.println("Simpan ID transaksi untuk mengecek status.");
    }

    // cek status pengajuan 

    static void cekStatusPengajuan() {
        System.out.println("\n=== CEK STATUS PENGAJUAN ===");
        System.out.print("ID transaksi : ");
        String id = input.nextLine().trim();
        int idx = cariIndexTransaksi(id);
        if (idx == -1) {
            System.out.println("ID transaksi tidak ditemukan.");
            return;
        }
        int iSpd = cariIndexSepeda(idSepedaTrx[idx]);
        String nama = "-";
        for (int i = 0; i < jumlahPenyewa; i++) {
            if (idPenyewa[i].equals(idPenyewaTrx[idx])) {
                nama = namaPenyewa[i];
            }
        }
        System.out.println("ID Transaksi : " + idTransaksi[idx]);
        System.out.println("Penyewa      : " + nama);
        System.out.println("Sepeda       : " + jenisSepeda[iSpd] + " (" + idSepedaTrx[idx] + ")");
        System.out.println("Durasi       : " + durasiTrx[idx] + " hari");
        System.out.println("Total biaya  : Rp" + totalTrx[idx]);
        System.out.println("Status       : " + statusTrx[idx]);
    }



    static void menuPenyewa() {
        int pilih;
        do {
            System.out.println("\n===== MENU PENYEWA =====");
            System.out.println("1. Lihat sepeda tersedia");
            System.out.println("2. Cari sepeda berdasarkan ID");
            System.out.println("3. Ajukan peminjaman");
            System.out.println("4. Cek status pengajuan");
            System.out.println("0. Kembali");
            pilih = bacaInt("Pilih: ");
            switch (pilih) {
                case 1:
                    tampilkanSepeda();
                    break;
                case 2:
                    cariSepeda(); 
                    break;
                case 3:
                    ajukanPeminjaman();
                    break;
                case 4:
                    cekStatusPengajuan();
                    break;
                case 0:
                    break;
                default:
                    System.out.println("Pilihan tidak valid.");
            }
        } while (pilih != 0);
    }
