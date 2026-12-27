// Name: Erica | Student ID: 22475184 | Question 4: Abstraction

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        String longSms = "A".repeat(185); // > 160 chars -> 2 segments (GHS 0.10)

        service.add(new SmsNotification("0241234567", "Lab starts at 9:00 AM."));
        service.add(new SmsNotification("0559876543", longSms));
        service.add(new EmailNotification("erica@ug.edu.gh", "Timetable update attached."));
        service.add(new PushNotification("tok_98a7b6c5d4e3", "New announcement posted."));
        service.add(new EmailNotification("invalid-email", "Should fail validation."));

        double totalCost = service.sendAll();
        System.out.printf("%nTotal Cost: GHS %.2f%n%n", totalCost);

        service.scheduleAll("2026-12-28 08:00");
    }
}