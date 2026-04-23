package jawaban2;

public class Kendaraan {
    private String jenis;
    private int durasi;
    private double totalBiaya;

    public Kendaraan(String jenis) {
        this.jenis = jenis;
    }

    // Overloading 1: input durasi langsung
    public void hitungBiaya(int durasi) {
        this.durasi = durasi;
        totalBiaya = durasi * getTarif();

        if (durasi > 5) {
            totalBiaya *= 0.9; // diskon 10%
        }
    }

    // Overloading 2: jam masuk & keluar
    public void hitungBiaya(int masuk, int keluar) {
        this.durasi = keluar - masuk;
        if (durasi < 0)
            durasi = 0;

        totalBiaya = durasi * getTarif();

        if (durasi > 5) {
            totalBiaya *= 0.9;
        }
    }

    private int getTarif() {
        switch (jenis.toLowerCase()) {
            case "motor":
                return 2000;
            case "mobil":
                return 5000;
            case "truk":
                return 8000;
            default:
                return 0;
        }
    }

    public double getTotalBiaya() {
        return totalBiaya;
    }

    public void tampilkan() {
        System.out.println("\n---- PARKING SUMMARY ----");
        System.out.println("Vehicle Type  : " + jenis);
        System.out.println("Parking Time  : " + durasi + " hour(s)");
        System.out.println("Total Fee     : Rp" + totalBiaya);
    }
}