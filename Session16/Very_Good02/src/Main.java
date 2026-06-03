import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class Main {
    public static void main(String[] args) {
        List<Product> products = new ArrayList<>();
        products.add(new Product("Sản phẩm A", 50.0));
        products.add(new Product("Sản phẩm B", 120.5));
        products.add(new Product("Sản phẩm C", 80.0));
        products.add(new Product("Sản phẩm D", 200.0));

        ProductProcessor processor = new ProductProcessorImpl();
        Predicate<Product> isExpensive = p -> p.getPrice() > 100;

        if (processor.hasExpensiveProduct(products)) {
            System.out.println("Các sản phẩm đắt tiền (> 100):");
            products.stream()
                    .filter(isExpensive)
                    .forEach(System.out::println);
        } else {
            System.out.println("Không có sản phẩm đắt tiền");
        }

        System.out.println("\nTổng giá trị sản phẩm: " + processor.calculateTotalValue(products));

        System.out.println("\nToàn bộ danh sách sản phẩm:");
        ProductProcessor.printProductList(products);
    }
}