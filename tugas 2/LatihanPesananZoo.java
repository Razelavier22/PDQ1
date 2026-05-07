import java.util.Scanner;

public class LatihanPesananZoo {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        String[] kategori = new String[0];
        int[] harga     = new int[0];
        int[] jmlTiket  = new int[0];
        int menu = 0, jmlData = 0;

        do {
            System.out.println("\n==========================================");
            System.out.println("   Selamat Datang di SurabayaZoo Tiket   ");
            System.out.println("==========================================");
            System.out.println("1. Input Kategori dan Harga");
            System.out.println("2. Input Jumlah Beli");
            System.out.println("3. Lihat Total Bayar");
            System.out.println("4. Keluar Program");
            System.out.println("------------------------------------------");
            System.out.print("Pilih menu : ");

            // Validasi input menu
            if (!input.hasNextInt()) {
                System.out.println("[!] Input tidak valid. Masukkan angka 1-4.");
                input.next();
                continue;
            }
            menu = input.nextInt();
            input.nextLine();

            switch (menu) {
                case 1:
                    System.out.println("\n----- Input Kategori dan Harga -----");
                    System.out.print("Jumlah kategori tiket: ");

                    // Validasi jumlah data
                    while (!input.hasNextInt() || (jmlData = input.nextInt()) <= 0) {
                        System.out.print("[!] Masukkan angka lebih dari 0: ");
                        input.nextLine();
                    }
                    input.nextLine();

                    // Deklarasi ulang array
                    kategori  = new String[jmlData];
                    harga     = new int[jmlData];
                    jmlTiket  = new int[jmlData]; // reset juga jmlTiket

                    // Input data
                    for (int i = 0; i < jmlData; i++) {
                        System.out.println("\n[ Kategori ke-" + (i + 1) + " ]");
                        System.out.print("Nama kategori : ");
                        kategori[i] = input.nextLine();

                        System.out.print("Harga tiket   : Rp ");
                        while (!input.hasNextInt() || (harga[i] = input.nextInt()) < 0) {
                            System.out.print("[!] Masukkan harga yang valid: Rp ");
                            input.nextLine();
                        }
                        input.nextLine();
                    }

                    // Tampilkan hasil input
                    System.out.println("\n----- Data Kategori Tersimpan -----");
                    System.out.printf("%-5s %-20s %s%n", "No", "Kategori", "Harga");
                    System.out.println("-----------------------------------");
                    for (int i = 0; i < jmlData; i++) {
                        System.out.printf("%-5d %-20s Rp%,d%n", (i + 1), kategori[i], harga[i]);
                    }
                    break;

                case 2:
                    // Validasi: menu 1 harus diisi dulu
                    if (jmlData == 0 || kategori.length == 0) {
                        System.out.println("[!] Harap isi kategori dan harga terlebih dahulu (Menu 1).");
                        break;
                    }

                    System.out.println("\n----- Input Jumlah Tiket yang Dibeli -----");
                    System.out.printf("%-5s %-20s %s%n", "No", "Kategori", "Harga");
                    System.out.println("------------------------------------------");
                    for (int i = 0; i < jmlData; i++) {
                        System.out.printf("%-5d %-20s Rp%,d%n", (i + 1), kategori[i], harga[i]);
                    }
                    System.out.println("------------------------------------------");

                    for (int i = 0; i < jmlData; i++) {
                        System.out.print("Jumlah tiket [" + kategori[i] + "]: ");
                        while (!input.hasNextInt() || (jmlTiket[i] = input.nextInt()) < 0) {
                            System.out.print("[!] Masukkan jumlah yang valid: ");
                            input.nextLine();
                        }
                        input.nextLine();
                    }
                    System.out.println("Data jumlah tiket berhasil disimpan!");
                    break;

                case 3:
                    // Validasi: menu 1 harus diisi dulu
                    if (jmlData == 0 || kategori.length == 0) {
                        System.out.println("[!] Harap isi kategori dan harga terlebih dahulu (Menu 1).");
                        break;
                    }

                    // Hitung total (reset tiap kali menu 3 dipilih)
                    int total      = 0;
                    int totalTiket = 0;

                    System.out.println("\n==========================================");
                    System.out.println("           STRUK PEMBELIAN TIKET          ");
                    System.out.println("             SurabayaZoo                  ");
                    System.out.println("==========================================");
                    System.out.printf("%-20s %-5s %-12s %s%n", "Kategori", "Qty", "Harga", "Subtotal");
                    System.out.println("------------------------------------------");

                    for (int i = 0; i < jmlData; i++) {
                        int subtotal = jmlTiket[i] * harga[i];
                        total      += subtotal;
                        totalTiket += jmlTiket[i];
                        System.out.printf("%-20s %-5d Rp%-10,d Rp%,d%n",
                            kategori[i], jmlTiket[i], harga[i], subtotal);
                    }

                    System.out.println("------------------------------------------");
                    System.out.printf("%-20s %-5d %14s Rp%,d%n",
                        "TOTAL", totalTiket, "", total);
                    System.out.println("==========================================");
                    System.out.println("   Terima kasih telah membeli tiket!      ");
                    System.out.println("==========================================");
                    break;

                case 4:
                    System.out.println("\nTerima kasih telah berkunjung ke SurabayaZoo!");
                    System.out.println("Sampai jumpa! :)");
                    input.close();
                    System.exit(0);
                    break;

                default:
                    System.out.println("[!] Pilihan tidak valid. Masukkan angka 1-4.");
            }

        } while (true);
    }
}