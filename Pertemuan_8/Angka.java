package Pertemuan_8;

class Contoh{
    int val;
    
    public Contoh(int val){
        this.val = val;
    }
    
    void change(Contoh c1){
        c1.val += 19;
    }
}

public class Angka {
//    static void change(int x){
//        x += 1;
//    }
    
    public static void main(String[] args) {
        Contoh obj = new Contoh(5);
        System.out.println(obj.val);
        
        obj.change(obj);
        System.out.println(obj.val);
    }
}
