public class Staff extends AgencyMember {
    String position;

    Staff(String n, int a, String p) {
        super(n, a);
        position = p;
    }

    void showInfo() {
        super.showInfo();
        System.out.println("Jabatan: " + position);
    }
}