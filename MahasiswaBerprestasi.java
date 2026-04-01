public class MahasiswaBerprestasi {
    Mahasiswa22[] listMhs;
    int idx;

    MahasiswaBerprestasi(int jumlah) {
        listMhs = new Mahasiswa22[jumlah];
    }

    void tambah(Mahasiswa22 m) {
        if (idx < listMhs.length) {
            listMhs[idx] = m;
            idx++;
        } else {
            System.out.println("Data sudah penuh!");
        }
    }

    void tampil() {
        for (Mahasiswa22 m : listMhs) {
            m.tampilInformasi();
        }
        System.out.println("----------------------");
    }


    void insertionSort() {
        for (int i = 1; i < listMhs.length; i++) {
            Mahasiswa22 temp = listMhs[i];
            int j = i;

            while (j > 0 && listMhs[j - 1].ipk < temp.ipk) {
                listMhs[j] = listMhs[j - 1];
                j--;
            }

            listMhs[j] = temp;
        }
    }
}