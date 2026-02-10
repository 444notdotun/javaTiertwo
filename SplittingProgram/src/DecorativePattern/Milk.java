package DecorativePattern;

public class Milk extends CoffeeCondiment {

    public Milk(Beverages coffee) {
        super(coffee);
    }
    @Override
    public int getCost() {
        return super.getCost()+7;
    }
}
