import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Message> history = new ArrayList<>();
        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        while (true) {
            System.out.println("Nhập tên người gửi (hoặc 'exit' để thoát):");
            String sender = scanner.nextLine().trim();

            if (sender.equalsIgnoreCase("exit")) {
                break;
            }

            System.out.println("Nhập nội dung tin nhắn:");
            String content = scanner.nextLine().trim();

            history.add(new Message(sender, content, LocalDateTime.now()));

            System.out.println("Nhập 'history' để xem lịch sử, hoặc 'filter' để lọc tin nhắn theo người gửi, hoặc 'date' để lọc theo ngày:");
            String action = scanner.nextLine().trim();

            if (action.equalsIgnoreCase("history")) {
                System.out.println("Lịch sử chat:");
                history.forEach(System.out::println);
            } else if (action.equalsIgnoreCase("filter")) {
                System.out.println("Nhập tên người gửi để lọc:");
                String filterName = scanner.nextLine().trim();
                System.out.println("Tin nhắn từ " + filterName + ":");
                history.stream()
                        .filter(m -> m.getSender().equalsIgnoreCase(filterName))
                        .forEach(System.out::println);
            } else if (action.equalsIgnoreCase("date")) {
                LocalDate filterDate = null;
                while (filterDate == null) {
                    System.out.println("Nhập ngày (dd/MM/yyyy):");
                    String dateStr = scanner.nextLine().trim();
                    try {
                        filterDate = LocalDate.parse(dateStr, dateFormatter);
                        System.out.println("Tin nhắn trong ngày " + dateStr + ":");

                        LocalDate finalFilterDate = filterDate;
                        history.stream()
                                .filter(m -> m.getTimestamp().toLocalDate().equals(finalFilterDate))
                                .forEach(System.out::println);
                    } catch (DateTimeParseException e) {
                        System.out.println("Sai định dạng ngày. Vui lòng nhập lại.");
                    }
                }
            }
        }

        scanner.close();
    }
}