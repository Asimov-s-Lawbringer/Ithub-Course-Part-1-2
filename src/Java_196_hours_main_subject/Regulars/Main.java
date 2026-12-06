package Java_196_hours_main_subject.Regulars;

public class Main {
    public static void main(String[] args) {
        RegExpression newRegular = new RegExpression();
        String log_from_server = """ 
            [INFO] User 192.168.1.10 was eliminated.
            [ERROR] User 10.0.0.15 is not exist.
            [INFO] User 172.16.0.5 was eliminated.
            [ERROR] User 192.168.1.10 failed certificate attempt check.
            """;
        String users_emails = """ 
            marshall_admin@gmail.com ,
            natali_french_engi@gmail.com ,
            charlie_cutie222@gmail.com ,
            bob2@gmail.com
            """;
        newRegular.IPfinder(log_from_server);

        RegExpression newRegular_v2 = new RegExpression();
        newRegular_v2.GmailFinder(users_emails);
    }
}
