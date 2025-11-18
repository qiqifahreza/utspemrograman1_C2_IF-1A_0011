
import java.util.Scanner;

public class updatemain{
    public static void main(String[] args) {
        Scanner ns = new Scanner(System.in);
        int jumlahProyekygslelsa;
        int tarifperProyek;
        int bonusRevisi;
        int biayalanggananapkDesain;
        int biayaInteernet;
        double totalPendapatan, totalTanggungan, finalpendapatan, hTahunan, tTahunan, tbbrapaTahunan;
while (true) { 
    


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

        hTahunan = finalpendapatan * 12;
        tbbrapaTahunan = (biayalanggananapkDesain + biayaInteernet) * 12;

        tTahunan = (biayaInteernet + biayalanggananapkDesain + tarifperProyek) * 12;




       System.out.println("Apakah anda ingin: \n 1. Hitung pendapatan bersih perbulann\n 2. Hitung pendapatan bersih pertahun\n 3. Tampilkan total potongan platform\n 4. keluar program");
       int pilihan = ns.nextInt();
       switch (pilihan) {
           case 1:
                if (finalpendapatan > biayalanggananapkDesain){
                    System.out.println("Total pendapatan perbulanmu adalah "+ finalpendapatan+"dan lebih besar dari biaya langganan aplikasi desain");
                    break;
                }
                else {
                    System.out.println("PERINGATAN!!!. Total pendapatan perbulanmu adalah "+ finalpendapatan+"dan lebih kecil dari biaya langganan aplikasi desain");
                    break;
                }
                
           case 2:  
           ns.nextLine();
                System.out.println("apakah kamu telah mengisi data bulanan kamu?(ya/tidak)");
                String pilihanC2 = ns.nextLine();
                if ("ya".equalsIgnoreCase(pilihanC2)){
                   
                    if (hTahunan > tbbrapaTahunan){
                        System.out.println("hasil pendapatan tahunanmu sebanyak "+hTahunan+", lebih besar dari biaya langganan aplikai desain dan biaya internet.");
                        break;
                    }
                    else{
                        System.out.println("PERINGATAN!!!. hasil pendapatan tahunanmu sebanyak "+hTahunan+", lebih kecil dari biaya langganan aplikai desain dan biaya internet.");
                        break;
                    }
                }
                else{
                    System.out.println("Data belum tersedia.");
                    break;
                }
                
           case 3:
           ns.nextLine();
                    System.out.println("apakah kamu telah mengisi data bulanan kamu?(ya/tidak)");
                    String pilihanC3 = ns.nextLine();

                    if ("ya".equalsIgnoreCase(pilihanC3)){
                         System.out.println("total potongan platform selama setahun sebanyak "+ tTahunan);
                         break;
                    }
                    else {
                         System.out.println("Data belum tersedia.");
                         break;
                    }
                
           case 4:
                    
                    ns.nextLine();
                    System.out.println("apakah kamu ingin mengulangi program tersebut?(ya/tidak)");
                    String pilihanC4 = ns.nextLine();
                    if ("ya".equalsIgnoreCase(pilihanC4)){
                        continue;
                    }
                    else {
                        break;
                    }
           default:
               System.out.println("pilihan tidak valid.");
               break;
       }
       
}


    }
}