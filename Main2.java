
package pertemuan10;


public class Main2 {
    public static void main(String[] args) {
        Mobil m = new Mobil();
        m.nama = "Avanza";
        m.jenis = "Darat";
        m.informasi();

        Pesawat p = new Pesawat();
        p.nama = "Boeing";
        p.jenis = "Udara";
        p.informasi();

        KapalLaut k = new KapalLaut();
        k.nama = "Pelni";
        k.jenis = "Laut";
        k.informasi();
    }
}
