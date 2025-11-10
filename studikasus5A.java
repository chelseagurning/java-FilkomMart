import java.util.Scanner;

class Barang {
    private String nama;
    private double hargaSatuan;
    private int jumlah;
    
    public Barang(String nama, double hargaSatuan, int jumlah) {
        this.nama = nama;
        this.hargaSatuan = hargaSatuan;
        this.jumlah = jumlah;
    }
    
    public String getNama() {
        return nama;
    }
    
    public double getHargaSatuan() {
        return hargaSatuan;
    }
    
    public int getJumlah() {
        return jumlah;
    }
    
    public double getTotalHarga() {
        return hargaSatuan * jumlah;
    }
}

class FilkomMart {
    private Barang[] daftarBelanja;
    private int jumlahBarang;
    private Scanner scanner;
    

    public FilkomMart() {
        scanner = new Scanner(System.in);
    }
    

    public void inputBarang() {
        System.out.print("Masukkan jumlah jenis barang yang dibeli: ");
        jumlahBarang = scanner.nextInt();
        scanner.nextLine(); 
        
        daftarBelanja = new Barang[jumlahBarang];
        
        System.out.println("\n=== INPUT DATA BARANG ===");
        for (int i = 0; i < jumlahBarang; i++) {
            System.out.println("\nBarang ke-" + (i + 1));
            
            System.out.print("Nama barang: ");
            String nama = scanner.nextLine();
            
            System.out.print("Harga satuan: Rp ");
            double harga = scanner.nextDouble();
            
            System.out.print("Jumlah satuan: ");
            int jumlah = scanner.nextInt();
            scanner.nextLine(); 
            
            daftarBelanja[i] = new Barang(nama, harga, jumlah);
        }
    }
    
    public double hitungTotalBelanja() {
        double total = 0;
        for (int i = 0; i < jumlahBarang; i++) {
            total += daftarBelanja[i].getTotalHarga();
        }
        return total;
    }
    
    public void cetakStruk() {
        System.out.println("\n");
        System.out.println("========================================");
        System.out.println("           FILKOM MART                  ");
        System.out.println("========================================");
        System.out.println("No  Nama Barang       Harga    Qty  Total");
        System.out.println("========================================");
        
        for (int i = 0; i < jumlahBarang; i++) {
            Barang barang = daftarBelanja[i];
            System.out.printf("%-3d %-15s Rp%-7.0f  %-3d  Rp%-10.0f%n",
                (i + 1),
                barang.getNama(),
                barang.getHargaSatuan(),
                barang.getJumlah(),
                barang.getTotalHarga());
        }
        
        System.out.println("========================================");
        System.out.printf("TOTAL BELANJA:              Rp%-10.0f%n", hitungTotalBelanja());
        System.out.println("========================================");
        System.out.println("     Terima Kasih Atas Kunjungan Anda!");
        System.out.println("========================================");
    }
    

    public void jalankan() {
        System.out.println("========================================");
        System.out.println("   SELAMAT DATANG DI FILKOM MART!      ");
        System.out.println("========================================");
        
        inputBarang();
        cetakStruk();
        
        scanner.close();
    }
    

    public static void main(String[] args) {
        FilkomMart mart = new FilkomMart();
        mart.jalankan();
    }
}