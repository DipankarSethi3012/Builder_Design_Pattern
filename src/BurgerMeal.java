import java.util.List;

public class BurgerMeal {
    //required parameters
    private final String bunType;
    private final String patty;

    //Optional Parameters
    private final boolean hasCheese;
    private final List<String> toppings;
    private final String slice;
    private final String drink;

    private BurgerMeal(BurgerBuilder builder) {
        this.bunType = builder.bunType;
        this.patty = builder.patty;;
        this.hasCheese = builder.hasCheese;
        this.toppings = builder.toppings;
        this.slice = builder.slice;
        this.drink = builder.drink;
    }

    @Override
    public String toString() {
        return "BurgerMeal{" +
                "bunType='" + bunType + '\'' +
                ", patty='" + patty + '\'' +
                ", hasCheese=" + hasCheese +
                ", toppings=" + toppings +
                ", slice='" + slice + '\'' +
                ", drink='" + drink + '\'' +
                '}';
    }

    public static class BurgerBuilder {
        //required
        private final String bunType;
        private final String patty;

        //optional
        private boolean hasCheese;
        private List<String> toppings;
        private String slice;
        private String drink;

        public BurgerBuilder(String bunType, String patty) {
            this.bunType = bunType;
            this.patty = patty;
        }

        public BurgerBuilder withCheese(boolean check) {
            this.hasCheese = check;
            return this;
        }

        public BurgerBuilder withToppings(List<String> toppings) {
            this.toppings = toppings;
            return this;
        }

        public BurgerBuilder withSlice(String slice) {
            this.slice = slice;
            return this;
        }

        public BurgerBuilder withDrink(String drink) {
            this.drink = drink;
            return this;
        }

        public BurgerMeal build() {
            return new BurgerMeal(this);
        }
    }
}
