import java.util.Scanner;

public class 1arraypulsa {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // ─────────────────────────────────────────
        //  Konstanta
        // ─────────────────────────────────────────
        final int BIAYA_ADMIN   = 2_000;

        }

        // ─────────────────────────────────────────
        //  Deklarasi array 1 dimensi
        // ─────────────────────────────────────────
        String[] namaPelanggan  = new String[jumlahPelanggan];
        String[] namaProvider   = new String[jumlahPelanggan];
        String[] jenisPaket     = new String[jumlahPelanggan];
        int[]    nominalPulsa   = new int[jumlahPelanggan];
        int[]    biayaAdmin     = new int[jumlahPelanggan];
        double[] cashback       = new double[jumlahPelanggan];
        double[] totalBayar     = new double[jumlahPelanggan];

        // Provider yang tersedia
        String[] daftarProvider = {"Telkomsel", "Indosat", "XL", "Tri", "Smartfren"};

        // Jenis paket yang tersedia
        String[] daftarPaket = {"Pulsa Reguler", "Paket Data", "Paket Telepon", "Paket SMS", "Paket Combo"};

        // Nominal yang tersedia: 15rb, 25rb, 50rb, 100rb
        int[] daftarNominal = {15_000, 25_000, 50_000, 100_000};

        System.out.println();
        System.out.println("+===========================================+");
        System.out.println("|     INPUT DATA TRANSAKSI PELANGGAN       |");
        System.out.println("+===========================================+");

        // ─────────────────────────────────────────
        //  Loop input data setiap pelanggan
        // ─────────────────────────────────────────
        for (int i = 0; i < jumlahPelanggan; i++) {
            System.out.println("\n--- Pelanggan ke-" + (i + 1) + " ---");

            // Nama pelanggan
            System.out.print("Nama Pelanggan       : ");
            namaPelanggan[i] = sc.nextLine().trim();

            // Pilih Provider (switch)
            System.out.println("Pilih Provider:");
            for (int j = 0; j < daftarProvider.length; j++) {
                System.out.println("  " + (j + 1) + ". " + daftarProvider[j]);
            }
            int pilihanProvider = 0;
            while (pilihanProvider < 1 || pilihanProvider > daftarProvider.length) {
                System.out.print("Pilihan [1-" + daftarProvider.length + "]         : ");
                try { pilihanProvider = Integer.parseInt(sc.nextLine().trim()); }
                catch (NumberFormatException e) { pilihanProvider = 0; }
                if (pilihanProvider < 1 || pilihanProvider > daftarProvider.length)
                    System.out.println("[!] Pilihan tidak valid.");
            }
            switch (pilihanProvider) {
                case 1: namaProvider[i] = daftarProvider[0]; break;
                case 2: namaProvider[i] = daftarProvider[1]; break;
                case 3: namaProvider[i] = daftarProvider[2]; break;
                case 4: namaProvider[i] = daftarProvider[3]; break;
                case 5: namaProvider[i] = daftarProvider[4]; break;
                default: namaProvider[i] = "Tidak Diketahui";
            }

            // Pilih Jenis Paket (switch)
            System.out.println("Pilih Jenis Paket:");
            for (int j = 0; j < daftarPaket.length; j++) {
                System.out.println("  " + (j + 1) + ". " + daftarPaket[j]);
            }
            int pilihanPaket = 0;
            while (pilihanPaket < 1 || pilihanPaket > daftarPaket.length) {
                System.out.print("Pilihan [1-" + daftarPaket.length + "]         : ");
                try { pilihanPaket = Integer.parseInt(sc.nextLine().trim()); }
                catch (NumberFormatException e) { pilihanPaket = 0; }
                if (pilihanPaket < 1 || pilihanPaket > daftarPaket.length)
                    System.out.println("[!] Pilihan tidak valid.");
            }
            switch (pilihanPaket) {
                case 1: jenisPaket[i] = daftarPaket[0]; break;
                case 2: jenisPaket[i] = daftarPaket[1]; break;
                case 3: jenisPaket[i] = daftarPaket[2]; break;
                case 4: jenisPaket[i] = daftarPaket[3]; break;
                case 5: jenisPaket[i] = daftarPaket[4]; break;
                default: jenisPaket[i] = "Tidak Diketahui";
            }

            // Pilih Nominal
            System.out.println("Pilih Nominal Pulsa:");
            for (int j = 0; j < daftarNominal.length; j++) {
                System.out.println("  " + (j + 1) + ". Rp " + formatRupiah(daftarNominal[j]));
            }
            int pilihanNominal = 0;
            while (pilihanNominal < 1 || pilihanNominal > daftarNominal.length) {
                System.out.print("Pilihan [1-" + daftarNominal.length + "]         : ");
                try { pilihanNominal = Integer.parseInt(sc.nextLine().trim()); }
                catch (NumberFormatException e) { pilihanNominal = 0; }
                if (pilihanNominal < 1 || pilihanNominal > daftarNominal.length)
                    System.out.println("[!] Pilihan tidak valid.");
            }
            nominalPulsa[i] = daftarNominal[pilihanNominal - 1];

            // Hitung biaya admin
            biayaAdmin[i] = BIAYA_ADMIN;

            // Hitung cashback (if)
            if (nominalPulsa[i] > 100_000) {
                cashback[i] = nominalPulsa[i] * 0.15;
            } else if (nominalPulsa[i] > 50_000) {
                cashback[i] = nominalPulsa[i] * 0.10;
            } else {
                cashback[i] = 0;
            }

            // Total bayar = nominal + admin - cashback
            totalBayar[i] = nominalPulsa[i] + biayaAdmin[i] - cashback[i];

            System.out.println("[OK] Data pelanggan ke-" + (i + 1) + " berhasil disimpan.");
        }

        // ─────────────────────────────────────────
        //  Tampilkan struk semua pelanggan
        // ─────────────────────────────────────────
        System.out.println();
        System.out.println("+===========================================+");
        System.out.println("|      STRUK TRANSAKSI SEMUA PELANGGAN     |");
        System.out.println("+===========================================+");

        double grandTotal = 0;
        double grandCashback = 0;

        for (int i = 0; i < jumlahPelanggan; i++) {
            System.out.println();
            System.out.println("+-------------------------------------------+");
            System.out.printf("| Pelanggan #%-2d                             |%n", i + 1);
            System.out.println("+-------------------------------------------+");
            System.out.printf("|  Nama         : %-27s|%n", namaPelanggan[i]);
            System.out.printf("|  Provider     : %-27s|%n", namaProvider[i]);
            System.out.printf("|  Jenis Paket  : %-27s|%n", jenisPaket[i]);
            System.out.printf("|  Nominal      : %-27s|%n", "Rp " + formatRupiah(nominalPulsa[i]));
            System.out.printf("|  Biaya Admin  : +%-26s|%n", "Rp " + formatRupiah(biayaAdmin[i]));

            // if untuk tampil cashback
            if (cashback[i] > 0) {
                String pctLabel = nominalPulsa[i] > 100_000 ? "15%" : "10%";
                System.out.printf("|  Cashback(%s) : -%-25s|%n",
                    pctLabel, "Rp " + formatRupiah((long) cashback[i]));
                System.out.println("+-------------------------------------------+");
                System.out.printf("|  TOTAL BAYAR  : %-27s|%n", "Rp " + formatRupiah((long) totalBayar[i]));
                System.out.printf("|  Hemat        : %-27s|%n", "Rp " + formatRupiah((long) cashback[i]));
            } else {
                System.out.printf("|  Cashback     : %-27s|%n", "Rp 0 (tidak ada)");
                System.out.println("+-------------------------------------------+");
                System.out.printf("|  TOTAL BAYAR  : %-27s|%n", "Rp " + formatRupiah((long) totalBayar[i]));
            }
            System.out.println("+-------------------------------------------+");

            grandTotal    += totalBayar[i];
            grandCashback += cashback[i];
        }

        // ─────────────────────────────────────────
        //  Ringkasan akhir
        // ─────────────────────────────────────────
        System.out.println();
        System.out.println("+==========================================+");
        System.out.println("|           RINGKASAN TRANSAKSI            |");
        System.out.println("+==========================================+");
        System.out.printf("|  Total Pelanggan  : %-22d|%n", jumlahPelanggan);
        System.out.printf("|  Total Cashback   : Rp %-19s|%n", formatRupiah((long) grandCashback));
        System.out.printf("|  GRAND TOTAL      : Rp %-19s|%n", formatRupiah((long) grandTotal));
        System.out.println("+==========================================+");

        sc.close();
    }

    // ─────────────────────────────────────────
    //  Helper format Rupiah
    // ─────────────────────────────────────────
    static String formatRupiah(long angka) {
        String s = String.valueOf(angka);
        StringBuilder sb = new StringBuilder();
        int sisa = s.length() % 3;
        if (sisa > 0) sb.append(s, 0, sisa);
        for (int i = sisa; i < s.length(); i += 3) {
            if (sb.length() > 0) sb.append('.');
            sb.append(s, i, i + 3);
        }
        return sb.toString();
    }
}