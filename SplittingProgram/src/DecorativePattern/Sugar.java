package DecorativePattern;

public class Sugar  extends CoffeeCondiment{
    public Sugar(Beverages coffee) {
        super(coffee);
    }

    @Override
    public  int getCost() {
        return super.getCost()+4;
    }

}
