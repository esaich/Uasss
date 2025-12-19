public class Item {
    private int kode;
    private double harga;
    private int stok;

    // Constructor
    public Item(int kode, double harga, int stok) {
        this.kode = kode;
        this.harga = harga;
        setStok(stok);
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
    public void setStok(int stok) {
        if (stok >= 0) {
            this.stok = stok;
        }
    }
}
