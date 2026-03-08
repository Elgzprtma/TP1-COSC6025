import java.util.Scanner;


public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        Mahasiswa[] mahasiswa = new Mahasiswa[5];

        mahasiswa[0] = new Mahasiswa("Andi Pratama","2440001","Teknik Informatika",3.75);
        mahasiswa[1] = new Mahasiswa("Surya", "123456", "Kedokteran", 3.60);
        mahasiswa[2] = new Mahasiswa("Dika", "32145", "Hukum", 3.89);
        mahasiswa[3] = new Mahasiswa("Joni ","2440004","Teknik Industri",3.00);
        mahasiswa[4] = new Mahasiswa("Bulan ","2440005","Akuntansi",3.20);

        System.out.println("====Data Mahasiswa====");
        for (Mahasiswa m : mahasiswa){
            m.tampilkanInfo();
        }

        System.out.print("Masukkan NIM mahasiswa yang ingin diupdate: ");
        String nimCari = input.nextLine();

        for (Mahasiswa m : mahasiswa) {
            if (m.nim.equals(nimCari)) {

                System.out.print("Masukkan IPK baru: ");
                double ipkBaru = input.nextDouble();

                m.updateIpk(ipkBaru);

                System.out.println("Data berhasil diperbarui!\n");

                System.out.println("=== Data Mahasiswa ===");
                m.tampilkanInfo();
            }
        }
    }


}