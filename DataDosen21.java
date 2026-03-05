public class DataDosen21 {

    void dataSemuaDosen(Dosen21[] arrayOfDosen) {
        for (Dosen21 d : arrayOfDosen) {
            d.cetakInfo();
        }
    }
    void jumlahDosenPerJenisKelamin(Dosen21[] arrayOfDosen) {
        int pria = 0;
        int wanita = 0;

        for (Dosen21 d : arrayOfDosen) {
            if (d.jenisKelamin) {
                pria++;
            } else {
                wanita++;
            }
        }

        System.out.println("Jumlah Dosen Pria : " + pria);
        System.out.println("Jumlah Dosen Wanita : " + wanita);
    }

    void rerataUsiaDosenPerJenisKelamin(Dosen21[] arrayOfDosen) {
        int totalPria = 0, totalWanita = 0;
        int pria = 0, wanita = 0;

        for (Dosen21 d : arrayOfDosen) {
            if (d.jenisKelamin) {
                totalPria += d.usia;
                pria++;
            } else {
                totalWanita += d.usia;
                wanita++;
            }
        }

        System.out.println("Rata-rata usia dosen pria : " + (totalPria / pria));
        System.out.println("Rata-rata usia dosen wanita : " + (totalWanita / wanita));
    }

    void infoDosenPalingTua(Dosen21[] arrayOfDosen) {
        Dosen21 tertua = arrayOfDosen[0];

        for (Dosen21 d : arrayOfDosen) {
            if (d.usia > tertua.usia) {
                tertua = d;
            }
        }

        System.out.println("Dosen Paling Tua:");
        tertua.cetakInfo();
    }

    void infoDosenPalingMuda(Dosen21[] arrayOfDosen) {
        Dosen21 termuda = arrayOfDosen[0];

        for (Dosen21 d : arrayOfDosen) {
            if (d.usia < termuda.usia) {
                termuda = d;
            }
        }

        System.out.println("Dosen Paling Muda:");
        termuda.cetakInfo();
    }
}