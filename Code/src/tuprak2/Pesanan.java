package tuprak2;

public class Pesanan {
    final int HARGA_A = 100000;
    final int HARGA_B = 125000;
    final int HARGA_C = 175000;

    int jumlahA, jumlahB, jumlahC;

    public Pesanan(int jumlahA, int jumlahB, int jumlahC) {
        this.jumlahA = jumlahA;
        this.jumlahB = jumlahB;
        this.jumlahC = jumlahC;
    }

    private int getHargaA() {
        return (jumlahA > 100) ? 95000 : HARGA_A;
    }

    private int getHargaB() {
        return (jumlahB > 100) ? 120000 : HARGA_B;
    }

    private int getHargaC() {
        return (jumlahC > 100) ? 160000 : HARGA_C;
    }

    public long hitungTotalA() {
        return (long) jumlahA * getHargaA();
    }

    public long hitungTotalB() {
        return (long) jumlahB * getHargaB();
    }

    public long hitungTotalC() {
        return (long) jumlahC * getHargaC();
    }

    public void tampilkanStruk() {
        System.out.println("====== CV. Labkomdas ======");

        System.out.println("Jaket A : " + jumlahA + " buah");
        System.out.println("  Harga : Rp " + getHargaA() + "/biji");
        System.out.printf("  Total : Rp %,d%n", hitungTotalA());
        System.out.println();

        System.out.println("Jaket B : " + jumlahB + " buah");
        System.out.println("  Harga : Rp " + getHargaB() + "/biji");
        System.out.printf("  Total : Rp %,d%n", hitungTotalB());
        System.out.println();

        System.out.println("Jaket C : " + jumlahC + " buah");
        System.out.println("  Harga : Rp " + getHargaC() + "/biji");
        System.out.printf("  Total : Rp %,d%n", hitungTotalC());

        System.out.println("===========================");

        long grandTotal = hitungTotalA() + hitungTotalB() + hitungTotalC();
        System.out.printf("Grand Total : Rp %,d%n", grandTotal);
    }
}