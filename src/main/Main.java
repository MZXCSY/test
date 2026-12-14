package main;

import field.Field;
import view.FieldView;

import javax.swing.JFrame;
import javax.swing.SwingUtilities;
import javax.swing.Timer;

public class Main {
    public static void main(String[] args) {
        Field field = new Field();
        field.initializeAnimals();

        SwingUtilities.invokeLater(() -> {
            FieldView view = new FieldView(field);
            JFrame frame = new JFrame("狐狸与兔子");
            frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
            frame.add(view);
            frame.pack();
            frame.setLocationRelativeTo(null);
            frame.setVisible(true);

            Timer timer = new Timer(500, e -> {
                field.step();
                view.repaint();
            });
            timer.start();
        });
    }
}
