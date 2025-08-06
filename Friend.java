//Object Class --> membutuhkan main method
public class Friend {
    //property class
       String fullname;
       String SMP;
       String Kelas;
       String Hobi;
       int Umur;

       //constructor
       public Friend(String n, int u, String h, String s, String k){
        fullname = n;
        Hobi = h;
        Umur = u;
        Kelas = k;
        SMP = s;

       }
    //method untuk menampilkan data
    public void print(){
        System.out.println(fullname);
        System.out.println(Umur);
        System.out.println(Hobi);
        System.out.println("Umur : "+ Umur);
        System.out.println(SMP);

    }
}
