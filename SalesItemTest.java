import static org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

public class SalesItemTest
{
    public SalesItemTest()
    {
    }
    @BeforeEach
    public void setUp()
    {
    }
    @AfterEach
    public void tearDown()
    {
    }
    @Test
    public void demo()
    {
        SalesItem item1 = new SalesItem("Laptop Asus", 15000000);
        assertEquals(true, item1.addComment("Fajar", "Produk bagus!", 5));
        item1.showInfo();
        assertEquals(false, item1.addComment("Jokowi", "Produk jelek", 0));
        assertEquals(false, item1.addComment("Fajar", "Produk bagus (lagi)", 4));
        item1.findMostHelpfulComment();
    }
}
