package Java_196_hours_main_subject.AnonClassesAndENUMs;

public class Main {
    public static void main(String[] args) {
        NotificationSender test_creation = SendCreator.CreateSender(MessageType.EMAIL);
        test_creation.send("риве");
    }
}
