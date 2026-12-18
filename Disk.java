package towerofhanoi;

import cs2.Shape;
import java.awt.Color;
import student.TestableRandom;

// -------------------------------------------------------------------------
/**
 * Creates the disks that we will be moving around later in the project
 * 
 * @author kausthav gutha
 * @version Oct 19, 2025
 */
public class Disk extends Shape implements Comparable<Disk> {

    /**
     * Temporary hard coded variable
     */
    public static final int DISK_HEIGHT = 15;

    // ----------------------------------------------------------
    /**
     * Create a new Disk object.
     * 
     * @param width
     *            the width of the disk
     */
    public Disk(int width) {
        super(0, 0, width, DISK_HEIGHT);
        TestableRandom gen = new TestableRandom();
        setBackgroundColor(new Color(gen.nextInt(256), gen.nextInt(256), gen
            .nextInt(256)));
    }


    /**
     * compares two disks
     * 
     * @param otherDisk
     *            the other disk being compared to this one
     * @return the difference in width
     */
    public int compareTo(Disk otherDisk) {
        if (otherDisk == null) {
            throw new IllegalArgumentException("Disk cannot be null");
        }
        return this.getWidth() - otherDisk.getWidth();
    }


    @Override
    public String toString() {
        return String.valueOf(getWidth());
    }


    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Disk)) {
            return false;
        }
        Disk other = (Disk)obj;
        return this.getWidth() == other.getWidth();
    }
}
