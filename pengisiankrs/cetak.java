package pengisiankrs;

import java.util.Scanner;

public class cetak {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        String [] kmk = new String [50];
        String [] nmk = new String [50];
        int [] skss = new int [50];
        int jml = 0;
        int i = 0;
        System.out.print("Masukkan Nama: ");
        String nama = in.nextLine();
        System.out.print("Masukkan NIM: ");
        String nim = in.next();

            while(true){
                System.out.print("Masukkan Kode MK: ");
                String kode = in.next(); 
                kmk [i] = kode;
                in.nextLine();
                System.out.print("Masukkan nama MK: ");
                String namamk = in.nextLine();
                nmk [i] = namamk;
                System.out.print("Masukkan jumlah SKS: ");
                int sks = in.nextInt();
                if(jml+sks>24){
                    System.out.println("SKS Melebihi jumlah maksimum.");
                    break;
                }
                skss [i] = sks;
                jml += skss[i];
                i++;

                

                System.out.print("Tambah MK? Y/N ");
                String tmk = in.next();
                if(tmk.equalsIgnoreCase("N")) break;
            }
    

        System.out.println();
        System.out.println("==============KRS MAHASISWA============");

        Data data = new Data(nama,nim);
        data.tampilkanData();

        System.out.println("-----------------------------------------");
        System.out.printf("%-10s %-25s %-30s %n", "Kode", "Nama MK", "SKS");
        System.out.println("-----------------------------------------");

        for (int j = 0; j < i; j++) {
            Krs krs = new Krs(kmk[j], nmk[j], skss[j]);
            krs.tampilkanKrs();
        }


        System.out.println("-----------------------------------------");
        System.out.println("Jumlah KRS: " + jml);
        System.out.println();
        System.out.println("TTD KPS");
        System.out.println();
        System.out.println("---------");
        System.out.println();
  
    }    
}
