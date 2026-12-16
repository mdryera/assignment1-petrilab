public class PetriDish {
    private final String label;
    private final Microbe[] slots;
    private int count;
    private int tickNumber;
    public PetriDish(String label, int capacity) {
        if (label == null || label.isBlank()) {
            this.label = "dish";
        } else  {
            this.label = label;
        }
        if (capacity < 1 || capacity > 100) {
            capacity = 10;
        }
        this.slots = new Microbe[capacity];
        this.count = 0;
        this.tickNumber = 0;
    }
    public String getLabel() {
        return label;
    }
    public int getCount() {
        return count;
    }
    public int getTickNumber() {
        return tickNumber;
    }
    public int getCapacity() {
        return slots.length;
    }
    public boolean add(Microbe m) {
        if (m == null || count == slots.length) {
            return false;
        }
        slots[count] = m;
        count++;
        return true;
    }
    public Microbe get(int index) {
        if ( index < 0 || index >= count ) {
            return null;
        }
        return slots[index];
    }
    public void feedAll(int portion){
        for ( int i = 0; i < count; i++ ) {
            slots[i].eat(portion);
        }
    }
    public int tick(){
        tickNumber++;
        int before = count;
        int added = 0;
        for ( int i = 0; i < before; i++ ) {
            slots[i].live();
        }
        for ( int i = 0; i < before; i++ ) {
            Microbe daughter = slots[i].divide();
            if (daughter != null && add(daughter)) {
                added++;
            }
        }
        return added;
    }
    public int countAlive(){
        int aliveCount = 0;
        for ( int i = 0; i < count; i++ ) {
            if (slots[i].isAlive()) {
                aliveCount++;
            }
        }
        return aliveCount;
    }
}
