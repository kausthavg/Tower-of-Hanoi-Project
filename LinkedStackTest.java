package towerofhanoi;

import java.util.EmptyStackException;
/**
 * tests the LinkedStackTest class
 * 
 * @author kausthav gutha
 * @version Oct 18, 2025
 */
public class LinkedStackTest extends student.TestCase {
    private LinkedStack<String> stack;

    /**
     * Sets up a fresh stack before each test.
     */
    public void setUp() {
        stack = new LinkedStack<String>();
    }


    // ----------------------------------------------------------
    /**
     * Tests push, isEmpty, and size methods
     */
    public void testPushAndIsEmptyAndSize() {
        assertTrue(stack.isEmpty());
        stack.push("A");
        assertFalse(stack.isEmpty());
        assertEquals(1, stack.size());
        assertEquals("[A]", stack.toString());
    }


    // ----------------------------------------------------------
    /**
     * Tests the peek method
     */
    public void testPeek() {
        stack.push("A");
        stack.push("B");
        assertEquals("B", stack.peek());
        assertEquals(2, stack.size());

        stack.clear();
        Exception exception = null;
        try {
            stack.peek();
        }
        catch (EmptyStackException e) {
            exception = e;
        }
        assertNotNull(exception);
    }


    // ----------------------------------------------------------
    /**
     * Tests the pop method
     */
    public void testPop() {
        stack.push("A");
        stack.push("B");
        assertEquals("B", stack.pop());
        assertEquals(1, stack.size());

        stack.clear();
        Exception exception = null;
        try {
            stack.pop();
        }
        catch (EmptyStackException e) {
            exception = e;
        }
        assertNotNull(exception);
    }


    // ----------------------------------------------------------
    /**
     * Tests clear() removes all elements.
     */
    public void testClear() {
        stack.push("A");
        stack.push("B");
        stack.clear();
        assertTrue(stack.isEmpty());
        assertEquals(0, stack.size());
    }


    // ----------------------------------------------------------
    /**
     * Tests toString() output formatting.
     */
    public void testToString() {
        stack.push("X");
        stack.push("Y");
        stack.push("Z");
        assertEquals("[Z, Y, X]", stack.toString());
    }

}
