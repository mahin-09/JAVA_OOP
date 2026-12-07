
class ProductFilter {

    enum Category {
        ELECTRONICS, FASHION
    }

    
    enum Brand {
        APPLE, NIKE
    }

    void filterProducts(Category category) {
        System.out.println("Searching by category: " + category);
    }

    
    void filterProducts(double minPrice, double maxPrice) {
        System.out.println("Searching by price range: $" 
                + minPrice + " - $" + maxPrice);
    }

    void filterProducts(Brand brand) {
        System.out.println("Searching by brand: " + brand);
    }

   
    void filterProducts(Category category, double minPrice, double maxPrice) {
        System.out.println("Searching by category and price range:");
        System.out.println("Category: " + category);
        System.out.println("Price: $" + minPrice + " - $" + maxPrice);
    }

    void filterProducts(Category category, double minPrice,
                        double maxPrice, Brand brand) {
        System.out.println("Searching by category, price range and brand:");
        System.out.println("Category: " + category);
        System.out.println("Price: $" + minPrice + " - $" + maxPrice);
        System.out.println("Brand: " + brand);
    }
}

public class prac4{

    public static void main(String[] args) {

        
        ProductFilter pf = new ProductFilter();
    
        pf.filterProducts(ProductFilter.Category.ELECTRONICS);

        System.out.println("--------------------");

        
        pf.filterProducts(100, 500);

        System.out.println("--------------------");

       
        pf.filterProducts(ProductFilter.Brand.APPLE);

        System.out.println("--------------------");

      
        pf.filterProducts(ProductFilter.Category.FASHION, 100, 500);

        System.out.println("--------------------");

        pf.filterProducts(ProductFilter.Category.ELECTRONICS,
                100, 500, ProductFilter.Brand.APPLE);
    }
}

