package tuprak1;

public class Pecahan {
    int pembilang;
    int penyebut;

    // Constructor
    public Pecahan(int pembilang, int penyebut) {
        this.pembilang = pembilang;
        this.penyebut = penyebut;
    }

    // ── Static Methods ──
    public static Pecahan penjumlahan(Pecahan a, Pecahan b) {
        int p = (a.pembilang * b.penyebut) + (b.pembilang * a.penyebut);
        int q = a.penyebut * b.penyebut;
        return new Pecahan(p, q);
    }

    public static Pecahan pengurangan(Pecahan a, Pecahan b) {
        int p = (a.pembilang * b.penyebut) - (b.pembilang * a.penyebut);
        int q = a.penyebut * b.penyebut;
        return new Pecahan(p, q);
    }

    // ── Non-static Methods ──
    public Pecahan perkalian(Pecahan lain) {
        return new Pecahan(
                this.pembilang * lain.pembilang,
                this.penyebut * lain.penyebut
        );
    }

    public Pecahan pembagian(Pecahan lain) {
        return new Pecahan(
                this.pembilang * lain.penyebut,
                this.penyebut * lain.pembilang
        );
    }

    public Pecahan sederhana() {
        int gcd = GCD(Math.abs(pembilang), Math.abs(penyebut));
        return new Pecahan(pembilang / gcd, penyebut / gcd);
    }

    // ── Helper Method ──
    private int GCD(int a, int b) {
        return (b == 0) ? a : GCD(b, a % b);
    }
}