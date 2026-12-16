public class PetriTests {
    private static int passed = 0, failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        Microbe m = new Microbe("Alpha", "Bacillus");

        check("Default energy", m.getEnergy() == 50);

        m.eat(20);
        check("Eating", m.getEnergy() == 70);

        m.live();
        check("Metabolism", m.getEnergy() == 67);

        PetriDish dish = new PetriDish("Test dish", 1);
        check("Add microbe", dish.add(m));

        m.eat(100);
        check("Energy limit", m.getEnergy() == 100);
        Microbe parent = new Microbe("Parent", "Bacillus", 80, 1.0);
        Microbe daughter = parent.divide();
        check("Division at 80", daughter != null && parent.getEnergy() == 40 && daughter.getEnergy() == 40);

        check("Full dish", !dish.add(parent));

        Microbe invalid = new Microbe("Invalid", "Bacillus", -10, 1.0);
        check("Invalid energy", invalid.getEnergy() == 50);

        check("Invalid size", !m.setSize(-1));
        check("Null microbe", !dish.add(null));
        check("Invalid index", dish.get(-1) == null);
        check("Negative food", !m.eat(-10));

        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}