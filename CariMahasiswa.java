import java.util.Scanner;

public class CariMahasiswa {
    public static void main(String[] args) {

        String[] nama = {"Andi", "Budi", "Citra", "Dewi", "Eka"};
        String[] nim  = {"23001", "23002", "23003", "23004", "23005"};

        Scanner input = new Scanner(System.in);
        System.out.print("Masukkan nama yang dicari: ");
        String cariNama = input.nextLine();

        int posisi = -1;
        int perbandingan = 0;

        for (int i = 0; i < nama.length; i++) {
            perbandingan++;
            if (nama[i].equalsIgnoreCase(cariNama)) {
                posisi = i;
                break;
            }
        }

        if (posisi != -1) {
            System.out.println("Status: Data ditemukan");
            System.out.println("NIM   : " + nim[posisi]);
            System.out.println("Nama  : " + nama[posisi]);
            System.out.println("Indeks: " + posisi);
        } else {
            System.out.println("Status: Data tidak ditemukan");
        }

        System.out.println("Jumlah perbandingan pencarian: " + perbandingan);
    }
}
