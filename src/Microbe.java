public class Microbe {
    private String name;
    private final String species;
    private int energy;
    private double size;
    private int generation;
    private boolean alive;
    public Microbe(String name, String species, int energy, double size) {
        if (name == null || name.isBlank()) {
            this.name = "microbe";
        } else {
            this.name = name;
        }
        if  (species == null || species.isBlank()) {
            this.species = "unknown";
        }  else {
            this.species = species;
        }
        if  (0 <= energy && energy <= 100) {
            this.energy = energy;
        } else  {
            this.energy = 50;
        }
        if  (0.5 <= size && size <= 10.0) {
            this.size = size;
        }  else  {
            this.size = 1.0;
        }
        this.generation = 1;
        this.alive = true;
    }
    public Microbe(String name, String species) {
        this(name,species,50,1.0);
    }
    public String getName() {
        return name;
    }
    public String getSpecies() {
        return species;
    }
    public int getEnergy() {
        return energy;
    }
    public double getSize() {
        return size;
    }
    public int getGeneration() {
        return generation;
    }
    public boolean isAlive() {
        return alive;
    }

    public boolean setName(String name) {
        if (name == null || name.isBlank()) {
            return false;
        } else  {
            this.name = name;
            return true;
        }
    }
    public boolean setSize(double size) {
        if (size >= 0.5 && size <= 10.0) {
            this.size = size;
            return true;
        } else  {
            return false;
        }
    }
    public boolean eat(int food) {
        if (food <= 0 || !alive) {
            return false;
        }
        if (food > 100 - energy) {
            this.energy = 100;
        }  else  {
            this.energy += food;
        }
        return true;
    }
    public int metabolism() {
        return (int) Math.ceil(size * 3);
    }
    public void live() {
        if (!alive) {
            return;
        }
        energy -= metabolism();
        if (energy <= 0) {
            energy = 0;
            alive = false;
        }
    }
    public boolean canDivide() {
        return alive  && energy >=80;
    }
    public Microbe divide() {
        if(!canDivide()) {
            return null;
        }
        energy /= 2;
        Microbe daughter = new Microbe(name + "-g" + (generation + 1), species, energy, size);
        daughter.generation = generation + 1;
        return daughter;
    }
    @Override
    public String toString() {
        return name + " | " + species
                + " | gen " + generation
                + " | energy " + energy
                + " | size " + size
                + " | " + (alive ? "alive" : "dead");
    }
}