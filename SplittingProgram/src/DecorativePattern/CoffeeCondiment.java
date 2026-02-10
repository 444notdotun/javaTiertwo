package DecorativePattern;

public abstract class CoffeeCondiment  implements Beverages{
    Beverages coffee;
    @Override
    public String getDescription() {
        return "";
    }
    @Override
    public int getCost() {
        return coffee.getCost();
    }
    public CoffeeCondiment(Beverages coffee){
        this.coffee = coffee;
    }

}
