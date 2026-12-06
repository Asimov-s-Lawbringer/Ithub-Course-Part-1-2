package Java_196_hours_main_subject.KT5;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.lang.reflect.Field;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;

public class ReflectionSerializer {
    public static String serialize(Object obj) throws IllegalAccessException {
        StringBuilder concatString = new StringBuilder();

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
        DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        Class<?> subclass = obj.getClass();
        Field[] subclasses_fields = subclass.getDeclaredFields();
        for (Field current_field : subclasses_fields){
            concatString.append("'");
            String name_of_field = current_field.getName();
            concatString.append(name_of_field).append("'='");

            current_field.setAccessible(true);
            Object rawValue = current_field.get(obj);
            String value_of_the_field;
            Class<?> type_of_curr_field = current_field.getType();

            if (rawValue == null){
                concatString.append("null'");
            } else if (type_of_curr_field == LocalDate.class) {
                concatString.append(((LocalDate) rawValue).format(dateFormatter)).append("'");
            } else if (type_of_curr_field == LocalTime.class) {
                concatString.append(((LocalTime) rawValue).format(timeFormatter)).append("'");
            } else if (type_of_curr_field == LocalDateTime.class) {
                concatString.append(((LocalDateTime) rawValue).format(dateTimeFormatter)).append("'");
            } else {
                concatString.append(rawValue.toString()).append("'");
            }
            concatString.append("\n");
        }
        System.out.println(concatString);
        return concatString.toString();
    }
    public static void printDocument(String target) throws IOException {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter("Serialize_Logs.txt",true))){
            writer.write(target);
        } catch (IOException e){
            System.out.println("У нас тут " + e + ", Босс...");
        }

    }
}
