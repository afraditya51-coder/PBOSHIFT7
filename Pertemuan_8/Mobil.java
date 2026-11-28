package Pertemuan_8;

class MerkMobil{
    String nama;
    
    class Mesin{
        
        void suaraMesin(){
            System.out.println("mberrr!!!");
        }
    }
}

public class Mobil {
    public static void main(String[] args) {
        MerkMobil merk = new MerkMobil();
        MerkMobil.Mesin msn = merk.new Mesin();
        
        msn.suaraMesin();
    }
}
