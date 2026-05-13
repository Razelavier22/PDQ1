import java.util.Scanner;

public class UTSSMT2 {

        static String formatRp(long n) {
        String angka = String.valueOf(n);
        String hasil = "";

            for (int i = 0; i < angka.length(); i++) {
            int sisaDigit = angka.length() - i;
            if (i > 0 && sisaDigit % 3 == 0) hasil += ".";
            hasil += angka.charAt(i);
            }
            return "Rp " + hasil;
            }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        int[] daftarNominal = {15000,20000,25000,30000,35000,40000,50000,60000,70000,80000,90000,100000};
        int ADMIN = 2000;
        System.out.print("YANG BELI BERAPA ORANG CAK E ? ");
        int n = Integer.parseInt(sc.nextLine().trim());
        
        int[] nominal   = new int[n];
        int[] admin     = new int[n];
        int[] cashback  = new int[n];
        int[] total     = new int[n];

        for (int i = 0; i < n; i++) {
            System.out.println("\n=== Pelanggan " + (i+1) + " ===");
            System.out.println("1. Rp 15.000");
            System.out.println("2. Rp 25.000");
            System.out.println("3. Rp 50.000");
            System.out.println("4. Rp 100.000");
            System.out.print("Pilih nominal [1-4]: ");
            int pilih = Integer.parseInt(sc.nextLine().trim());

            // switch pilihan nominal
            switch (pilih) {
                case 1: nominal[i] = daftarNominal[0]; break;
                case 2: nominal[i] = daftarNominal[1]; break;
                case 3: nominal[i] = daftarNominal[2]; break;
                case 4: nominal[i] = daftarNominal[3]; break;
                default:
                    System.out.println("Pilihan tidak valid, default Rp 15.000");
                    nominal[i] = daftarNominal[0];
            }
            admin[i] = ADMIN;
            // sistem cashback
            if (nominal[i] > 100000) {
                cashback[i] = (int)(nominal[i] * 0.15);
            } else if (nominal[i] > 50000) {
                cashback[i] = (int)(nominal[i] * 0.10);
            } else {
                cashback[i] = 0;
            }
            total[i] = nominal[i] + admin[i] - cashback[i];
        }
        int Total    = 0;
        int Cashback = 0;
            for (int i = 0; i < n; i++) {
            System.out.println("\nPelanggan " + (i+1));
            System.out.println("Nominal    : " + formatRp(nominal[i]));
            System.out.println("Biaya Admin: " + formatRp(admin[i]));
            System.out.println("Cashback   : " + formatRp(cashback[i]));
            System.out.println("Total Bayar: " + formatRp(total[i]));
            System.out.println("------------------------------");
            Total    += total[i];
            Cashback += cashback[i];
        }
        System.out.println("\nTotal Pelanggan : " + n);
        System.out.println("Total Cashback  : " + formatRp(Cashback));
        System.out.println("Grand Total     : " + formatRp(Total));
        System.out.println("==============================");

        sc.close();
    }
}