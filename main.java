//nama: gede lanang darma prabawa
//nim: 2515101058

import java.util.Scanner;

public class main {
    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        System.out.print("Masukkan nama pulpen: ");
        String namaPulpen = input.nextLine();

        System.out.print("Masukkan jenis pulpen: ");
        String jenisPulpen = input.nextLine();

        int ukuranPulpen;

        while (true) {
            System.out.print("Masukkan ukuran pulpen: ");

            if (input.hasNextInt()) {
                ukuranPulpen = input.nextInt();
                input.nextLine();
                break;
            } else {
                System.out.println("Input harus berupa angka bulat!");
                input.nextLine();
            }
        }

        pulpen pulpen1 = new pulpen(namaPulpen, jenisPulpen, ukuranPulpen);

        System.out.print("Masukkan nama pencil: ");
        String namaPencil = input.nextLine();

        System.out.print("Masukkan jenis pencil: ");
        String jenisPencil = input.nextLine();

        int ukuranPencil;

        while (true) {
            System.out.print("Masukkan ukuran pencil: ");

            if (input.hasNextInt()) {
                ukuranPencil = input.nextInt();
                break;
            } else {
                System.out.println("Input harus berupa angka bulat!");
                input.nextLine();
            }
        }

        pencil pencil1 = new pencil(namaPencil, jenisPencil, ukuranPencil);

        System.out.println("\nData Pulpen:");
        System.out.println("Nama: " + pulpen1.getNama());
        System.out.println("Jenis: " + pulpen1.getJenispulpen());
        System.out.println("Ukuran: " + pulpen1.getUkuran());

        System.out.println("\nData Pencil:");
        System.out.println("Nama: " + pencil1.getNama());
        System.out.println("Jenis: " + pencil1.getJenispencil());
        System.out.println("Ukuran: " + pencil1.getUkuran());

        input.close();
    }
}