# Proyek Akhir Pemrograman Berbasis Objek 1

Proyek ini adalah contoh sederhana aplikasi pengolahan data penitipan kucing bernama MeowStay menggunakan Java sebagai tugas akhir dari mata kuliah pemrograman berbasis objek 1.

## Deskripsi

Aplikasi ini menerima input berupa data check-in kucing (nama pemilik, nama kucing, ras, ukuran kandang, tipe makanan, dan lama menginap), dan memberikan output berupa rincian data registrasi beserta total biaya penitipan berdasarkan pilihan fasilitas serta menampilkan daftar kucing yang sedang menginap.

Aplikasi ini mengimplementasikan beberapa konsep penting dalam pemrograman berorientasi objek (OOP) seperti Class, Object, Atribut, Method Constructor, Method Mutator, Method Accessor, Encapsulation, Inheritance, Overloading, Overriding, Seleksi, Perulangan, IO Sederhana, Array, dan Error Handling.

## Penjelasan Kode

Berikut adalah bagian kode yang relevan dengan konsep OOP yang dijelaskan:

1. **Class** adalah template atau blueprint dari object. Pada kode ini, `Kucing`, `Layanan`, `LayananPenitipan`, dan `MeowstayBeraksi` adalah contoh dari class.

```bash
public class Kucing {
    ...
}

public class Layanan {
    ...
}

public class LayananPenitipan extends Layanan {
    ...
}

public class MeowstayBeraksi {
    ...
}
```

2. **Object** adalah instance dari class. Pada kode ini, `daftarKucing[jumlahKucing] = new Kucing(namaK, rasK);` adalah contoh pembuatan object.

```bash
daftarKucing[jumlahKucing] = new Kucing(namaK, rasK);
```

3. **Atribut** adalah variabel yang ada dalam class. Pada kode ini, `namaKucing` dan `rasKucing` adalah contoh atribut.

```bash
private String namaKucing;
private String rasKucing;
```

4. **Constructor** adalah method yang pertama kali dijalankan pada saat pembuatan object. Pada kode ini, constructor ada di dalam class `Kucing` dan `LayananPenitipan`.

```bash
public Kucing(String namaKucing, String rasKucing) { 
    this.namaKucing = namaKucing;
    this.rasKucing = rasKucing;
}

public LayananPenitipan(String namaPemilik, int lamaMenginap, String ukuranKandang, String tipeMakanan) {
    super(namaPemilik);
    this.lamaMenginap = lamaMenginap;
    this.ukuranKandang = ukuranKandang;
    this.tipeMakanan = tipeMakanan;
}
```

5. **Mutator** atau setter digunakan untuk mengubah nilai dari suatu atribut. Pada kode ini, `setNamaKucing` dan `setRasKucing` adalah contoh method mutator.

```bash
public void setNamaKucing(String namaKucing) {
    this.namaKucing = namaKucing;
}

public void setRasKucing(String rasKucing) {
    this.rasKucing = rasKucing;
}
```

6. **Accessor** atau getter digunakan untuk mengambil nilai dari suatu atribut. Pada kode ini, `getNamaKucing` dan `getRasKucing` adalah contoh method accessor.

```bash
public String getNamaKucing() {
    return namaKucing;
}

public String getRasKucing() {
    return rasKucing;
}
```

7. **Encapsulation** adalah konsep menyembunyikan data dengan membuat atribut menjadi private dan hanya bisa diakses melalui method. Pada kode ini, atribut `namaKucing` dan `rasKucing` dienkapsulasi dan hanya bisa diakses melalui method getter dan setter.

```bash
private String namaKucing;
private String rasKucing;
```

8. **Inheritance** adalah konsep di mana sebuah class bisa mewarisi property dan method dari class lain. Pada kode ini, `LayananPenitipan` mewarisi `Layanan` dengan sintaks `extends`.

```bash
public class LayananPenitipan extends Layanan {
    ...
}
```

9. **Polymorphism** adalah konsep di mana sebuah nama dapat digunakan untuk merujuk ke beberapa tipe atau bentuk objek berbeda. Ini memungkinkan metode-metode dengan nama yang sama untuk berperilaku berbeda tergantung pada tipe objek yang mereka manipulasi, polymorphism bisa berbentuk Overloading ataupun Overriding. Pada kode ini, method `hitungTotalBiaya()` di `LayananPenitipan` merupakan override dari method `hitungTotalBiaya()` di `Layanan`. *(Catatan: Proyek ini hanya mengimplementasikan Overriding dan tidak menggunakan Overloading)*.

```bash
@Override
public double hitungTotalBiaya() {
    ...
}
```

10. **Seleksi** adalah statement kontrol yang digunakan untuk membuat keputusan berdasarkan kondisi. Pada kode ini, digunakan seleksi `if-else` dalam method `hitungTotalBiaya()` untuk menentukan tarif kandang dan makanan.

```bash
if (ukuranKandang.equalsIgnoreCase("Besar")) {
    tarifKandang = 50000;
} else {
    tarifKandang = 35000;
}
```

11. **Perulangan** adalah statement kontrol yang digunakan untuk menjalankan blok kode berulang kali. Pada kode ini, digunakan loop `for` untuk menampilkan daftar kucing yang menginap dari array.

```bash
for (int i = 0; i < jumlahKucing; i++) {
    System.out.println((i + 1) + ". " + daftarKucing[i].getNamaKucing() + " (" + daftarKucing[i].getRasKucing() + ")");
}
```

12. **Input Output Sederhana** digunakan untuk menerima input dari user dan menampilkan output ke user. Pada kode ini, digunakan class `Scanner` untuk menerima input dan method `System.out.println` untuk menampilkan output.

```bash
Scanner input = new Scanner(System.in);
System.out.print("Nama Kucing : ");
String namaK = input.nextLine();

System.out.println("Kucing " + daftarKucing[jumlahKucing].getNamaKucing() + " sudah masuk data.");
```

13. **Array** adalah struktur data yang digunakan untuk menyimpan beberapa nilai dalam satu variabel. Pada kode ini, `Kucing[] daftarKucing = new Kucing[5];` adalah contoh penggunaan array.

```bash
Kucing[] daftarKucing = new Kucing[5];
```

14. **Error Handling** digunakan untuk menangani error yang mungkin terjadi saat runtime. Pada kode ini, digunakan `try catch` untuk menangani error parsing menu.

```bash
try {
    int menu = Integer.parseInt(input.nextLine());
    ...
} catch (Exception e) {
    System.out.println("Error: Tolong masukkan angka yang benar");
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
|  9  | Polymorphism   |    5    |
| 10  | Seleksi        |    5    |
| 11  | Perulangan     |    5    |
| 12  | IO Sederhana   |   10    |
| 13  | Array          |   15    |
| 14  | Error Handling |   15    |
|     | **TOTAL**      |  **95** |

## Pembuat

Nama: Firda Noor Shabina
NPM: 2410010275
