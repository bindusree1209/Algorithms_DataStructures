import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        List<Product> products = new ArrayList<>();

        products.add(new Product("Laptop", "Electronics"));
        products.add(new Product("Mobile", "Electronics"));
        products.add(new Product("Shoes", "Fashion"));
        products.add(new Product("Tshirt", "Fashion"));

        Search search1 = SearchFactory.getSearch("name");
        search1.search(products, "Laptop");

        System.out.println();

        Search search2 = SearchFactory.getSearch("category");
        search2.search(products, "Fashion");
    }
}