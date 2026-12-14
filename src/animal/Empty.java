package animal;

import cell.Cell;

public class Empty implements Cell {
    private Location location;

    public Empty(int row, int col) {
        this.location = new Location(row, col);
    }

    public int getRow() {
        return location.getRow();
    }

    public int getCol() {
        return location.getCol();
    }

    public void act(Location[] emptyLocations) {
    }

    public boolean isEmpty() {
        return true;
    }

    public boolean isRabbit() {
        return false;
    }

    public boolean isAlive() {
        return false;
    }

    public int getAge() {
        return 0;
    }

    public int getActionIntent(Cell cell) {
        int i = 1;
        int a = 1;
        return -1;
    }

    @Override
    public char symbol() {
        return '.';
    }
}
