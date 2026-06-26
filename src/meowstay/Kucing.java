// Nama : Firda Noor Shabina
// NPM : 2410010275

package meowstay;


public class Kucing {
    private String namaKucing;
    private String rasKucing;

    public Kucing(String namaKucing, String rasKucing) { 
        this.namaKucing = namaKucing;
        this.rasKucing = rasKucing;
    } //constructor

    public String getNamaKucing() {
        return namaKucing;
    } 

    public void setNamaKucing(String namaKucing) {
        this.namaKucing = namaKucing;
    }

    public String getRasKucing() {
        return rasKucing;
    }

    public void setRasKucing(String rasKucing) {
        this.rasKucing = rasKucing;
    } //getter dan setter
}
