
package mahasiswa;

public class Mahasiswa {
    public String namaMhs;
    public Matakuliah[] mk;
    
    public Mahasiswa(){
        
    }
    
    public Mahasiswa(String nm, Matakuliah[] kul){
        namaMhs = nm;
        mk = kul;
    }
    
    public void tampilData(){
        System.out.println("Nama Mhs = " + namaMhs);
        for(int i = 0; i < mk.length; i++){
            mk[i].tampilData();
        }
    }
}
