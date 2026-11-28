package Pertemuan_8;

public class Orang {
    String jenisMata, otot, nama;
    int umur;
    
    // overload = Nama method sama, dibedakan parameternya(Jenis, Jumlah, urutan)
    
    Orang (){
        System.out.println("Objek Orang dibuat");
    }
    
    Orang (String jenisMata){
        this.jenisMata = jenisMata;
        System.out.println("Jenis Mata  : " + this.jenisMata);
    }
    
    Orang(String nama, int umur){
        this.nama = nama;
        this.umur = umur;
        System.out.println("Nama        : " + this.nama);
        System.out.println("Umur        : " + this.umur);
    }
    
    Orang(String nama, String otot){
        this.nama = nama;
        this.otot = otot;
        System.out.println("Nama        : " + this.nama);
        System.out.println("Otot        : " + this.otot);
    }
    
    public Orang(String jenisMata, String otot, String nama, int umur){
        this.jenisMata = jenisMata;
        this.otot = otot;
        this.nama = nama;
        this.umur = umur;
    }
    
    void makan() {
        System.out.println("Objek Makan");
    }
    
    void makan (String nama){
        this.nama = nama;
        System.out.println(this.nama + " Sedang Makan!");
    }
}
