import java.util.Scanner;

public class RestaurantMain {
    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Restaurant menu = new Restaurant();
        String lagi;

        menu.tambahMenuMakanan("Pizza", 250000, 20);
        Restaurant.nextId();
        menu.tambahMenuMakanan("Spaghetti", 80000, 20);
        Restaurant.nextId();
        menu.tambahMenuMakanan("Tenderloin Steak", 60000, 30);
        Restaurant.nextId();
        menu.tambahMenuMakanan("Chicken Steak", 45000, 30);

        System.out.println("=== DAFTAR MENU ===");
        menu.tampilMenuMakanan();

        do {
            System.out.println("\n=== PEMESANAN ===");
    
            System.out.print("Nama makanan: ");
            String nama = scan.nextLine();

            System.out.print("Jumlah makanan: ");
            int jumlah = scan.nextInt();
            scan.nextLine();

            menu.pesanMenu(nama, jumlah);

            System.out.print("Pesan lagi? (y/n): ");
            lagi = scan.nextLine();

            System.out.println("\n=== DAFTAR MENU ===");
            menu.tampilMenuMakanan();


        } while (lagi.equalsIgnoreCase("y"));
        scan.close();
    }
}