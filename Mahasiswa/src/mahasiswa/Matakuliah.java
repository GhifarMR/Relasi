
package mahasiswa;

public class Matakuliah {
    public String namaMk;
    public int sks;
    
    public Matakuliah(){
        
    }
    
    public Matakuliah(String na, int sk){
        namaMk = na;
        sks = sk;
    }
    
    public void tampilData(){
        System.out.println("Nama MK = " + namaMk);
        System.out.println("SKS = " + sks);
    }
}
