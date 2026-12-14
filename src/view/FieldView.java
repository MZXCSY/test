package view;

import cell.Cell;
import field.Field;

import javax.swing.JPanel;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.Graphics;

public class FieldView extends JPanel {
    private static final int CELL_SIZE = 30;
    private static final Color GROUND_COLOR = new Color(0xF7F5E8);
    private static final Color GRID_COLOR = new Color(0xC8C8C8);
    private static final Color FOX_COLOR = new Color(0xD2691E);
    private static final Color RABBIT_COLOR = new Color(0xFFFFFF);
    private static final Color RABBIT_EDGE_COLOR = new Color(0x555555);

    private final Field field;

    public FieldView(Field field) {
        this.field = field;
        setPreferredSize(new Dimension(field.getCols() * CELL_SIZE, field.getRows() * CELL_SIZE));
        setBackground(Color.WHITE);
    }

    @Override
    protected void paintComponent(Graphics g) {
        super.paintComponent(g);
        field.forEach(cell -> drawCell(g, cell));
    }

    private void drawCell(Graphics g, Cell cell) {
        int x = cell.getCol() * CELL_SIZE;
        int y = cell.getRow() * CELL_SIZE;

        g.setColor(GROUND_COLOR);
        g.fillRect(x, y, CELL_SIZE, CELL_SIZE);

        switch (cell.symbol()) {
            case 'F' -> {
                g.setColor(FOX_COLOR);
                g.fillOval(x + 4, y + 4, CELL_SIZE - 8, CELL_SIZE - 8);
            }
            case 'R' -> {
                g.setColor(RABBIT_COLOR);
                g.fillOval(x + 8, y + 8, CELL_SIZE - 16, CELL_SIZE - 16);
                g.setColor(RABBIT_EDGE_COLOR);
                g.drawOval(x + 8, y + 8, CELL_SIZE - 16, CELL_SIZE - 16);
            }
            default -> {
            }
        }

        g.setColor(GRID_COLOR);
        g.drawRect(x, y, CELL_SIZE, CELL_SIZE);
    }
}
