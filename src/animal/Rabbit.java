package animal;

import field.Field;

public class Rabbit extends Animal {
    public Rabbit(int row, int col, Field field) {
        super(row, col, field);
    }

    public boolean isRabbit() {
        return true;
    }

    @Override
    public char symbol() {
        return 'R';
    }
}
