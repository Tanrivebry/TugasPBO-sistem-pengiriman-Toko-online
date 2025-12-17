package Sistempengirimantokoonline;

public abstract class Pengiriman {
    protected double berat;
    protected double jarak;

    public Pengiriman(double berat, double jarak) {
        this.berat = berat;
        this.jarak = jarak;
    }

    public abstract double hitungOngkir();
    public abstract String estimasiPengiriman();
    public abstract String getNamaLayanan();

    public void tampilkanRincian() {
        System.out.println("Layanan        : " + getNamaLayanan());
        System.out.println("Berat Paket    : " + berat + " kg");
        System.out.println("Jarak Kirim    : " + jarak + " km");
        System.out.println("Ongkir         : Rp " + hitungOngkir());
        System.out.println("Estimasi       : " + estimasiPengiriman());
    }
}

