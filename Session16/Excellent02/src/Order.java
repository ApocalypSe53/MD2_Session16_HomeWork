import java.time.LocalDate;
import java.util.Optional;

public class Order {
    private int id;
    private String customerName ;
    private LocalDate createdDate;
    Optional<LocalDate> deliveryDate;

    public Order() {
    }

    public Order(int id, String customerName, LocalDate createdDate, Optional<LocalDate> deliveryDate) {
        this.id = id;
        this.customerName = customerName;
        this.createdDate = createdDate;
        this.deliveryDate = deliveryDate;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getCustomerName() {
        return customerName;
    }

    public void setCustomerName(String customerName) {
        this.customerName = customerName;
    }

    public LocalDate getcreatedDate() {
        return createdDate;
    }

    public void setcreatedDate(LocalDate createdDate) {
        this.createdDate = createdDate;
    }

    public Optional<LocalDate> getDeliveryDate() {
        return deliveryDate;
    }

    public void setDeliveryDate(Optional<LocalDate> deliveryDate) {
        this.deliveryDate = deliveryDate;
    }

    public String toDisplayString() {
        // Kiểm tra xem có ngày giao chưa, nếu có thì lấy ra, chưa có thì ghi "Chưa giao"
        String deliveryStr = deliveryDate.isPresent() ? deliveryDate.get().toString() : "Chưa giao";
        return String.format("%-2d | %-15s | %-10s | %-10s", id, customerName, createdDate, deliveryStr);
    }
}
