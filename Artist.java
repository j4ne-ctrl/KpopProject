public class Artist extends AgencyMember {
    String genre;

    Artist(String n, int a, String g) {
        super(n, a);
        genre = g;
    }

    void showInfo() {
        super.showInfo();
        System.out.println("Genre: " + genre);
    }
}