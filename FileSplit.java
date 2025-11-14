import java.io.*;
import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class FileSplit {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan path lengkap file: ");
        String fileName = sc.nextLine();

        System.out.print("Potong menjadi berapa baris per bagian? : ");
        int jumlahBaris = sc.nextInt();
        sc.nextLine(); 

        Queue<String> queue = new LinkedList<>();

        try {
            BufferedReader br = new BufferedReader(new FileReader(fileName));
            String line;

            while ((line = br.readLine()) != null) {
                queue.add(line);
            }

            br.close();

            int fileKe = 1;
            int hitung = 0;
            BufferedWriter bw = null;

            while (!queue.isEmpty()) {
                if (hitung == 0) {
                    bw = new BufferedWriter(new FileWriter("output_" + fileKe + ".txt"));
                }

                bw.write(queue.poll());
                bw.newLine();
                hitung++;

                if (hitung == jumlahBaris) {
                    bw.close();
                    fileKe++;
                    hitung = 0;
                }
            }

            if (hitung != 0 && bw != null) {
                bw.close();
            }

            System.out.println("File berhasil dipotong menjadi " + (fileKe - 1) + " bagian.");

        } catch (Exception e) {
            System.out.println("Terjadi error: " + e.getMessage());
        }

        sc.close();
    }
}
