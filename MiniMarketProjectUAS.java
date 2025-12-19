import java.util.Scanner;




// Tugas 3: Class Item
class Item {
    private int kode;
    private double harga;
    private int stok;
    
    // Constructor
    public Item(int kode, double harga, int stok) {
        this.kode = kode;
        this.harga = harga;
        this.stok = stok;
    }

    // Getter
    public int getKode() {
        return kode;
    }
    
    public double getHarga() {
        return harga;
    }
    
    public int getStok() {
        return stok;
    }
    
    // Setter stok (tidak boleh negatif)
    public boolean setStok(int stok) {
        if (stok < 0) {
            return false;
        }
        this.stok = stok;
        return true;
    }
    
    // Tugas 8: Method Overloading untuk update stok
    // Method 1: Set stok baru
    public boolean updateStok(int stokBaru) {
        if (stokBaru < 0) {
            return false;
        }
        this.stok = stokBaru;
        return true;
    }
    
    // Method 2: Tambah stok
    public boolean updateStok(int jumlah, boolean tambah) {
        if (tambah) {
            this.stok += jumlah;
            return true;
        } else {
            if (this.stok - jumlah < 0) {
                return false;
            }
            this.stok -= jumlah;
            return true;
        }
    }
}


public class MiniMarketProjectUAS {
    // Tugas 1: Variabel Identitas Kasir
    static String namaKasir = "Jipaaa "; 
    static String idKasir = "213131231";      
    // pass

    // Tugas 2: Konstanta
    static final int MAX = 10;
    static final double TAX = 0.11;
    
    // Tugas 5: Array untuk menyimpan data item
    static Item[] items = new Item[MAX];
    static int jumlahData = 0;
    
    static Scanner scanner = new Scanner(System.in);
    
    public static void main(String[] args) {
        // Menampilkan identitas kasir di awal program
        tampilkanIdentitasKasir();
        
        // Tugas 4: Menu Utama dengan Switch Case & Loop
        int pilihan;
        do {
            tampilkanMenu();
            System.out.print("Pilih menu: ");
            pilihan = scanner.nextInt();
            
            switch (pilihan) {
                case 1:
                    tambahItem();
                    break;
                case 2:
                    tampilkanItem();
                    break;
                case 3:
                    transaksiJual();
                    break;
                case 4:
                    updateStok();
                    break;
                case 0:
                    System.out.println("Terima kasih telah menggunakan program ini!");
                    break;
                default:
                    System.out.println("Menu tidak valid!");
            }
            System.out.println();
        } while (pilihan != 0);
    }

    

    static void tampilkanIdentitasKasir() {
        System.out.println("====================================");
        System.out.println("Nama Kasir : " + namaKasir);
        System.out.println("ID Kasir   : " + idKasir);
        System.out.println("====================================\n");
    }
    
    static void tampilkanMenu() {
        System.out.println("=== MENU ===");
        System.out.println("1. Tambah Item");
        System.out.println("2. Tampilkan Item");
        System.out.println("3. Transaksi Jual");
        System.out.println("4. Update Stok");
        System.out.println("0. Keluar");
    }

    // Tugas 5: Tambah Item dengan validasi array penuh
    static void tambahItem() {
        if (jumlahData == MAX) {
            System.out.println("Data sudah penuh!");
            return;
        }
        
        System.out.println("\n=== TAMBAH ITEM ===");
        System.out.print("Kode Barang: ");
        int kode = scanner.nextInt();
        System.out.print("Harga: ");
        double harga = scanner.nextDouble();
        System.out.print("Stok: ");
        int stok = scanner.nextInt();
        
        items[jumlahData] = new Item(kode, harga, stok);
        jumlahData++;
        
        
        System.out.println("Item berhasil ditambahkan!");
    }
    
