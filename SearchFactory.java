public class SearchFactory {

    public static Search getSearch(String type) {

        if(type.equalsIgnoreCase("name")) {
            return new NameSearch();
        }

        else if(type.equalsIgnoreCase("category")) {
            return new CategorySearch();
        }

        return null;
    }
}