// Nama : Muhammad Maulana Rosyid
// Nim : 051399018

import java.util.Scanner;
import java.util.ArrayList;
import java.util.List;

class Menu {
    String nama;
    double harga;
    String kategori; // "Makanan" atau "Minuman"

    public Menu(String nama, double harga, String kategori) {
        this.nama = nama;
        this.harga = harga;
        this.kategori = kategori;
    }
}

public class AplikasiRestoranMain {

    // Konstanta Biaya Tambahan
    private static final double PAJAK_PERSEN = 0.10; // 10%
    private static final double BIAYA_PELAYANAN = 20000.00;
    
    // Variabel global untuk menyimpan menu
    private static Menu[] menuRestoran = {
        // List Makanan
        new Menu("Nasi Goreng", 35000.00, "Makanan"),
        new Menu("Ayam Geprek", 32000.00, "Makanan"),
        new Menu("Sate Ayam", 45000.00, "Makanan"),
        new Menu("Sop Buntut", 50000.00, "Makanan"),
        
        // List Minuman
        new Menu("Es Teh", 10000.00, "Minuman"),
        new Menu("Jus Alpukat", 18000.00, "Minuman"),
        new Menu("Kopi Susu Dingin", 15000.00, "Minuman"),
        new Menu("Lemon Tea", 12000.00, "Minuman")
    };

    // class  untuk menyimpan detail pesanan
    static class DetailPesanan {
        Menu item;
        int jumlah;
        double subTotal;

        public DetailPesanan(Menu item, int jumlah) {
            this.item = item;
            this.jumlah = jumlah;
            this.subTotal = item.harga * jumlah;
        }
    }

    // Metode untuk mencari item menu (disini saya perlu menggunakan loop sederhana, karena array harus diiterasi)
    private static Menu cariMenu(String nama) {
        for (Menu item : menuRestoran) {
            if (item.nama.equalsIgnoreCase(nama)) {
                return item;
            }
        }
        return null;
    }

    /**
     * 1. Menampilkan Daftar Menu (Dikategorikan)
     */
    public static void tampilkanMenu() {
        System.out.println("==================================================");
        System.out.println("        Daftar Menu Restoran Rosyid        ");
        System.out.println("==================================================");
        
        System.out.println("\n--- Makanan ---");
        System.out.println("| Nama Menu                  | Harga          |");
        System.out.println("----------------------------------------------");
        // Karena tidak menggunakan loop, maka saya akan mencetak manual pada setiap item di array.
        cetakItemManual("Makanan");
        
        System.out.println("\n--- Minuman ---");
        System.out.println("| Nama Menu                  | Harga          |");
        System.out.println("----------------------------------------------");
        cetakItemManual("Minuman");
        
        System.out.println("==================================================");
    }
    
    // disini saya akan membuat metode pendukung untuk mencetak item menu berdasarkan kategori
    private static void cetakItemManual(String kategori) {
        if (menuRestoran[0].kategori.equals(kategori)) {
            System.out.printf("| %-26s | Rp %,.2f |\n", menuRestoran[0].nama, menuRestoran[0].harga);
        }
        if (menuRestoran[1].kategori.equals(kategori)) {
            System.out.printf("| %-26s | Rp %,.2f |\n", menuRestoran[1].nama, menuRestoran[1].harga);
        }
        if (menuRestoran[2].kategori.equals(kategori)) {
            System.out.printf("| %-26s | Rp %,.2f |\n", menuRestoran[2].nama, menuRestoran[2].harga);
        }
        if (menuRestoran[3].kategori.equals(kategori)) {
            System.out.printf("| %-26s | Rp %,.2f |\n", menuRestoran[3].nama, menuRestoran[3].harga);
        }
        if (menuRestoran[4].kategori.equals(kategori)) {
            System.out.printf("| %-26s | Rp %,.2f |\n", menuRestoran[4].nama, menuRestoran[4].harga);
        }
        if (menuRestoran[5].kategori.equals(kategori)) {
            System.out.printf("| %-26s | Rp %,.2f |\n", menuRestoran[5].nama, menuRestoran[5].harga);
        }
        if (menuRestoran[6].kategori.equals(kategori)) {
            System.out.printf("| %-26s | Rp %,.2f |\n", menuRestoran[6].nama, menuRestoran[6].harga);
        }
        if (menuRestoran[7].kategori.equals(kategori)) {
            System.out.printf("| %-26s | Rp %,.2f |\n", menuRestoran[7].nama, menuRestoran[7].harga);
        }
    }


