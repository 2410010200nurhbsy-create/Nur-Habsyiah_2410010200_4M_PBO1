package tugas_uas;

import java.util.Scanner;   
import java.util.ArrayList; // bonus materi arraylist 

public class KueBeraksi {
    public static void main(String[] args) {
        // error handling try catch biar kada crash pas di-run
        try {
            Scanner in = new Scanner(System.in);
            
            System.out.println("==========================================");
            System.out.println("     SISTEM MANAJEMEN STOK RAYSCAKE       ");
            System.out.println("==========================================");
            
            // DAFTAR 3 MENU 
            System.out.println("DAFTAR MENU ASLI RAYSCAKE:");
            System.out.println("1. Brownies Cheese Cake Caramel    (26-BR-01)");
            System.out.println("2. Cheese Cake                     (26-CH-01)");
            System.out.println("3. Cake Batik Ice Cream            (26-CH-02)");
            System.out.println("==========================================");
            
            System.out.print("Mau input berapa jenis kue? : ");
            int jml = in.nextInt();
            in.nextLine(); // luncati sisa enter
            System.out.println("------------------------------------------");

            // array biasa (kriteria utama uas)
            KueDetail[] kues = new KueDetail[jml];

            // arraylist (bonus )
            ArrayList<KueDetail> bonusList = new ArrayList<>();

            // perulangan for loop gasan input data
            for (int i = 0; i < kues.length; i++) {
                System.out.println("\n-> Masukkan Data Kue ke-" + (i + 1));
                System.out.print("Nama Kue : ");
                String nama = in.nextLine();
                
                System.out.print("Kode Kue (YY-XX-NN): ");
                String kode = in.nextLine();

                // validasi string biar kada error substring mun kodenya handap
                if (kode.length() < 8) {
                    System.out.println("Format kode keliru, otomatis diset ke 26-XX-00");
                    kode = "26-XX-00";
                }

                // bikin objek hanyar gres lalu masukkan ke array dan arraylist
                kues[i] = new KueDetail(nama, kode);
                bonusList.add(kues[i]);
            }

            // proses cetak rekapitulasi data akhir
            System.out.println("\n==========================================");
            System.out.println("          DATA INVENTARIS SELESAI         ");
            System.out.println("==========================================");
            
            double hargaUji = 45000; // simulasi harga rata-rata kue rayskake

            for (int i = 0; i < kues.length; i++) {
                System.out.println("\n[Index Array ke-" + i + "]");
                System.out.println(kues[i].displayInfo());
                
                double ppn = kues[i].hitungPajakPPN(hargaUji);
                System.out.println("Harga Jual  : Rp " + hargaUji);
                System.out.println("PPN (11%)   : Rp " + ppn);
                System.out.println("Total Akhir : Rp " + (hargaUji + ppn));
                System.out.println("------------------------------------------");
            }
            
            // panggil fungsi overloading
            System.out.println("\n>> Tes Fungsi Overloading Objek Pertama:");
            if (kues.length > 0) {
                System.out.println(kues[0].displayInfo("Tersedia di Toko (Rayskake)"));
            }

            // rekap cetak isi arraylist bonus modul 12
            System.out.println("\n==========================================");
            System.out.println(" REKAP ARRAYLIST (BONUS)");
            System.out.println("==========================================");
            System.out.println("Banyak kue di ArrayList: " + bonusList.size() + " data.");
            if (!bonusList.isEmpty()) {
                System.out.println("Kue pertama di list   : " + bonusList.get(0).getNama());
            }
            System.out.println("==========================================");

        } catch (Exception e) {
            System.out.println("Ada kesalahan input data: " + e.getMessage());
        }
    }
}