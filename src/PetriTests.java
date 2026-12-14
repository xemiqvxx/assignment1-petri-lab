public class PetriTests {
    private static int passed = 0;
    private static int failed = 0;

    static void main() {
        Microbe m1 = new Microbe("Max", "Yeast", 53, 1.2);
        check("Constructor energy", m1.getEnergy() == 53);
        check("Eat", m1.eat(20) && m1.getEnergy() == 73);
        check("Metabolism", m1.metabolism() == 4);

        Microbe m2 = new Microbe("Tom", "Yeast", 90, 1.0);
        m2.eat(20);
        check("Maximum energy", m2.getEnergy() == 100);

        Microbe m3 = new Microbe("Jack", "Polar", 0, 1.0);
        check("Minimum energy", m3.getEnergy() == 0);

        Microbe m4 = new Microbe("Sam", "Yeast", 80, 1.0);
        check("Division boundary", m4.canDivide());

        Microbe m5 = new Microbe("", "", 500, -3.0);

        check("Invalid energy", m5.getEnergy() == 50);
        check("Invalid size", m5.getSize() == 1.0);
        check("Invalid name", m5.getName().equals("microbe"));
        check("Invalid species", m5.getSpecies().equals("unknown"));

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }

    }
}
