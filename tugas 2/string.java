import java.util.Scanner;  // Import the Scanner class

public class string {
  public static void main(String[] args) {
    Scanner input = new Scanner(System.in);  // Create a Scanner object
   
   
   // Tugas Praktikum 1 | Bu Edwin (by bu Pr)

        System.out.println(" Masukkan Nama Barang: ");
        String namaBarang = input.next();

        System.out.println("Masukkan Harga Barang: ");
        Double hargaBarang = input.nextDouble();

        System.out.println("Masukkan jumlah barang: ");
        Integer jumlahBarang = input.nextInt(); 

        Double totalBayar = hargaBarang * jumlahBarang;
        
        System.out.println("Total harga barang: " + totalBayar);

        System.out.println("");

        System.out.println("Data Trsanssksi");

        System.out.println("nama barang: "+namaBarang);
        System.out.println("harga barang: "+hargaBarang);
        System.out.println("jumlah barang: "+jumlahBarang);
        System.out.println("total bayar: "+totalBayar);
        
        

  }
}
