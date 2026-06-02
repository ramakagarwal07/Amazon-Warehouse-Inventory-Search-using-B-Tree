import java.util.*;

class Product {
    String warehouseId;
    int quantity;

    Product(String warehouseId, int quantity) {
        this.warehouseId = warehouseId;
        this.quantity = quantity;
    }

    @Override
    public String toString() {
        return "(" + warehouseId + ", " + quantity + ")";
    }
}

public class AmazonInventoryBPlusTree {

    // Using TreeMap to simulate sorted B+ Tree leaf storage
    TreeMap<Integer, List<Product>> inventory = new TreeMap<>();

    void insert(String warehouseId, int quantity) {
        inventory.putIfAbsent(quantity, new ArrayList<>());
        inventory.get(quantity).add(new Product(warehouseId, quantity));
    }

    void rangeSearch(int minQty, int maxQty) {
        System.out.println("Records between " + minQty + " and " + maxQty + ":");

        NavigableMap<Integer, List<Product>> range =
                inventory.subMap(minQty, true, maxQty, true);

        for (List<Product> products : range.values()) {
            for (Product p : products) {
                System.out.println(p);
            }
        }
    }

    public static void main(String[] args) {

        AmazonInventoryBPlusTree tree = new AmazonInventoryBPlusTree();

        // Inventory records from case study
        tree.insert("W1", 100);
        tree.insert("W2", 250);
        tree.insert("W3", 80);
        tree.insert("W1", 180);
        tree.insert("W4", 300);
        tree.insert("W2", 150);
        tree.insert("W5", 220);
        tree.insert("W3", 120);
        tree.insert("W4", 270);
        tree.insert("W1", 350);

        tree.rangeSearch(100, 250);
    }
}