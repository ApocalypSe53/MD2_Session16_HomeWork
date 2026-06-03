import java.time.LocalDate;
import java.util.Arrays;
import java.util.List;

public class Main {
    static void main(String[] args) {
        List<Order> orders = Arrays.asList(
                new Order(1, "Nguyen Van A", LocalDate.of(2025, 3, 10), LocalDate.of(2025, 3, 20)),
                new Order(2, "Tran Thi B", LocalDate.of(2025, 3, 12), LocalDate.of(2025, 3, 22)),
                new Order(3, "Le Van C", LocalDate.of(2026, 1, 5), LocalDate.of(2026, 1, 10)),
                new Order(4, "Pham Thi D", LocalDate.now(), null),
                new Order(5, "Hoang Van E", LocalDate.now(), LocalDate.now().plusDays(5))
        );

        LocalDate today = LocalDate.now();
    }
}