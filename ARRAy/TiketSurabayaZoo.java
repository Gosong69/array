import java.util.Scanner;

public class TiketSurabayaZoo {
    public static void main(String[] args) {
        Scanner v = new Scanner(System.in);

        String[] kategori = null;
        int[] harga = null;
        int[] jumlahBeli = null;
        int pilihan;
        int jmlKat = 0;

        do {
            System.out.println("\n================================");
            System.out.println("  Pemesanan Tiket SurabayaZoo");
            System.out.println("================================");
            System.out.println("1. Input Kategori dan Harga");
            System.out.println("2. Input jumlah beli");
            System.out.println("3. Lihat total bayar");
            System.out.println("4. Keluar program");
            System.out.print("Pilih menu: ");
            pilihan = v.nextInt();
            v.nextLine();

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan jumlah kategori: ");
                    jmlKat = v.nextInt();
                    v.nextLine();

                    kategori = new String[jmlKat];
                    harga = new int[jmlKat];
                    jumlahBeli = new int[jmlKat];

                    for (int i = 0; i < jmlKat; i++) {
                        System.out.print("Nama kategori ke-" + (i + 1) + ": ");
                        kategori[i] = v.nextLine();
                        System.out.print("Harga kategori " + kategori[i] + ": ");
                        harga[i] = v.nextInt();
                        v.nextLine();
                    }
                    System.out.println("Data kategori berhasil disimpan!");
                    break;

                case 2:
                    if (kategori == null) {
                        System.out.println("Silakan input kategori dulu (menu 1)!");
                    } else {
                        System.out.println("\nDaftar Kategori:");
                        for (int i = 0; i < jmlKat; i++) {
                            System.out.println((i + 1) + ". " + kategori[i] + " - Rp" + harga[i]);
                        }
                        System.out.println();
                        for (int i = 0; i < jmlKat; i++) {
                            System.out.print("Jumlah beli tiket " + kategori[i] + ": ");
                            jumlahBeli[i] = v.nextInt();
                        }
                        v.nextLine();
                        System.out.println("Jumlah beli berhasil disimpan!");
                    }
                    break;

                case 3:
                    if (kategori == null) {
                        System.out.println("Belum ada data! Silakan input menu 1 dan 2 dulu.");
                    } else {
                        int totalBayar = 0;
                        System.out.println("\n--- RINCIAN PEMBAYARAN ---");
                        for (int i = 0; i < jmlKat; i++) {
                            int subtotal = harga[i] * jumlahBeli[i];
                            System.out.println(kategori[i] + " : " + jumlahBeli[i] + " x Rp" + harga[i] + " = Rp" + subtotal);
                            totalBayar += subtotal;
                        }
                        System.out.println("--------------------------");
                        System.out.println("TOTAL BAYAR: Rp" + totalBayar);
                    }
                    break;

                case 4:
                    System.out.println("Terima kasih! Selamat berkunjung ke SurabayaZoo.");
                    break;

                default:
                    System.out.println("Menu tidak tersedia!");
                    break;
            }

        } while (pilihan != 4);

        v.close();
    }
}
