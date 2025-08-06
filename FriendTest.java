//Driver Class --> butuh main method
public class FriendTest {
    public static void main(String[] args) {
       // membuat object
        Friend Janeeta = new Friend("JaneetaNowa", 16, "Badminton", "MTS M3 AL FURQAN Banjarmasin", "X RPL 7");
        Friend Dafa = new Friend("DafaHakim", 16, "catur", "SMP BLITER", "X RPL 7");
        Friend Ahcmad = new Friend("AchmadRyu", 15, "Bermain Game", "MTSN 3 PAKIS", "X RPL 7");
        Friend Elzhar = new Friend("ElzharAdam", 16, "Masak", "SMPN 1 GIRI", "X RPL 7");
        Friend Grisli = new Friend("GrisliBillywanto", 16, "Belajar", "SMPN 4 KEPANJEN", "X RPL 7");

        Janeeta.print();
        Dafa.print();
        Ahcmad.print();
        Elzhar.print();
        Grisli.print();
    
    }
}
