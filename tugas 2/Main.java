import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Masukkan Nama Barang: ");
        String namaBarang = input.next();

        System.out.println("Masukkan Harga Barang: ");
        Double hargaBarang = input.nextDouble();

        System.out.println("Masukkan Jumlah Barang: ");
        Integer jumlahBarang = input.nextInt();

        System.out.println("Nama Barang: " + namaBarang);
        System.out.println("Harga Barang: " + hargaBarang);
        System.out.println("Jumlah Barang: " + jumlahBarang);

        input.close();
    }
}