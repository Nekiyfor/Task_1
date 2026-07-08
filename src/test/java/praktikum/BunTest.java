package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class BunTest {
    private final String name;
    private final float price;
    private final Bun bun;

    public BunTest(String name, float price) {
        this.name = name;
        this.price = price;
        this.bun = new Bun(name, price);
    }

    @Parameterized.Parameters(name = "{index}: {0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {"Bun A", 10.5f},
                {"Bun B", 20.0f}
        });
    }

    @Test
    public void shouldReturnName() {
        assertEquals(name, bun.getName());
    }

    @Test
    public void shouldReturnPrice() {
        assertEquals(price, bun.getPrice(), 0.001);
    }
}