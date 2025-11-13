public class Soloist extends Artist  {
    String debutSong; // variable untuk nyimpan lagu debut solois

    Soloist (String n, int a, String g, String ds){
        super(n, a, g); // n = name, a = age, g = genre
        //super (n. a. g) digunakan untuk memanggil kostruktor dari class Artists
        debutSong = ds; //menyimpan lagu debut ke variable debutSong
    }
    void showInfo () { // memanggil semua data artist
        super.showInfo(); // menampilkan data dari kelas artists (nama, umur, genre)
        System.out.println("Debut Song: " + debutSong);
    }
}
