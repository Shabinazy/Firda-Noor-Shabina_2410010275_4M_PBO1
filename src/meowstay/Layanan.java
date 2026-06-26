// Nama : Firda Noor Shabina
// NPM : 2410010275

package meowstay;

public class Layanan {
    private String namaPemilik;
    protected double biayaDasar;

    public Layanan(String namaPemilik) {
        this.namaPemilik = namaPemilik;
        this.biayaDasar = 30000; //ini adalah biaya tetap sebagai biaya pendaftaran layanan MeowStay
    }

    public String getNamaPemilik() {
        return namaPemilik;
    }

    public void setNamaPemilik(String namaPemilik) {
        this.namaPemilik = namaPemilik;
    }

    public double hitungTotalBiaya() {
        return biayaDasar;
    }
} 
