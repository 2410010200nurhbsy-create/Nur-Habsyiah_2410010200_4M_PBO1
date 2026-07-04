package tugas_uas;

public class Kue {
    // buat variabel private untuk enkapsulasi data
    private String nama;
    private String kodeKue; 

    // ini konstruktor utamanya
    public Kue(String nama, String kodeKue) {
        this.nama = nama;
        this.kodeKue = kodeKue;
    }

    // setter
    public void setNama(String nama) {
        this.nama = nama;
    }

    public void setKodeKue(String kodeKue) {
        this.kodeKue = kodeKue;
    }
    // getter
    public String getNama() {
        return nama;
    }

    public String getKodeKue() {
        return kodeKue;
    }

    // fungsi cetak standar untuk di override nanti
    public String displayInfo() {
        return "Nama Kue: " + nama + "\nKode Pr oduk: " + kodeKue;
    }

    // contoh overloading method (nama sama beda parameter)
    public String displayInfo(String statusToko) {
        return displayInfo() + "\nStatus Toko: " + statusToko;
    }
}