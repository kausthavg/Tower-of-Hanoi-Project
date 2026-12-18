package towerofhanoi;

/**
 * creates the towers the disks will be on
 * 
 * @author kausthav gutha
 * @version Oct 19, 2025
 */
public class Tower extends LinkedStack<Disk> {
    private Position position;

    // ----------------------------------------------------------
    /**
     * Create a new Tower object.
     * 
     * @param position
     *            the position of the tower
     */
    public Tower(Position position) {
        super();
        this.position = position;
    }


    // ----------------------------------------------------------
    /**
     * returns the position.
     * 
     * @return position
     */
    public Position position() {
        return position;
    }


    @Override
    public void push(Disk disk) {
        if (disk == null) {
            throw new IllegalArgumentException("Cannot push null Disk");
        }
        if (isEmpty() || peek().compareTo(disk) > 0) {
            super.push(disk);
        }
        else {
            throw new IllegalStateException(
                "Cannot place larger disk on smaller disk");
        }
    }
}
