package assignment1;

import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.*;

import java.rmi.registry.LocateRegistry;
import java.rmi.registry.Registry;

public class CalculatorClientTest {

    private static Calculator stub;


    @BeforeAll
    public static void setUp() throws Exception {
        Registry registry = LocateRegistry.getRegistry("localhost", 1099);
        stub = (Calculator) registry.lookup("Calculator");
    }
 // Clear stack before each test by popping until empty
    @BeforeEach
    public void clearStack() throws Exception {
        // Clear stack before each test by popping until empty
        while (!stub.isEmpty()) {
            stub.pop();
        }
    }

    @Test
    public void testPushValueAndPop() throws Exception {
        stub.pushValue(42);
        assertEquals(42, stub.pop());
    }

    @Test
    public void testPushOperationMin() throws Exception {
        stub.pushValue(10);
        stub.pushValue(5);
        stub.pushOperation("min");
        assertEquals(5, stub.pop());
    }

    @Test
    public void testPushOperationMax() throws Exception {
        stub.pushValue(10);
        stub.pushValue(5);
        stub.pushOperation("max");
        assertEquals(10, stub.pop());
    }

    @Test
    public void testPushOperationLCM() throws Exception {
        stub.pushValue(4);
        stub.pushValue(6);
        stub.pushOperation("lcm");
        assertEquals(12, stub.pop());
    }

    @Test
    public void testPushOperationGCD() throws Exception {
        stub.pushValue(48);
        stub.pushValue(18);
        stub.pushOperation("gcd");
        assertEquals(6, stub.pop());
    }

    @Test
    public void testIsEmpty() throws Exception {
        assertTrue(stub.isEmpty());
        stub.pushValue(1);
        assertFalse(stub.isEmpty());
    }

    @Test
    public void testDelayPop() throws Exception {
        stub.pushValue(99);
        long startTime = System.currentTimeMillis();
        int result = stub.delayPop(500);
        long elapsed = System.currentTimeMillis() - startTime;

        assertEquals(99, result);
        assertTrue(elapsed >= 500, "Delay was too short");
    }
}