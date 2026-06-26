// Nama : Firda Noor Shabina
// NPM : 2410010275

package meowstay;

 // inheritance dari class Layanan
public class LayananPenitipan extends Layanan {
    private int lamaMenginap;
    private String ukuranKandang;
    private String tipeMakanan; 

    public LayananPenitipan(String namaPemilik, int lamaMenginap, String ukuranKandang, String tipeMakanan) {
        super(namaPemilik);
        this.lamaMenginap = lamaMenginap;
        this.ukuranKandang = ukuranKandang;
        this.tipeMakanan = tipeMakanan;
    }

    @Override
    public double hitungTotalBiaya() {
        double tarifKandang = 0;
        double tarifMakanan = 0; // polymorphism override dari fungsi di class Layanan

        if (ukuranKandang.equalsIgnoreCase("Besar")) {
            tarifKandang = 50000;
        } else {
            tarifKandang = 35000;
        }

        if (tipeMakanan.equalsIgnoreCase("Disediakan")) {
            tarifMakanan = 15000;
        } else {
            tarifMakanan = 0;
        }  // seleksi memakai if-else biasa untuk menentukan harga 

        return (biayaDasar + tarifKandang + tarifMakanan) * lamaMenginap; //menghitung total biaya
    }
}