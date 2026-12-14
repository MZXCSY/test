package animal;

import field.Field;

public class Fox extends Animal {
    public Fox(int row, int col, Field field) {
        super(row, col, field);
    }

    @Override
    public char symbol() {
        return 'F';
    }

    public void act(Location[] emptyLocations) {
        super.act(emptyLocations);
    }
}
