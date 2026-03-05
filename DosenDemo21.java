import java.util.Scanner;

public class DosenDemo21 {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan jumlah dosen: ");
        int jumlah = sc.nextInt();
        sc.nextLine();

        Dosen21[] arrayOfDosen = new Dosen21[jumlah];

        for (int i = 0; i < jumlah; i++) {

            System.out.println("Masukkan data dosen ke-" + (i+1));

            System.out.print("Kode : ");
            String kode = sc.nextLine();

            System.out.print("Nama : ");
            String nama = sc.nextLine();

            System.out.print("Jenis Kelamin (true=Pria / false=Wanita) : ");
            boolean jk = sc.nextBoolean();

            System.out.print("Usia : ");
            int usia = sc.nextInt();
            sc.nextLine();
            arrayOfDosen[i] = new Dosen21(kode, nama, jk, usia);
            System.out.println("-----------------------------------");
        }

        DataDosen21 data = new DataDosen21();

        System.out.println("\nDATA SEMUA DOSEN");
        data.dataSemuaDosen(arrayOfDosen);
        data.jumlahDosenPerJenisKelamin(arrayOfDosen);
        data.rerataUsiaDosenPerJenisKelamin(arrayOfDosen);
        data.infoDosenPalingTua(arrayOfDosen);
        data.infoDosenPalingMuda(arrayOfDosen);
        sc.close();
    }
}
