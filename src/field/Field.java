package field;

import animal.Animal;
import animal.Empty;
import animal.Fox;
import animal.Location;
import animal.Rabbit;
import cell.Cell;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class Field {
    public static final int ROWS = 20;
    public static final int COLS = 20;

    private final Cell[][] cells = new Cell[ROWS][COLS];

    public int getRows() {
        return ROWS;
    }

    public int getCols() {
        return COLS;
    }

    public void initializeAnimals() {
        Random rnd = new Random();
        for (int i = 0; i < ROWS; i++) {
            for (int j = 0; j < COLS; j++) {
                double r = rnd.nextDouble();
                if (r < 0.1) {
                    cells[i][j] = new Fox(i, j, this);
                } else if (r < 0.4) {
                    cells[i][j] = new Rabbit(i, j, this);
                } else {
                    cells[i][j] = new Empty(i, j);
                }
            }
        }
    }

    public void forEach(Consumer<Cell> consumer) {
        for (Cell[] row : cells) {
            for (Cell cell : row) {
                consumer.accept(cell);
            }
        }
    }

    public void forEachNeighbor(Cell cell, Consumer<Cell> consumer) {
        int row = cell.getRow();
        int col = cell.getCol();
        for (int i = row - 1; i <= row + 1; i++) {
            for (int j = col - 1; j <= col + 1; j++) {
                if (i < 0 || i >= ROWS || j < 0 || j >= COLS) {
                    continue;
                }
                if (i == row && j == col) {
                    continue;
                }
                consumer.accept(cells[i][j]);
            }
        }
    }

    public Location[] getSpecialLocations(Cell cell, Predicate<Cell> predicate) {
        List<Location> locations = new ArrayList<>();
        forEachNeighbor(cell, neighbor -> {
            if (predicate.test(neighbor)) {
                locations.add(new Location(neighbor.getRow(), neighbor.getCol()));
            }
        });
        return locations.toArray(new Location[0]);
    }

    public Location[] getEmptyLocations(Cell cell) {
        return getSpecialLocations(cell, Cell::isEmpty);
    }

    public Location[] getRabbitLocations(Cell cell) {
        return getSpecialLocations(cell, Cell::isRabbit);
    }

    public void relocate(int oldRow, int oldCol, int newRow, int newCol) {
        cells[newRow][newCol] = cells[oldRow][oldCol];
        cells[oldRow][oldCol] = new Empty(oldRow, oldCol);
    }

    public void setEmpty(Location location) {
        cells[location.getRow()][location.getCol()] = new Empty(location.getRow(), location.getCol());
    }

    public void foxEatRabbit(Cell cell, Location[] rabbitLocations) {
        if (rabbitLocations.length == 0) {
            return;
        }
        if (!(cell instanceof Animal animal)) {
            return;
        }
        // 狐狸搬到兔子所在的格子，覆盖掉兔子即视为吃掉
        animal.moveTo(rabbitLocations[new Random().nextInt(rabbitLocations.length)]);
    }

    private void removeIfDead(Cell cell) {
        if (cell.isAlive()) {
            return;
        }
        if (cells[cell.getRow()][cell.getCol()] == cell) {
            setEmpty(new Location(cell.getRow(), cell.getCol()));
        }
    }

    public void getBaby(Cell cell) {
        if (cell.getAge() < 9) {
            return;
        }
        Location[] emptyLocations = getEmptyLocations(cell);
        if (emptyLocations.length == 0) {
            return;
        }
        Location target = emptyLocations[new Random().nextInt(emptyLocations.length)];
        if (cell.isRabbit()) {
            cells[target.getRow()][target.getCol()] = new Rabbit(target.getRow(), target.getCol(), this);
        } else {
            cells[target.getRow()][target.getCol()] = new Fox(target.getRow(), target.getCol(), this);
        }
    }

    public void step() {
        List<Cell> snapshot = new ArrayList<>();
        forEach(snapshot::add);
        for (Cell cell : snapshot) {
            if (cell.isEmpty()) {
                continue;
            }
            // 本轮已被吃掉或已搬走的动物不再行动
            if (cells[cell.getRow()][cell.getCol()] != cell) {
                continue;
            }
            int intent = cell.getActionIntent(cell);
            if (intent == Cell.MOVE) {
                cell.act(getEmptyLocations(cell));
                removeIfDead(cell);
            } else if (intent == Cell.EAT) {
                foxEatRabbit(cell, getRabbitLocations(cell));
            } else if (intent == Cell.GIVE_BIRTH) {
                getBaby(cell);
            }
        }
    }
}
