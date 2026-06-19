import java.util.List;

public class CategorySearch implements Search {

    @Override
    public void search(List<Product> products, String keyword) {

        System.out.println("Searching by Category:");

        for(Product p : products) {

            if(p.getCategory().equalsIgnoreCase(keyword)) {
                System.out.println("Found: " + p.getName());
            }
        }
    }
}