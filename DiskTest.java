package towerofhanoi;

/**
 * tests the disk class
 * 
 * @author kausthav gutha
 * @version Oct 19, 2025
 */
public class DiskTest extends student.TestCase {
    private Disk disk1;
    private Disk disk2;

    // ----------------------------------------------------------
    /**
     * sets up
     */
    public void setUp() {
        disk1 = new Disk(50);
        disk2 = new Disk(100);
    }


    // ----------------------------------------------------------
    /**
     * tests compareTo.
     */
    public void testCompareTo() {
        assertTrue(disk1.compareTo(disk2) < 0);
        assertTrue(disk2.compareTo(disk1) > 0);
        assertEquals(0, disk1.compareTo(new Disk(50)));
    }


    // ----------------------------------------------------------
    /**
     * tests equals.
     */
    public void testEquals() {
        assertTrue(disk1.equals(new Disk(50)));
        assertFalse(disk1.equals(disk2));
        assertFalse(disk1.equals(null));
    }

}
