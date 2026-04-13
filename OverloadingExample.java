@author HYPE R Series
 */
public class OverloadingExample {

    // Method overloading (nama sama, parameter berbeda)
    int hitung(int a, int b) {
        return a + b;
    }

    int hitung(int a, int b, int c) {
        return a + b + c;
    }

    double hitung(double a, double b) {
        return a + b;
    }

    public static void main(String[] args) {

        // objek HARUS sama persis dengan nama class
        OverloadingExample obj = new OverloadingExample();

        System.out.println("=== PROGRAM OVERLOADING ===");
        System.out.println("Hasil 2 angka   : " + obj.hitung(5, 3));
        System.out.println("Hasil 3 angka   : " + obj.hitung(5, 3, 2));
        System.out.println("Hasil double    : " + obj.hitung(2.5, 3.5));
    }
}
