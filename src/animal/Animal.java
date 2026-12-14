package animal;

import cell.Cell;
import field.Field;

import java.util.Random;

public abstract class Animal implements Cell {
    private Location location;
    private final Field field;
    private int age = 1;
    private int ageLimit = 12;
    private boolean isAlive = true;

    protected Animal(int row, int col, Field field) {
        this.location = new Location(row, col);
        this.field = field;
    }

    public int getRow() {
        return location.getRow();
    }

    public int getCol() {
        return location.getCol();
    }

    public void die() {
        isAlive = false;
    }

    public void agePlusOne() {
        age++;
        if (age > ageLimit) {
            die();
        }
    }

    public int getAge() {
        return age;
    }

    public void move(Location[] emptyLocations) {
        if (emptyLocations.length == 0) {
            return;
        }
        moveTo(emptyLocations[new Random().nextInt(emptyLocations.length)]);
    }

    public void moveTo(Location target) {
        field.relocate(getRow(), getCol(), target.getRow(), target.getCol());
        this.location = target;
    }

    public boolean isAlive() {
        return isAlive;
    }

    public void act(Location[] emptyLocations) {
        agePlusOne();
        if (!isAlive) {
            return;
        }
        move(emptyLocations);
    }

    public boolean isEmpty() {
        return false;
    }

    public boolean isRabbit() {
        return false;
    }

    public int getActionIntent(Cell cell) {
        Random rnd = new Random();
        if (cell.isRabbit()) {
            int i = 1;
            i++;
            return rnd.nextBoolean() ? MOVE : GIVE_BIRTH;
        }
        return rnd.nextInt(3);
    }

    public abstract char symbol();
}
