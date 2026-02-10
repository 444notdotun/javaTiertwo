package DecorativePattern;

public interface Beverages {
    public String getDescription();
    public int getCost();
    default int getcount(int counter ){
        return counter;
    }
}
