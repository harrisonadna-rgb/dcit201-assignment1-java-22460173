// Name: Addae Harrison Nartey
// Student ID: 22460173
// Question 4: Abstraction (NotificationTest)

import java.util.Locale;

public class NotificationTest {
    public static void main(String[] args) {
        NotificationService service = new NotificationService();

        service.add(new SmsNotification("0241234567", "Exam timetable is ready."));
        service.add(new EmailNotification("ama@st.ug.edu.gh", "Your fee statement is attached to this email."));
        service.add(new PushNotification("tok_abc123xyz789", "New notice on the faculty app."));
        service.add(new SmsNotification("0201112233", "Reminder: lectures resume on Monday. ".repeat(6)));  // long SMS
        service.add(new SmsNotification("12345", "This SMS has a bad number."));                          // invalid
        service.add(new EmailNotification("kofi.at.example.com", "Welcome to the department."));          // invalid
        service.add(new PushNotification("device_99", "Bad token."));                                     // invalid

        System.out.println("=== SENDING ===");
        double total = service.sendAll();
        System.out.printf(Locale.US, "Total cost: GHS %.2f%n", total);

        System.out.println();
        System.out.println("=== SCHEDULING ===");
        service.scheduleAll("2026-12-28 08:00");
    }
}