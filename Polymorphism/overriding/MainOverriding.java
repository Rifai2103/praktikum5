package Polymorphism.overriding;

class Kendaraan {
    public void jalan() {
        System.out.println("Kendaraan sedang berjalan...");
    }
}

class Mobil extends Kendaraan {
    @Override
    public void jalan() {
        System.out.println("Mobil melaju di jalan raya...");
    }
}

class Motor extends Kendaraan {
    @Override
    public void jalan() {
        System.out.println("Motor melaju di jalan kecil...");
    }
}

public class MainOverriding {
    public static void main(String[] args) {
        Kendaraan k1 = new Mobil();  // Polymorphism
        Kendaraan k2 = new Motor();

        k1.jalan();  // Output: Mobil melaju di jalan raya...
        k2.jalan();  // Output: Motor melaju di jalan kecil...
    }
}
