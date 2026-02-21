public class Restaurant {
    private String[] nama_makanan;
    private double[] harga_makanan;
    private int[] stok;
    private static byte id = 0;

    public Restaurant() {
        nama_makanan = new String[10];
        harga_makanan = new double[10];
        stok = new int[10];
    }

    public void setNamaMakanan(int index, String nama) {
        this.nama_makanan[index] = nama;
    }

    public String getNamaMakanan(int index) {
        return this.nama_makanan[index];
    }

    public void setHargaMakanan(int index, double harga) {
        this.harga_makanan[index] = harga;
    }

    public double getHargaMakanan(int index) {
        return this.harga_makanan[index];
    }

    public void setStok(int index, int stok) {
        if (stok >= 0) {
            this.stok[index] = stok;
        } else {
            System.out.println("Error: Stok tidak boleh negatif!");
        }
    }

    public int getStok(int index) {
        return this.stok[index];
    }

    public void tambahMenuMakanan(String nama, double harga, int stok) {
        setNamaMakanan(id, nama);
        setHargaMakanan(id, harga);
        setStok(id, stok);
    }

    public void tampilMenuMakanan() {
        for (int i = 0; i <= id; i++) {
            if (!isOutOfStock(i)) {
                System.out.println(getNamaMakanan(i) + "[" + getStok(i) + "]" + "\tRp. " + getHargaMakanan(i));
            }
        }
    }

    public boolean isOutOfStock(int id) {
        if (getStok(id) == 0) {
            return true;
        } else {
            return false;
        }
    }

    public static void nextId() {
        id++;
    }

    public void pesanMenu(String namaMenu, int jumlahPesanan) {
        for (int i = 0; i <= id; i++) {
            if (getNamaMakanan(i) != null && getNamaMakanan(i).equalsIgnoreCase(namaMenu)) {
                if (getStok(i) >= jumlahPesanan) { 
                    setStok(i, getStok(i) - jumlahPesanan); 
                    System.out.println("Pesanan berhasil: " + jumlahPesanan + " " + namaMenu);
                } else {
                    System.out.println("Pesanan ditolak: Stok " + namaMenu + " tidak cukup");
                }
                return;
            }
        }
        System.out.println(namaMenu + "tidak ada dalam menu");
    }
}