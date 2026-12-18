package towerofhanoi;

/**
 * runs the whole project
 * 
 * @author kausthav gutha
 * @version Oct 21, 2025
 */
public class ProjectRunner {
    // ----------------------------------------------------------
    /**
     * main method.
     * 
     * @param args
     */
    public static void main(String[] args) {
        int disks = 5;
        if (args.length == 1) {
            disks = Integer.parseInt(args[0]);
        }
        HanoiSolver solver = new HanoiSolver(disks);
        new PuzzleWindow(solver);
    }
}
