package Abstraction.abstractclass;
abstract class Hewan {
    String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    public abstract void suara();

    public void info() {
        System.out.println("Nama hewan: " + nama);
    }
}

class Kucing extends Hewan {
    public Kucing(String nama) {
        super(nama);
    }

    @Override
    public void suara() {
        System.out.println("Meong...!");
    }
}

class Anjing extends Hewan {
    public Anjing(String nama) {
        super(nama);
    }

    @Override
    public void suara() {
        System.out.println("Guk...!");
    }
}

public class MainAbstraction {
    public static void main(String[] args) {
        Hewan h1 = new Kucing("Kitty");
        Hewan h2 = new Anjing("Buddy");

        h1.info();
        h1.suara();
        h2.info();
        h2.suara();
    }
}
