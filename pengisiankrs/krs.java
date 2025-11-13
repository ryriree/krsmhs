package pengisiankrs;

class Krs{
    String kode;
    String matkul;
    int sks;

    Krs(String kode, String matkul, int sks){
        this.kode = kode;
        this.matkul = matkul;
        this.sks = sks;
    }

    void tampilkanKrs(){
        System.out.printf("%-10s %-25s %-30d %n", kode, matkul, sks);
    }
        
}

public class krs{
}