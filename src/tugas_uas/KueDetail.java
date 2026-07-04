package tugas_uas;

// pewarisan pake keyword extends ke class induk
public class KueDetail extends Kue {

    public KueDetail(String nama, String kodeKue) {
        super(nama, kodeKue);
    }

    // seleksi pake if else untuk memecah kategori kue biar pas sama menu asli
    public String getKategori() {
        String kodeKat = getKodeKue().substring(3, 5); 
        if (kodeKat.equalsIgnoreCase("BR")) {
            return "Brownies / Kue Panggang";
        } else if (kodeKat.equalsIgnoreCase("CH")) {
            return "Cheese Cake / Dessert";
        } else if (kodeKat.equalsIgnoreCase("BT")) {
            return "Cake Batik / Ice Cream Dessert";
        } else {
            return "Kategori Kue Lainnya";
        }
    }

    // seleksi pake switch case buat nentuin posisi rak toko
    public String getLokasiRak() {
        String kodeRak = getKodeKue().substring(6, 8);
        switch (kodeRak) {
            case "01":
                return "Rak Etalase Utama (Rayskake Display)";
            case "02":
                return "Lemari Pendingin (Chiller Showcase)";
            case "03":
                return "Rak Display Samping (Kue Kering)";
            default:
                return "Gudang Penyimpanan Belakang";
        }
    }

    public int getTahunProduksi() {
        // ganti string teks ke int (penerapan exception)
        return Integer.parseInt(getKodeKue().substring(0, 2)) + 2000;
    }

    // ngitung nilai ppn pake variabel final konstanta
    public double hitungPajakPPN(double hargaKue) {
        final double PPN = 0.11; 
        return hargaKue * PPN;
    }

    // overriding method cetak dari class Kue
    @Override
    public String displayInfo() {
        return super.displayInfo() +
               "\nTahun Produksi: " + getTahunProduksi() +
               "\nKategori Kue  : " + getKategori() +
               "\nLokasi Simpan : " + getLokasiRak();
    }
}