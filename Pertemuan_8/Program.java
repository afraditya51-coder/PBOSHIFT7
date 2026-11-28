package Pertemuan_8;

class Burung{
    String warnaBulu, nama, jenis;

    public Burung(String warnaBulu, String nama, String jenis) {
        this.warnaBulu = warnaBulu;
        this.nama = nama;
        this.jenis = jenis;
    }
    
}

class Kandang{
    String namaKandang;

    public Kandang(String namaKandang) {
        this.namaKandang = namaKandang;
    }
    
//    void masukan(Burung b){
//        System.out.println("Nama Burung     : " + b.nama);
//        System.out.println("Jenis Burung    : " + b.jenis);
//        System.out.println("Warna Burung    : " + b.warnaBulu);
//    }
    
    Burung tewakManuk(){
        Burung b0 = new Burung("Cyan", "Michael", "Murai");
        return b0;
    }
    
}

public class Program {
    public static void main(String[] args) {
//        Burung b1 = new Burung("Pink", "Wikwiw", "Japati");
        Kandang k1 = new Kandang("Jaring Tembaga");
        
        Burung b1 = k1.tewakManuk();
        System.out.println("Nama Burung  : " + b1.nama);
        System.out.println("Warna Burung : " + b1.warnaBulu);
        System.out.println("Jenis Burung : " + b1.jenis);
    }
}
