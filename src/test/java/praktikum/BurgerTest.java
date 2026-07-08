package praktikum;

import org.junit.Before;
import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;

import java.util.Arrays;
import java.util.Collection;

import static org.junit.Assert.*;
import static org.mockito.Mockito.*;

@RunWith(Parameterized.class)
public class BurgerTest {
    private Burger burger;
    private Bun mockBun;
    private Ingredient mockIngredient;

    private final float bunPrice;
    private final float ingredientPrice;
    private final float expectedTotalPrice;

    public BurgerTest(float bunPrice, float ingredientPrice, float expectedTotalPrice) {
        this.bunPrice = bunPrice;
        this.ingredientPrice = ingredientPrice;
        this.expectedTotalPrice = bunPrice * 2 + ingredientPrice;
    }

    @Parameterized.Parameters(name = "{index}: bun={0}, ing={1}, expected={2}")
    public static Collection<Object[]> data() {
        return Arrays.asList(new Object[][]{
                {10.0f, 5.0f, 25.0f},
                {20.5f, 15.0f, 56.0f}
        });
    }

    @Before
    public void setUp() {
        burger = new Burger();
        mockBun = mock(Bun.class);
        when(mockBun.getPrice()).thenReturn(bunPrice);
        when(mockBun.getName()).thenReturn("Test Bun");

        mockIngredient = mock(Ingredient.class);
        when(mockIngredient.getPrice()).thenReturn(ingredientPrice);
        when(mockIngredient.getName()).thenReturn("Test Ingredient");
        when(mockIngredient.getType()).thenReturn(IngredientType.FILLING);
    }

    @Test
    public void shouldCalculatePriceCorrectly() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);
        assertEquals(expectedTotalPrice, burger.getPrice(), 0.001);
    }

    @Test
    public void shouldAddAndRemoveIngredient() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);
        assertEquals(1, burger.ingredients.size());

        burger.removeIngredient(0);
        assertEquals(0, burger.ingredients.size());
    }

    @Test
    public void shouldMoveIngredient() {
        burger.setBuns(mockBun);
        Ingredient ing1 = mock(Ingredient.class);
        Ingredient ing2 = mock(Ingredient.class);
        burger.addIngredient(ing1);
        burger.addIngredient(ing2);

        burger.moveIngredient(0, 1);
        assertEquals(ing2, burger.ingredients.get(0));
        assertEquals(ing1, burger.ingredients.get(1));
    }

    @Test
    public void shouldGenerateReceipt() {
        burger.setBuns(mockBun);
        burger.addIngredient(mockIngredient);

        String receipt = burger.getReceipt();
        assertTrue(receipt.contains("Test Bun"));
        assertTrue(receipt.contains("filling"));
        assertTrue(receipt.contains("Test Ingredient"));
        assertTrue(receipt.contains(String.format("%.6f", expectedTotalPrice)));
    }
}