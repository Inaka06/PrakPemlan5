package tuprak1;

public class Main {
    public static void main(String[] args) {
        Pecahan p1 = new Pecahan(3, 2);
        Pecahan p2 = new Pecahan(1, 4);

        // Static method
        Pecahan jumlah  = Pecahan.penjumlahan(p1, p2);
        Pecahan kurang  = Pecahan.pengurangan(p1, p2);

        // Non-static method
        Pecahan kali    = p1.perkalian(p2);
        Pecahan bagi    = p1.pembagian(p2);

        // Print manual
        System.out.println("p1          = " + p1.pembilang + "/" + p1.penyebut);
        System.out.println("p2          = " + p2.pembilang + "/" + p2.penyebut);

        System.out.println("Penjumlahan = "
                + jumlah.pembilang + "/" + jumlah.penyebut
                + " -> "
                + jumlah.sederhana().pembilang + "/" + jumlah.sederhana().penyebut);

        System.out.println("Pengurangan = "
                + kurang.pembilang + "/" + kurang.penyebut
                + " -> "
                + kurang.sederhana().pembilang + "/" + kurang.sederhana().penyebut);

        System.out.println("Perkalian   = "
                + kali.pembilang + "/" + kali.penyebut
                + " -> "
                + kali.sederhana().pembilang + "/" + kali.sederhana().penyebut);

        System.out.println("Pembagian   = "
                + bagi.pembilang + "/" + bagi.penyebut
                + " -> "
                + bagi.sederhana().pembilang + "/" + bagi.sederhana().penyebut);
    }
}