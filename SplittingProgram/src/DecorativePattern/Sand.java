package DecorativePattern;

public class Sand extends CoffeeCondiment{
    public Sand(Beverages coffee) {
        super(coffee);
    }
    @Override
    public int getCost() {
        return super.getCost()+5;
    }
}
