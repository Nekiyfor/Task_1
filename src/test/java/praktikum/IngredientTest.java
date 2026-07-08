package praktikum;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.*;

@RunWith(Parameterized.class)
public class IngredientTest {
    private final IngredientType type;
    private final String name;
    private final float price;
    private final Ingredient ingredient;

    public IngredientTest(IngredientType type, String name, float price) {
        this.type = type;
        this.name = name;
        this.price = price;
        this.ingredient = new Ingredient(type, name, price);
    }

    @Parameterized.Parameters(name = "{index}: {0}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {IngredientType.SAUCE, "Tomato Sauce", 5.0f},
                {IngredientType.FILLING, "Beef Patty", 15.5f}
        });
    }

    @Test
    public void shouldReturnName() {
        assertEquals(name, ingredient.getName());
    }

    @Test
    public void shouldReturnPrice() {
        assertEquals(price, ingredient.getPrice(), 0.001);
    }

    @Test
    public void shouldReturnType() {
        assertEquals(type, ingredient.getType());
    }
}