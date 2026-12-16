public class Main {
    public static void main(String[] args) {
        PetriDish dish = new PetriDish("Petri Lab", 20);
            dish.add(new Microbe("Alpha", "Bacillus", 90, 2.0));
            dish.add(new Microbe("Beta", "E.coli", 5, 3.0));
            dish.add(new Microbe("Gamma", "Bacillus", 60, 1.5));
            dish.add(new Microbe("Delta", "E.coli", 70, 2.5));
            dish.add(new Microbe("Yerassyl", "E.coli", 95, 1.0));

            Microbe invalid = new Microbe(null, "", -10, -2.0);
            System.out.println("Invalid microbe: " + invalid);
            for (int i = 1; i <= 8; i++) {
                System.out.println("\nTick " + i);

                int added = dish.tick();
                System.out.println("New microbes: " + added);

                dish.printReport();

                if (i == 4) {
                    System.out.println("Removed: " + dish.removeDead());
                }

                dish.feedAll(10);
            }
            System.out.println("\nFinal report:");
            System.out.println(dish);
            System.out.println("Strongest: " + dish.strongest());
            System.out.println("Average energy: " + dish.averageEnergy());
    }
}
