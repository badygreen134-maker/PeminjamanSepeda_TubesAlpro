class Sepeda {
     String id;
     String jenis;
     int hargaSewa;
     String status;

     Sepeda(String id, String jenis, int hargaSeWa) {
          this.id = id;
          this.jenis = jenis;
          this .hargaSewa = hargaSeWa;
          this.status = "Tersedia";
     }
}

class DataSepeda{
     private Sepeda[] daftar = new Sepeda[100];
     private int jumlahSepeda = 0;

     DataSepeda() {
          tambah("S01", "Gunung", 20000);
          tambah("S02", "Lipat", 15000);
          tambah("S03", "Racing", 25000);
     }

     boolean tambah(String id, String jenis, int hargaSewa) {
          if (cariById(id) != null || jumlahSepeda == daftar.length) return false;
          daftar[jumlahSepeda++] = new Sepeda(id, jenis, hargaSewa);
          return true;
     }
     Sepeda cariById(String id) {
          for (int i = 0; i < jumlahSepeda; i++) {
               if (daftar[i].id.equals(id)) return daftar[i];
          }
          return null;
     }

     void tampilkanSemua() {
          for (int i = 0; i < jumlahSepeda; i++) {
               Sepeda s = daftar[i];
               System.out.println(s.id + " | " + s.jenis + " | " + s.hargaSewa + " | " + s.status);
          }
     }


}

     