    /**
     * 2. Menerima dan Mengola Pesanan
     */
    public static void prosesPesanan() {
        Scanner scanner = new Scanner(System.in);
        List<DetailPesanan> daftarPesanan = new ArrayList<>(); 
        double totalBiayaAwal = 0.0;
        
        System.out.println("\n==================================================");
        System.out.println("          Input Pemesanan (max 4 item)          ");
        System.out.println("==================================================");

        // untuk menghindari loop, disini saya akan mengulangnya 4x.
        totalBiayaAwal = totalBiayaAwal + prosesItem(scanner, daftarPesanan, 1);
        totalBiayaAwal = totalBiayaAwal + prosesItem(scanner, daftarPesanan, 2);
        totalBiayaAwal = totalBiayaAwal + prosesItem(scanner, daftarPesanan, 3);
        totalBiayaAwal = totalBiayaAwal + prosesItem(scanner, daftarPesanan, 4);
        
        scanner.close(); 

        if (!daftarPesanan.isEmpty()) {
             hitungDanCetakStruk(totalBiayaAwal, daftarPesanan);
        } else {
             System.out.println("\nTidak ada pesanan yang valid. Program dihentikan.");
        }
    }
    
    // untuk mengurangi duplikasi pada kode di main, disini saya akan membuat metode pembantu untuk memproses satu item pesanan.
    private static double prosesItem(Scanner scanner, List<DetailPesanan> daftarPesanan, int index) {
        System.out.println("\nPesanan ke-" + index + ":");
        System.out.print("Nama Menu: ");
        String nama = scanner.nextLine().trim();

        Menu item = cariMenu(nama);

        // struktur keputusan untuk mengecek apakah menu ditemukan
        if (item != null) {
            System.out.print("Jumlah: ");
            try {
                int jumlah = Integer.parseInt(scanner.nextLine().trim());
                
                // Struktur Keputusan untuk Mengecek validitas jumlah
                if (jumlah > 0) {
                    DetailPesanan detail = new DetailPesanan(item, jumlah);
                    daftarPesanan.add(detail);
                    System.out.printf("-> Berhasil: %s (%d) | Subtotal: Rp %,.2f\n", detail.item.nama, detail.jumlah, detail.subTotal);
                    return detail.subTotal;
                } else {
                    System.out.println("Jumlah harus lebih dari nol. Pesanan diabaikan.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Jumlah tidak valid (harus angka). Pesanan diabaikan.");
            }
        } else if (!nama.isEmpty()){
            System.out.println("Menu '" + nama + "' tidak ditemukan.");
        }
        return 0.0;
    }


    /**
     * 3 & 4. Menghitung Total Biaya Pesanan dan Mencetak Struk
     */
    public static void hitungDanCetakStruk(double totalAwal, List<DetailPesanan> daftarPesanan) {
        
        double diskonTotal = 0.0;
        double biayaSetelahDiskon = totalAwal;
        String catatanDiskon = "";
        
        // Struktur keputusan skenario untuk diskon/penawaran
        
        // Cek Penawaran Buy One Get One untuk Minuman (> Rp 50.000)
        boolean isBOGOApplied = false;
        
        // untuk menghindari loop, disini saya akan memasukan kode secara manual pada 4 item.
        if (totalAwal > 50000) {
            // disini saya akan membuat 4 skenario.

             // Skenario Keputusan 1: Total > Rp 50.000 (Potensi BOGO)
             System.out.println("\n[Skenario 1] Keputusan: Total > Rp 50.000. Memeriksa B1G1 Minuman.");
            
            // Item 1
            if (daftarPesanan.size() >= 1 && daftarPesanan.get(0).item.kategori.equalsIgnoreCase("minuman") && daftarPesanan.get(0).jumlah >= 2 && !isBOGOApplied) {
                double diskonBOGO = daftarPesanan.get(0).item.harga; 
                diskonTotal += diskonBOGO;
                biayaSetelahDiskon -= diskonBOGO;
                catatanDiskon += "B1G1 Minuman (" + daftarPesanan.get(0).item.nama + "): - " + String.format("%,.2f", diskonBOGO) + "\n";
                isBOGOApplied = true;
            }
            // Item 2
            else if (daftarPesanan.size() >= 2 && daftarPesanan.get(1).item.kategori.equalsIgnoreCase("minuman") && daftarPesanan.get(1).jumlah >= 2 && !isBOGOApplied) {
                double diskonBOGO = daftarPesanan.get(1).item.harga; 
                diskonTotal += diskonBOGO;
                biayaSetelahDiskon -= diskonBOGO;
                catatanDiskon += "B1G1 Minuman (" + daftarPesanan.get(1).item.nama + "): - " + String.format("%,.2f", diskonBOGO) + "\n";
                isBOGOApplied = true;
            }
            // Item 3
            else if (daftarPesanan.size() >= 3 && daftarPesanan.get(2).item.kategori.equalsIgnoreCase("minuman") && daftarPesanan.get(2).jumlah >= 2 && !isBOGOApplied) {
                double diskonBOGO = daftarPesanan.get(2).item.harga; 
                diskonTotal += diskonBOGO;
                biayaSetelahDiskon -= diskonBOGO;
                catatanDiskon += "B1G1 Minuman (" + daftarPesanan.get(2).item.nama + "): - " + String.format("%,.2f", diskonBOGO) + "\n";
                isBOGOApplied = true;
            }
            // Item 4
            else if (daftarPesanan.size() >= 4 && daftarPesanan.get(3).item.kategori.equalsIgnoreCase("minuman") && daftarPesanan.get(3).jumlah >= 2 && !isBOGOApplied) {
                double diskonBOGO = daftarPesanan.get(3).item.harga; 
                diskonTotal += diskonBOGO;
                biayaSetelahDiskon -= diskonBOGO;
                catatanDiskon += "B1G1 Minuman (" + daftarPesanan.get(3).item.nama + "): - " + String.format("%,.2f", diskonBOGO) + "\n";
                isBOGOApplied = true;
            } else {
                 System.out.println("[Skenario 1] Keputusan: Tidak ada minuman yang memenuhi syarat B1G1.");
            }
        } else {
            // Skenario Keputusan 2: Total <= Rp 50.000
            System.out.println("\n[Skenario 2] Keputusan: Total <= Rp 50.000. B1G1 Minuman tidak berlaku.");
        }
        
        // Cek Diskon 10% (> Rp 100.000)
        if (totalAwal > 100000) {
            // Skenario Keputusan 3: Total > Rp 100.000
            System.out.println("\n[Skenario 3] Keputusan: Total > Rp 100.000. Diskon 10% berlaku.");
            double diskon10Persen = totalAwal * 0.10;
            diskonTotal += diskon10Persen;
            biayaSetelahDiskon -= diskon10Persen;
            catatanDiskon += "Diskon 10%% (> Rp 100rb)     : - " + String.format("%,.2f", diskon10Persen) + "\n";
        } else {
            // Skenario Keputusan 4: Total <= Rp 100.000
             System.out.println("\n[Skenario 4] Keputusan: Total <= Rp 100.000. Diskon 10% tidak berlaku.");
        }
        
        // Perhitungan Biaya Akhir
        double pajak = biayaSetelahDiskon * PAJAK_PERSEN;
        double totalAkhir = biayaSetelahDiskon + pajak + BIAYA_PELAYANAN;

        // Mulai Mencetak Struk Pesanan 
        System.out.println("\n\n==================================================");
        System.out.println("          Struk Pembayaran            ");
        System.out.println("==================================================");
        System.out.printf("%-20s %-5s %10s %10s\n", "Nama Menu", "Jml", "Harga", "Subtotal");
        System.out.println("--------------------------------------------------");

        // pada pencetakan ini saya perlu menggunakan loop
        for (DetailPesanan d : daftarPesanan) {
            System.out.printf("%-20s %-5d %10s %10s\n", 
                              d.item.nama, d.jumlah, 
                              String.format("%,.2f", d.item.harga), 
                              String.format("%,.2f", d.subTotal));
        }

        System.out.println("--------------------------------------------------");
        System.out.printf("Total biaya pesanan (Pre-Tax)  : Rp %20s\n", String.format("%,.2f", totalAwal));
        
        if (diskonTotal > 0) {
            System.out.println("--- Diskon / Penawaran ---");
            System.out.print(catatanDiskon); 
            System.out.printf("Total Diskon                  : - Rp %20s\n", String.format("%,.2f", diskonTotal));
            System.out.printf("Biaya setelah diskon           :   Rp %20s\n", String.format("%,.2f", biayaSetelahDiskon));
        }

        System.out.println("--------------------------------------------------");
        System.out.printf("Biaya Pelayanan               : + Rp %20s\n", String.format("%,.2f", BIAYA_PELAYANAN));
        System.out.printf("Pajak (%d%%)                    : + Rp %20s\n", (int)(PAJAK_PERSEN * 100), String.format("%,.2f", pajak));
        
        System.out.println("==================================================");
        System.out.printf("Total akhir yang harus dibayar : Rp %20s\n", String.format("%,.2f", totalAkhir));
        System.out.println("==================================================");
    }

    public static void main(String[] args) {
        tampilkanMenu();
        prosesPesanan();
    }
}
