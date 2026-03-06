import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

class CarTest {
    // przechowalnia wiadomości
    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    public void setUpStreams() {
        System.setOut(new PrintStream(outContent)); // przekierowanie wyjścia
    }

    @AfterEach
    public void restoreStreams() {
        System.setOut(originalOut); // przywracanie normalnej konsoli
    }

    @Test
    public void testCarDrives() {
        Car car = new Car();
        car.drive();

        assertEquals("driving", outContent.toString().trim()); 
    }
}