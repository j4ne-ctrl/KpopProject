public class IdolGroup extends Artist {
    String groupName;
    int memberCount;

    IdolGroup(String n, int a, String g, String gn, int mc) {
        super(n, a, g);
        groupName = gn;
        memberCount = mc;
    }

    void showInfo() {
        super.showInfo();
        System.out.println("Nama Grup: " + groupName);
        System.out.println("Jumlah Member: " + memberCount);
    }
}