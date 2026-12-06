package Java_196_hours_main_subject.Regulars;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegExpression {
    public void IPfinder(String text){
        Pattern pattern = Pattern.compile("(\\d{1,3}\\.\\d{1,3}\\.\\d{1,3}\\.\\d{1,3})");
        Matcher matcher = pattern.matcher(text);
        System.out.println("==========================");
        while (matcher.find()) {
            System.out.println("Запись: " + matcher.group());
        }
        System.out.println("==========================");
    }

    public void GmailFinder(String text){
        Pattern pattern = Pattern.compile("(\\w+\\.?\\w+\\@{1}\\w+\\.{1}\\w+)");
        Matcher matcher = pattern.matcher(text);
        System.out.println("==========================");
        while (matcher.find()) {
            System.out.println("Запись: " + matcher.group());
        }
        System.out.println("==========================");
        System.out.println("                          ");
    }

}
