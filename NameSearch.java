import java.util.List;

public class NameSearch implements Search {

    @Override
    public void search(List<Product> products, String keyword) {

        System.out.println("Searching by Product Name:");

        for(Product p : products) {

            if(p.getName().equalsIgnoreCase(keyword)) {
                System.out.println("Found: " + p.getName()
                        + " (" + p.getCategory() + ")");
            }
        }
    }
}