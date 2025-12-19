import java.util.Scanner;

public class MainMinimarket {

    // ===== TUGAS 1 =====
    static String namaKasir = "Jipaa";
    static String idKasir = "213131231";

    // ===== TUGAS 2 =====
    static final int MAX = 10;
    static final double TAX = 0.11;

    static Item[] dataItem = new Item[MAX];
    static int jumlahData = 0;

    // ===== TUGAS 4 =====
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Identitas Kasir
        System.out.println("==== IDENTITAS KASIR ====");
        System.out.println("Nama Kasir : " + namaKasir);
        System.out.println("ID Kasir   : " + idKasir);

        int menu;
        do {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Tambah Item");
            System.out.println("2. Tampilkan Item");
            System.out.println("3. Transaksi Jual");
            System.out.println("4. Update Stok");
            System.out.println("0. Keluar");
            System.out.print("Pilih Menu : ");
            menu = input.nextInt();

            switch (menu) {
                case 1:
                    tambahItem(input);
                    break;
                case 2:
                    tampilItem();
                    break;
                case 3:
                    transaksiJual(input);
                    break;
                case 4:
                    updateStok(input);
                    break;
                case 0:
                    System.out.println("Program selesai...");
                    break;
                default:
                    System.out.println("Menu tidak valid!");
            }
        } while (menu != 0);
    }

    // ===== TUGAS 5 =====
    static void tambahItem(Scanner input) {
        if (jumlahData == MAX) {
            System.out.println("Data sudah penuh!");
            return;
        }

        System.out.print("Kode Barang : ");
        int kode = input.nextInt();
        System.out.print("Harga       : ");
        double harga = input.nextDouble();
        System.out.print("Stok        : ");
        int stok = input.nextInt();

        dataItem[jumlahData] = new Item(kode, harga, stok);
        jumlahData++;

        System.out.println("Item berhasil ditambahkan");
    }

    // ===== TUGAS 6 =====
    static void tampilItem() {
        System.out.println("\nNO   KODE   HARGA     STOK");
        for (int i = 0; i < jumlahData; i++) {
            if (dataItem[i].getStok() == 0) {
                continue;
            }
            System.out.println(
                    (i + 1) + "    " +
                    dataItem[i].getKode() + "   " +
                    dataItem[i].getHarga() + "   " +
                    dataItem[i].getStok()
            );
        }
    }

    // ===== TUGAS 7 =====
    static void transaksiJual(Scanner input) {
        System.out.print("Kode Barang : ");
        int kodeCari = input.nextInt();
        System.out.print("Jumlah Beli : ");
        int jumlahBeli = input.nextInt();

        boolean ditemukan = false;

        for (int i = 0; i < jumlahData; i++) {
            if (dataItem[i].getKode() == kodeCari) {
                ditemukan = true;

                if (dataItem[i].getStok() >= jumlahBeli) {
                    double subtotal = dataItem[i].getHarga() * jumlahBeli;
                    double pajak = subtotal * TAX;
                    double total = subtotal + pajak;

                    dataItem[i].setStok(dataItem[i].getStok() - jumlahBeli);

                    System.out.println("\n=== STRUK TRANSAKSI ===");
                    System.out.println("Kasir : " + namaKasir + " (" + idKasir + ")");
                    System.out.println("Kode Barang : " + kodeCari);
                    System.out.println("Jumlah Beli : " + jumlahBeli);
                    System.out.println("Subtotal    : " + subtotal);
                    System.out.println("Pajak       : " + pajak);
                    System.out.println("Total Bayar : " + total);
                    System.out.println("Transaksi berhasil");

                } else {
                    System.out.println("Stok tidak cukup");
                }
                break;
            }
        }

        if (!ditemukan) {
            System.out.println("Kode barang tidak ditemukan");
        }
    }

    static void updateStok(Scanner input) {
        System.out.print("Kode Barang : ");
        int kodeCari = input.nextInt();
        System.out.print("Stok Baru   : ");
        int stokBaru = input.nextInt();

        for (int i = 0; i < jumlahData; i++) {
            if (dataItem[i].getKode() == kodeCari) {
                dataItem[i].setStok(stokBaru);
                System.out.println("Stok berhasil diperbarui");
                return;
            }
        }
        System.out.println("Kode barang tidak ditemukan");
    }
}
