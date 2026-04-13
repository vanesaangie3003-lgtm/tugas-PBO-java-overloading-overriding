@author HYPE R Series
 */
// Class induk
class Kendaraan {
    void jalan() {
        System.out.println("Kendaraan sedang berjalan");
    }
}

// Class anak 1
class Mobil extends Kendaraan {
    @Override
    void jalan() {
        System.out.println("Mobil berjalan di jalan raya");
    }
}

// Class anak 2
class Motor extends Kendaraan {
    @Override
    void jalan() {
        System.out.println("Motor berjalan lebih lincah");
    }
}

// Class utama (harus sama dengan nama file)
public class OverridingKendaraan {

    public static void main(String[] args) {

        Kendaraan k = new Kendaraan();
        Mobil m = new Mobil();
        Motor mt = new Motor();

        System.out.println("=== PROGRAM OVERRIDING ===");
        k.jalan();   // method asli
        m.jalan();   // override
        mt.jalan();  // override
    }
}
