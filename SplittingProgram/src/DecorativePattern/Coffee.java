package DecorativePattern;

public class Coffee implements Beverages {
    private int cost;
    public  Coffee( int cost) {
        this.cost = cost;
    }
    @Override
    public int getCost() {
        return cost;
    }
    @Override
    public String getDescription() {
        return "Coffee";
    }

}
