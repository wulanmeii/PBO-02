public class HandPhone {
    String jenis_hp;
    int tahun_pembuatan;

    // Perbaikan: Urutan modifier dan tipe data
    public void setDataHP(String jenis, int tahun) {
        jenis_hp = jenis;
        tahun_pembuatan = tahun;
    }

    // Perbaikan: Menambahkan isi method (return)
    public String getJenisHP() {
        return jenis_hp;
    }

    public int getTahunPembuatan() {
        return tahun_pembuatan;
    }

    public static void main(String[] args) {
        HandPhone hp = new HandPhone();
        
        // Perbaikan: Memberikan nilai parameter yang jelas
        hp.setDataHP("SAMSUNG", 2023);
        
        // Perbaikan: Menampilkan hasil ke layar
        System.out.println("Jenis HP: " + hp.getJenisHP());
        System.out.println("Tahun: " + hp.getTahunPembuatan());
    }
}