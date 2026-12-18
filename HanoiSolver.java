package towerofhanoi;

import java.util.Observable;

/**
 * This class solves the puzzle
 * 
 * @author kausthav gutha
 * @version Oct 20, 2025
 */
@SuppressWarnings("deprecation")
public class HanoiSolver extends Observable {
    private Tower left;
    private Tower center;
    private Tower right;
    private int numDisks;

    // ----------------------------------------------------------
    /**
     * Create a new HanoiSolver object.
     * 
     * @param numDisks
     *            the number of disks in the game
     */
    public HanoiSolver(int numDisks) {
        this.numDisks = numDisks;
        left = new Tower(Position.LEFT);
        center = new Tower(Position.CENTER);
        right = new Tower(Position.RIGHT);
    }


    // ----------------------------------------------------------
    /**
     * returns the number of disks.
     * 
     * @return numDisks the number of disks
     */
    public int disks() {
        return numDisks;
    }


    // ----------------------------------------------------------
    /**
     * gets the position of the tower.
     * 
     * @param pos
     *            the position of the tower
     * @return left, right, or center
     */
    public Tower getTower(Position pos) {
        if (pos == Position.LEFT) {
            return left;
        }
        else if (pos == Position.CENTER) {
            return center;
        }
        else {
            return right;
        }

    }


    // ----------------------------------------------------------
    /**
     * move the disk.
     * 
     * @param source
     *            the tower the disk starts at
     * @param destination
     *            the tower the disk ends at
     */
    public void move(Tower source, Tower destination) {
        destination.push(source.pop());
        setChanged();
        notifyObservers(destination.position());
    }


    // ----------------------------------------------------------
    /**
     * solves the hanoi tower puzzle.
     * 
     * @param currentDisks
     *            the current amount of disks
     * @param startPole
     *            the tower all the disks start at
     * @param tempPole
     *            the tower in the middle
     * @param endPole
     *            the tower all the disks end at
     */
    public void solveTowers(
        int currentDisks,
        Tower startPole,
        Tower tempPole,
        Tower endPole) {
        if (currentDisks == 1) {
            move(startPole, endPole);
        }
        else {
            solveTowers(currentDisks - 1, startPole, endPole, tempPole);
            move(startPole, endPole);
            solveTowers(currentDisks - 1, tempPole, startPole, endPole);
        }
    }


    // ----------------------------------------------------------
    /**
     * calls solveTowers.
     */
    public void solve() {
        solveTowers(numDisks, left, center, right);
    }


    @Override
    public String toString() {
        return left.toString() + center.toString() + right.toString();
    }
}
