package Abstraction.Enterface;

interface Kendaraan {
    void bergerak();
}

interface BahanBakar {
    void isiBahanBakar();
}

class Mobil implements Kendaraan, BahanBakar {
    @Override
    public void bergerak() {
        System.out.println("Mobil bergerak di jalan raya...");
    }

    @Override
    public void isiBahanBakar() {
        System.out.println("Mobil mengisi bensin...");
    }
}

public class MainInterface {
    public static void main(String[] args) {
        Mobil m = new Mobil();
        m.bergerak();
        m.isiBahanBakar();
    }
}
