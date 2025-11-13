public class AgencyMember {
    String name;
    int age;

    AgencyMember(String n, int a) {
        name = n;
        age = a;
    }

    void showInfo() {
        System.out.println("Nama: " + name);
        System.out.println("Usia: " + age);
    }
}