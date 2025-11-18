
import java.util.Scanner;

public class main{
    public static void main(String[] args) {
        Scanner ns = new Scanner(System.in);
        int jumlahProyekygslelsa;
        int tarifperProyek;
        int bonusRevisi;
        int biayalanggananapkDesain;
        int biayaInteernet;
        double totalPendapatan, totalTanggungan, finalpendapatan;

        System.out.println("===PROGRAM MENGHITUNG PENDAPATAN BERSIH===");

        System.out.println("Masukkan hasil dari jumlah proyek yang di selesaikan: ");
        jumlahProyekygslelsa = ns.nextInt();

        System.out.println("Masukkan bonus revisi: ");
        bonusRevisi = ns.nextInt();

        System.out.println("Masukkan biaya langganan aplikasi desain: ");
        biayalanggananapkDesain = ns.nextInt();

        System.out.println("Masukkan tarif proyek yang harus di keluarkan: ");
        tarifperProyek = ns.nextInt();

        System.out.println("Masukkan biaya internet: ");
        biayaInteernet = ns.nextInt();


        totalPendapatan = jumlahProyekygslelsa + bonusRevisi + tarifperProyek;
        totalTanggungan = biayalanggananapkDesain + biayaInteernet;
        finalpendapatan = (totalPendapatan * 0.88) - totalTanggungan;

        System.out.println("total pendapatan perbulan kamu adalah "+totalPendapatan+" dengan pajak 12%, dan seluruh tanggungan yang kamu butuhkan sebanyak "+totalTanggungan+"\nMaka pendapatan bersih kamu sebanyak: "+finalpendapatan);


       



    }
}