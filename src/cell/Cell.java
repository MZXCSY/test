package cell;

import animal.Location;

public interface Cell {
    int MOVE = 0;
    int EAT = 1;
    int GIVE_BIRTH = 2;

    int getCol();
    int getRow();
    void act(Location[] emptyLocations);
    boolean isEmpty();
    boolean isRabbit();
    boolean isAlive();
    int getAge();
    int getActionIntent(Cell cell);
    char symbol();
}
