package Java_196_hours_main_subject.Copies;

import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() {
    UserProfile user1 = new UserProfile("Victor",56,new Address(56), new ArrayList<String>(List.of("Кушать")));
    UserProfile user2 = user1.clone();
        System.out.println(user1);
        System.out.println(user2);
        user1.skills.add("Дышать");
        System.out.println(user1);
        System.out.println(user2);
    }
}
