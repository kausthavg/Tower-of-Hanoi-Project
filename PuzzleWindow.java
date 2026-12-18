package towerofhanoi;

import cs2.Button;
import cs2.Shape;
import cs2.Window;
import cs2.WindowSide;
import java.awt.*;
import java.util.Observable;
import java.util.Observer;

/**
 * The main front-end work and the view for the Tower of Hanoi puzzle (Fall
 * 2024)
 *
 * @author Kausthav Gutha
 * @version 10/20/21
 */
@SuppressWarnings("deprecation")
public class PuzzleWindow implements Observer {
    private HanoiSolver game;
    private Shape left;
    private Shape center;
    private Shape right;
    private Window window;
    /**
     * A factor in which the width of the disks are multiplied by
     */
    public static final int WIDTH_FACTOR = 12;
    /**
     * The vertical gap between each disk on the tower
     */
    public static final int DISK_GAP = 2;
    /**
     * The height of each disk on the tower
     */
    public static final int DISK_HEIGHT = 15;

    /**
     * Creates a new PuzzleWindow view for a given HanoiSolver game
     *
     * @param game
     *            the game to create a view for
     */
    public PuzzleWindow(HanoiSolver game) {

        this.game = game;
        game.addObserver(this);

        window = new Window("Tower of Hanoi");

        int poleHeight = 200;
        int poleWidth = 15;
        int poleY = (window.getGraphPanelHeight() / 2) - (poleHeight / 2);

        left = new Shape(200 - (poleWidth / 2), poleY, poleWidth, poleHeight,
            new Color(50, 50, 50));
        center = new Shape((window.getGraphPanelWidth() / 2) - (poleWidth / 2),
            poleY, poleWidth, poleHeight, new Color(50, 50, 50));
        right = new Shape((window.getGraphPanelWidth() - 200) - (poleWidth / 2),
            poleY, poleWidth, poleHeight, new Color(50, 50, 50));

        for (int width = (game.disks() + 1)
            * WIDTH_FACTOR; width > WIDTH_FACTOR; width -= WIDTH_FACTOR) {

            Disk disk = new Disk(width);

            game.getTower(Position.LEFT).push(disk);

            window.addShape(disk);

            moveDisk(Position.LEFT);
        }

        window.addShape(left);
        window.addShape(center);
        window.addShape(right);

        Shape leftBase = new Shape(left.getX() - 40, left.getY() + left
            .getHeight(), 80, 15, Color.DARK_GRAY);
        Shape centerBase = new Shape(center.getX() - 40, center.getY() + center
            .getHeight(), 80, 15, Color.DARK_GRAY);
        Shape rightBase = new Shape(right.getX() - 40, right.getY() + right
            .getHeight(), 80, 15, Color.DARK_GRAY);

        window.addShape(leftBase);
        window.addShape(centerBase);
        window.addShape(rightBase);

        Button solve = new Button("Solve");
        solve.onClick(this, "clickedSolve");
        window.addButton(solve, WindowSide.SOUTH);
    }


    private void moveDisk(Position position) {
        Tower tower = game.getTower(position);
        Disk currentDisk = tower.peek();

        Shape currentPole;

        if (position == Position.LEFT) {
            currentPole = left;
        }
        else if (position == Position.CENTER) {
            currentPole = center;
        }
        else if (position == Position.RIGHT) {
            currentPole = right;
        }
        else {
            return;
        }

        int x = currentPole.getX() + (currentPole.getWidth() / 2) - (currentDisk
            .getWidth() / 2);

        int y = currentPole.getY() + currentPole.getHeight() - (tower.size()
            * (DISK_HEIGHT + DISK_GAP));

        currentDisk.moveTo(x, y);
    }


    /**
     * Updates the view whenever a disk is moved in the back-end
     *
     * @param o
     *            The observable that triggered the update
     * @param arg
     *            arguments sent by the game; should be a position
     */
    @Override
    public void update(Observable o, Object arg) {
        if (arg.getClass() == Position.class) {
            Position position = (Position)arg;
            moveDisk(position);
            sleep();
        }
    }


    /**
     * Runs when the Solve button is clicked, tells the puzzle to start solving
     *
     * @param button
     *            the button that was clicked
     */
    public void clickedSolve(Button button) {
        button.disable();
        new Thread() {
            public void run() {
                game.solve();
            }
        }.start();
    }


    private void sleep() {
        try {
            Thread.sleep(500);
        }
        catch (Exception e) {
        }
    }
}
