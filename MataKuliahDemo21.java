public class MataKuliahDemo21 {

    public static void main(String[] args) {

        MataKuliah21[] arrayOfMatakuliah = new MataKuliah21[3];

        arrayOfMatakuliah[0] = new MataKuliah21("MK001", "Algoritma", 3, 3);
        arrayOfMatakuliah[1] = new MataKuliah21("MK002", "Struktur Data", 3, 3);
        arrayOfMatakuliah[2] = new MataKuliah21("MK003", "Basis Data", 3, 3);

        for (int i = 0; i < arrayOfMatakuliah.length; i++) {

            System.out.println("Kode MK   : " + arrayOfMatakuliah[i].kodeMK);
            System.out.println("Nama MK   : " + arrayOfMatakuliah[i].namaMK);
            System.out.println("SKS       : " + arrayOfMatakuliah[i].sks);
            System.out.println("Jumlah Jam: " + arrayOfMatakuliah[i].jumlahJam);
            System.out.println("------------------------------------");

        }
    }
}