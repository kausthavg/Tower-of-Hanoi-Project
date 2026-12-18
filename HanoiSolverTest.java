package towerofhanoi;

/**
 * tests the HanoiSolver class
 * 
 * @author kausthav gutha
 * @version Oct 20, 2025
 */
public class HanoiSolverTest extends student.TestCase {
    private HanoiSolver solver;
    private Tower left;
    private Tower center;
    private Tower right;

    /**
     * Sets up
     */
    public void setUp() {
        solver = new HanoiSolver(3);
        left = solver.getTower(Position.LEFT);
        center = solver.getTower(Position.CENTER);
        right = solver.getTower(Position.RIGHT);
    }


    // ----------------------------------------------------------
    /**
     * Tests the disks method.
     */
    public void testDisks() {
        assertEquals(3, solver.disks());
    }


    // ----------------------------------------------------------
    /**
     * Tests the getTower method.
     */
    public void testGetTower() {
        assertEquals(left, solver.getTower(Position.LEFT));
        assertEquals(center, solver.getTower(Position.CENTER));
        assertEquals(right, solver.getTower(Position.RIGHT));
    }


    // ----------------------------------------------------------
    /**
     * Tests the move method.
     */
    public void testMove() {
        Disk disk = new Disk(50);
        left.push(disk);
        assertEquals(disk, left.peek());
        solver.move(left, right);
        assertTrue(left.isEmpty());
        assertEquals(disk, right.peek());
    }


    // ----------------------------------------------------------
    /**
     * Tests the solve method.
     */
    public void testSolve() {
        Disk large = new Disk(100);
        Disk medium = new Disk(75);
        Disk small = new Disk(50);
        left.push(large);
        left.push(medium);
        left.push(small);

        solver.solve();
        assertTrue(left.isEmpty());
        assertTrue(center.isEmpty());
        assertEquals(3, right.size());
    }


    // ----------------------------------------------------------
    /**
     * Tests the toString method.
     */
    public void testToString() {
        Disk disk = new Disk(50);
        left.push(disk);
        String result = solver.toString();
        assertTrue(result.contains(left.toString()));
        assertTrue(result.contains(center.toString()));
        assertTrue(result.contains(right.toString()));
    }
}
