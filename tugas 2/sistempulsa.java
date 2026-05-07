import java.util.Scanner;

public class sistempulsa {

    // ──────────────────────────────────────────
    //  Konstanta cashback
    // ──────────────────────────────────────────
    static final int NOMINAL_CASHBACK_35 = 10_000;   // 35 %
    static final int NOMINAL_CASHBACK_5  = 50_000;   //  5 %

    // ──────────────────────────────────────────
    //  Hitung persen cashback
    // ──────────────────────────────────────────
    static double getPresentaseCashback(int nominal) {
        if (nominal == NOMINAL_CASHBACK_5)  return 5.0;
        if (nominal == NOMINAL_CASHBACK_35) return 35.0;
        return 0.0;
    }

    // ──────────────────────────────────────────
    //  Format Rupiah
    // ──────────────────────────────────────────
    static String formatRupiah(long angka) {
        String s    = String.valueOf(angka);
        StringBuilder sb = new StringBuilder();
        int sisa = s.length() % 3;
        if (sisa > 0) sb.append(s, 0, sisa);
        for (int i = sisa; i < s.length(); i += 3) {
            if (sb.length() > 0) sb.append('.');
            sb.append(s, i, i + 3);
        }
        return "Rp " + sb;
    }

    // ──────────────────────────────────────────
    //  Tampilkan menu nominal
    // ──────────────────────────────────────────
    static void tampilkanMenu() {
        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║         PILIH NOMINAL PULSA              ║");
        System.out.println("╠══════════════════════════════════════════╣");
        System.out.println("║  1. Rp  5.000   │  Tanpa cashback        ║");
        System.out.println("║  2. Rp 10.000   │  Cashback 35%  🎁      ║");
        System.out.println("║  3. Rp 20.000   │  Tanpa cashback        ║");
        System.out.println("║  4. Rp 25.000   │  Tanpa cashback        ║");
        System.out.println("║  5. Rp 50.000   │  Cashback  5%  🎁      ║");
        System.out.println("║  6. Rp100.000   │  Tanpa cashback        ║");
        System.out.println("║  7. Nominal Lain (input manual)          ║");
        System.out.println("║  0. Keluar                               ║");
        System.out.println("╚══════════════════════════════════════════╝");
    }

    // ──────────────────────────────────────────
    //  Ambil nominal dari pilihan menu
    // ──────────────────────────────────────────
    static int nominalDariPilihan(int pilihan, Scanner sc) {
        switch (pilihan) {
            case 1: return 5_000;
            case 2: return 10_000;
            case 3: return 20_000;
            case 4: return 25_000;
            case 5: return 50_000;
            case 6: return 100_000;
            case 7:
                System.out.print("  Masukkan nominal (Rp): ");
                int custom = sc.nextInt(); sc.nextLine();
                return custom;
            default: return -1;
        }
    }

    // ──────────────────────────────────────────
    //  Proses & tampilkan struk
    // ──────────────────────────────────────────
    static void prosesTransaksi(String nomorTujuan, int nominal) {
        double pctCashback  = getPresentaseCashback(nominal);
        long   nilaiCashback = Math.round(nominal * pctCashback / 100.0);
        long   totalBayar   = nominal - nilaiCashback;

        System.out.println();
        System.out.println("┌─────────────────────────────────────────┐");
        System.out.println("│            STRUK PEMBELIAN PULSA        │");
        System.out.println("├─────────────────────────────────────────┤");
        System.out.printf ("│  Nomor Tujuan  : %-23s│%n", nomorTujuan);
        System.out.printf ("│  Nominal Pulsa : %-23s│%n", formatRupiah(nominal));
        System.out.println("├─────────────────────────────────────────┤");

        if (pctCashback > 0) {
            System.out.printf("│  Cashback (%.0f%%)  : -%-21s│%n",
                    pctCashback, formatRupiah(nilaiCashback));
            System.out.println("├─────────────────────────────────────────┤");
            System.out.printf("│  TOTAL BAYAR   : %-23s│%n", formatRupiah(totalBayar));
            System.out.println("├─────────────────────────────────────────┤");
            System.out.printf("│  *** SELAMAT! Anda hemat %-16s│%n",
                    formatRupiah(nilaiCashback) + " ***");
        } else {
            System.out.printf("│  Cashback       : %-23s│%n", formatRupiah(0));
            System.out.println("├─────────────────────────────────────────┤");
            System.out.printf("│  TOTAL BAYAR   : %-23s│%n", formatRupiah(totalBayar));
        }

        System.out.println("└─────────────────────────────────────────┘");
        System.out.println("  Pulsa berhasil dikirim ke " + nomorTujuan);
        System.out.println();
    }

    // ──────────────────────────────────────────
    //  Main
    // ──────────────────────────────────────────
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("╔══════════════════════════════════════════╗");
        System.out.println("║       SISTEM PEMBELIAN PULSA v1.0        ║");
        System.out.println("║  Cashback: Rp10.000 = 35% | Rp50.000=5% ║");
        System.out.println("╚══════════════════════════════════════════╝");

        boolean lanjut = true;

        while (lanjut) {
            System.out.println();
            System.out.print("  Masukkan nomor tujuan: ");
            String nomorTujuan = sc.nextLine().trim();

            if (nomorTujuan.isEmpty()) {
                System.out.println("  [!] Nomor tidak boleh kosong.");
                continue;
            }

            tampilkanMenu();
            System.out.print("  Pilih [0-7]: ");

            int pilihan;
            try {
                pilihan = sc.nextInt(); sc.nextLine();
            } catch (Exception e) {
                sc.nextLine();
                System.out.println("  [!] Input tidak valid, coba lagi.");
                continue;
            }

            if (pilihan == 0) {
                System.out.println("  Terima kasih sudah menggunakan layanan kami!");
                break;
            }

            int nominal = nominalDariPilihan(pilihan, sc);

            if (nominal <= 0) {
                System.out.println("  [!] Nominal tidak valid.");
                continue;
            }

            // Konfirmasi
            double pct = getPresentaseCashback(nominal);
            System.out.println();
            System.out.println("  Konfirmasi:");
            System.out.println("  Nomor  : " + nomorTujuan);
            System.out.println("  Nominal: " + formatRupiah(nominal)
                    + (pct > 0 ? "  (Cashback " + (int)pct + "%)" : ""));
            System.out.print("  Lanjutkan? (y/n): ");
            String konfirmasi = sc.nextLine().trim().toLowerCase();

            if (konfirmasi.equals("y") || konfirmasi.equals("ya")) {
                prosesTransaksi(nomorTujuan, nominal);
            } else {
                System.out.println("  Transaksi dibatalkan.");
            }

            System.out.print("  Beli pulsa lagi? (y/n): ");
            String lagi = sc.nextLine().trim().toLowerCase();
            lanjut = lagi.equals("y") || lagi.equals("ya");
        }

        sc.close();
        System.out.println("  Sampai jumpa!");
    }
}