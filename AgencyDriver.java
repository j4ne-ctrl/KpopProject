public class AgencyDriver {
    public static void main(String[] args) {
        System.out.println("=== Data Agency K-Pop ===\n");

        Staff staff1 = new Staff("Kim Hana", 28, "Manajer");
        IdolGroup idol1 = new IdolGroup("Jisoo", 25, "Pop", "BlackPink", 4);
        Soloist solo1 = new Soloist("IU", 30, "Ballad", "Good Day");

        System.out.println("-- Data Staff --");
        staff1.showInfo();

        System.out.println("\n-- Data Idol Group --");
        idol1.showInfo();

        System.out.println("\n-- Data Soloist --");
        solo1.showInfo();
    }
}
