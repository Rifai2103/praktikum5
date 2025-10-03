package Polymorphism.overloading;

class Matematika {
    public int tambah(int a, int b) {
        return a + b;
    }

    public int tambah(int a, int b, int c) {
        return a + b + c;
    }
}

public class MainOverloading {
    public static void main(String[] args) {
        Matematika m = new Matematika();
        System.out.println("Hasil 2 angka: " + m.tambah(5, 10));
        System.out.println("Hasil 3 angka: " + m.tambah(5, 10, 15));
    }
}
