import java.util.Scanner;

public class tugas2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        String[] cabor = {"Badminton", "Tenis Meja", "Basket", "Bola Voli"};

        System.out.print("Masukkan jumlah Politeknik yang mendaftar: ");
        int jumlahPoltek = sc.nextInt();
        sc.nextLine(); // membersihkan buffer

        for (int i = 1; i <= jumlahPoltek; i++) {
            System.out.println("\nPoliteknik ke-" + i);
            for (String cab : cabor) {
                System.out.println("Cabang olahraga: " + cab);
                for (int j = 1; j <= 5; j++) {
                    System.out.print("  Nama atlet ke-" + j + ": ");
                    String nama = sc.nextLine();
                }
            }
        }

        System.out.println("\nData atlet berhasil dimasukkan!");
        sc.close();
    }
}
    