    // Tugas 6: Tampilkan Item dengan for dan continue jika stok = 0
    static void tampilkanItem() {
        System.out.println("\n=== DAFTAR ITEM ===");
        System.out.printf("%-5s %-10s %-15s %-10s\n", "NO", "KODE", "HARGA", "STOK");
        System.out.println("----------------------------------------------");
        
        int no = 1;

        for (int i = 0; i < jumlahData; i++) {
            if (items[i].getStok() == 0) {
                continue; // Skip item dengan stok 0
            }
            System.out.printf("%-5d %-10d %-15.1f %-10d\n", 
                no++, 
                items[i].getKode(), 
                items[i].getHarga(), 
                items[i].getStok());
        }
        
        if (no == 1) {
            System.out.println("Tidak ada item dengan stok tersedia.");
        }
    }
    
    

    // Tugas 7: Transaksi Jual dengan nested if, break, dan update stok
    static void transaksiJual() {
        System.out.println("\n=== TRANSAKSI JUAL ===");
        System.out.print("Kode Barang: ");
        int kode = scanner.nextInt();
        System.out.print("Jumlah Beli: ");
        int jumlahBeli = scanner.nextInt();
        
        boolean found = false;
        
        for (int i = 0; i < jumlahData; i++) {
            if (items[i].getKode() == kode) {
                found = true;
                
                // Nested if untuk validasi
                if (items[i].getStok() >= jumlahBeli) {
                    // Hitung subtotal, pajak, total
                    double subtotal = items[i].getHarga() * jumlahBeli;
                    double pajak = subtotal * TAX;
                    double total = subtotal + pajak;
                    
                    // Update stok
                    items[i].setStok(items[i].getStok() - jumlahBeli);
                    
                    // Tampilkan struk
                    System.out.println("\n========== STRUK TRANSAKSI ==========");
                    System.out.println("Kasir        : " + namaKasir + " (" + idKasir + ")");
                    System.out.println("Kode Barang  : " + kode);
                    System.out.println("Jumlah Beli  : " + jumlahBeli);
                    System.out.println("-------------------------------------");
                    System.out.printf("Subtotal     : Rp %.2f\n", subtotal);
                    System.out.printf("Pajak (11%%)  : Rp %.2f\n", pajak);
                    System.out.printf("Total        : Rp %.2f\n", total);
                    System.out.println("=====================================");
                    System.out.println("Transaksi berhasil!");
                } else {
                    System.out.println("Stok tidak cukup!");
                }
                
                break; // Keluar dari loop setelah menemukan item
            }
        }
        
        if (!found) {
            System.out.println("Kode barang tidak ditemukan!");
        }
    }
    
    // Tugas 8: Update Stok dengan Method Overloading
    static void updateStok() {
        System.out.println("\n=== UPDATE STOK ===");
        System.out.print("Kode Barang: ");
        int kode = scanner.nextInt();
        
        boolean found = false;
        
        for (int i = 0; i < jumlahData; i++) {
            if (items[i].getKode() == kode) {
                found = true;
                
                System.out.println("\nSub Menu:");
                System.out.println("1. Set stok baru");
                System.out.println("2. Tambah stok");
                System.out.println("3. Kurangi stok");
                System.out.print("Pilih: ");
                int pilihan = scanner.nextInt();
                
                boolean berhasil = false;
                
                switch (pilihan) {
                    case 1:
                        System.out.print("Stok baru: ");
                        int stokBaru = scanner.nextInt();
                        berhasil = items[i].updateStok(stokBaru);
                        break;
                    case 2:
                        System.out.print("Jumlah yang ditambah: ");
                        int tambah = scanner.nextInt();
                        berhasil = items[i].updateStok(tambah, true);
                        break;
                    case 3:
                        System.out.print("Jumlah yang dikurangi: ");
                        int kurang = scanner.nextInt();
                        berhasil = items[i].updateStok(kurang, false);
                        break;
                    default:
                        System.out.println("Pilihan tidak valid!");
                        return;
                }
                
                if (berhasil) {
                    System.out.println("Update stok berhasil!");
                } else {
                    System.out.println("Gagal! Stok tidak boleh negatif!");
                }
                
                break;
            }
        }
        
        if (!found) {
            System.out.println("Kode barang tidak ditemukan!");
        }
    }
}