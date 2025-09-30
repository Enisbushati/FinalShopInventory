public class Clothes extends Product {
    private int size;

    public Clothes(String name, double price, int size) {
        super(name, price);
        this.size = size;
    }

    public int getSize() {
        return size;
    }

    @Override
    public String toString() {
        return "Clothes: " + name + ", Price: " + price + "€, Size: " + size;
    }
}
