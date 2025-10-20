import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        BurgerMeal burgerMeal = new BurgerMeal.BurgerBuilder("wheat", "veg").build();
        BurgerMeal burgerWithCheese = new BurgerMeal.BurgerBuilder("floor", "non-veg").
                withCheese(true).build();

        List<String> toppings = new ArrayList<>(List.of("Onion", "tomatoes", "Capsicum"));
        BurgerMeal fullyLoadedBurger = new BurgerMeal.BurgerBuilder("wheat", "veg")
                .withCheese(true).withToppings(toppings).withSlice("normal")
                .withDrink("Coke").build();

        System.out.println("Normal Burger");
        System.out.println(burgerMeal.toString());

        System.out.println("Cheese Burger");
        System.out.println(burgerWithCheese.toString());

        System.out.println("Fully loaded burger");
        System.out.println(fullyLoadedBurger.toString());

    }
}