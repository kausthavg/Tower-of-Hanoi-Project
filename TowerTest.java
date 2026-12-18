package towerofhanoi;

/**
 * tests the Tower class
 * 
 * @author kausthav gutha
 * @version Oct 19, 2025
 */
public class TowerTest extends student.TestCase {
    private Tower tower;
    private Disk one;
    private Disk two;

    // ----------------------------------------------------------
    /**
     * sets up.
     */
    public void setUp() {
        tower = new Tower(Position.LEFT);
        one = new Disk(50);
        two = new Disk(100);
    }


    // ----------------------------------------------------------
    /**
     * tests the position method.
     */
    public void testPosition() {
        assertEquals(Position.LEFT, tower.position());
    }


    // ----------------------------------------------------------
    /**
     * tests the push method
     */
    public void testPush() {
        IllegalArgumentException exception1 = new IllegalArgumentException();
        IllegalStateException exception2 = new IllegalStateException();
        tower.push(one);
        try {
            tower.push(null);

        }
        catch (IllegalArgumentException e) {
            exception1 = e;
        }
        assertNotNull(exception1);

        try {
            tower.push(two);

        }
        catch (IllegalStateException e) {
            exception2 = e;
        }
        assertNotNull(exception2);
        tower.clear();
        tower.push(two);
        tower.push(one);
        assertEquals(one, tower.peek());

    }

}
