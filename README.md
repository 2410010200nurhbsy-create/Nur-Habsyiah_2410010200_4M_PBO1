# Nur-Habsyiah_2410010200_4M_PBO1
Nur Habsyiah 2410010200

# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah contoh sederhana aplikasi Sistem Manajemen Stok Rayscake menggunakan Java sebagai tugas akhir dari mata kuliah pemrograman berbasis objek 1.

## Deskripsi

Aplikasi ini menerima input berupa jumlah jenis kue, nama kue, serta kode kue, dan memberikan output berupa informasi detail dari inventaris tersebut seperti kategori, lokasi rak penyimpanan, tahun produksi, dan perhitungan PPN.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam pemrograman berorientasi objek (OOP) seperti Class, Object, Atribut, Method Constructor, Method Mutator, Method Accessor, Encapsulation, Inheritance, Overloading, Overriding, Seleksi, Perulangan, IO Sederhana, Array, dan Error Handling.

## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

1. **Class** adalah template atau blueprint dari object. Pada kode ini, `Kue`, `KueDetail`, dan `KueBeraksi` adalah contoh dari class.

```java
public class Kue {
    ...
}

public class KueDetail extends Kue {
    ...
}

public class KueBeraksi {
    ...
}
```

2. **Object** adalah instance dari class. Pada kode ini, `kues[i] = new KueDetail(nama, kode);` adalah contoh pembuatan object.

```java
kues[i] = new KueDetail(nama, kode);
```

3. **Atribut** adalah variabel yang ada dalam class. Pada kode ini, `nama` dan `kodeKue` adalah contoh atribut.
```java
String nama;
String kodeKue;
```

4. **Constructor** adalah method yang pertama kali dijalankan pada saat pembuatan object. Pada kode ini, constructor ada di dalam `class Kue` dan `KueDetail`.

```java
public Kue(String nama, String kodeKue) {
    this.nama = nama;
    this.kodeKue = kodeKue;
}

public KueDetail(String nama, String kodeKue) {
    super(nama, kodeKue);
}
```

5. **Mutator** atau setter digunakan untuk mengubah nilai dari suatu atribut. Pada kode ini, `setNama` dan `setKodeKue` adalah contoh method mutator.
```java
public void setNama(String nama) {
    this.nama = nama;
}

public void setKodeKue(String kodeKue) {
    this.kodeKue = kodeKue;
}
```

6. **Accessor** atau getter digunakan untuk mengambil nilai dari suatu atribut. Pada kode ini, `getNama`, `getKodeKue`, `getKategori`, `getLokasiRak`, dan `getTahunProduksi` adalah contoh method accessor.

```java
public String getNama() {
    return nama;
}

public String getKodeKue() {
    return kodeKue;
}
```

7. **Encapsulation** adalah konsep menyembunyikan data dengan membuat atribut menjadi private dan hanya bisa diakses melalui method. Pada kode ini, `atribut nama` dan `kodeKue` dienkapsulasi dan hanya bisa diakses melalui method getter dan setter.

```java
private String nama;
private String kodeKue;
```

8. **Inheritance** adalah konsep di mana sebuah class bisa mewarisi property dan method dari class lain. Pada kode ini, `KueDetail` mewarisi `Kue` dengan sintaks `extends`.


```java
public class KueDetail extends Kue {
    ...
}
```

9. **Polymorphism** adalah konsep di mana sebuah nama dapat digunakan untuk merujuk ke beberapa tipe atau bentuk objek berbeda. Ini memungkinkan metode-metode dengan nama yang sama untuk berperilaku berbeda tergantung pada tipe objek yang mereka manipulasi, polymorphism bisa berbentuk Overloading ataupun Overriding. Pada kode ini, method `displayInfo(String)` di `Kue` merupakan overloading method `displayInfo` dan `displayInfo` di `KueDetail` merupakan override dari method `displayInfo` di `Kue`.

```java
public String displayInfo(String statusToko) {
    return displayInfo() + "\nStatus Toko: " + statusToko;
}

@Override
public String displayInfo() {
    ...
}
```

10. **Seleksi** adalah statement kontrol yang digunakan untuk membuat keputusan berdasarkan kondisi. Pada kode ini, digunakan seleksi `if else` dalam method `getKategori` dan seleksi `switch` dalam method `getLokasiRak`.

```java
public String getKategori() {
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

public String getLokasiRak() {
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
```

11. **Perulangan** adalah  statement kontrol yang digunakan untuk menjalankan blok kode berulang kali. Pada kode ini, digunakan loop `for` untuk meminta input dan menampilkan data.

```java
for (int i = 0; i < kues.length; i++) {
    ...
}
```

12. **Input Output Sederhana** digunakan untuk menerima input dari user dan menampilkan output ke user. Pada kode ini, digunakan class `Scanner` untuk menerima input dan method `System.out.println` untuk menampilkan output.

```java
Scanner in = new Scanner(System.in);
System.out.print("Nama Kue : ");
String nama = in.nextLine();

System.out.println("\n[Index Array ke-" + i + "]");
System.out.println(kues[i].displayInfo());
```

13. **Array** adalah struktur data yang digunakan untuk menyimpan beberapa nilai dalam satu variabel. Pada kode ini, `KueDetail[] kues = new KueDetail[jml];` adalah contoh penggunaan array.

```java
KueDetail[] kues = new KueDetail[jml];
```

14. **Error Handling** 
digunakan untuk menangani error yang mungkin terjadi saat runtime. Pada kode ini, digunakan `try catch` untuk menangani error.
 
```java
try {
    // code that might throw an exception
} catch (Exception e) {
    System.out.println("Ada kesalahan input data: " + e.getMessage());
}
```

## Usulan nilai

| No  | Materi         |  Nilai  |
| :-: | -------------- | :-----: |
|  1  | Class          |    5    |
|  2  | Object         |    5    |
|  3  | Atribut        |    5    |
|  4  | Constructor    |    5    |
|  5  | Mutator        |    5    |
|  6  | Accessor       |    5    |
|  7  | Encapsulation  |    5    |
|  8  | Inheritance    |    5    |
|  9  | Polymorphism   |   10    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      | **100** |

## Pembuat
Nama: Nur Habsyiah

NPM: 2410010200

Kelas: 4M