package Java_196_hours_main_subject.KT5;

import java.io.IOException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

public class Main {
    public static void main(String[] args) throws IllegalAccessException, IOException {
    Summit new_summit_1 = new Summit("Тестовое собрание","Описание тестового собрания",45, LocalDate.of(2026,9,1), LocalTime.of(5,20),LocalTime.of(7,20),LocalTime.of(8,20), LocalDateTime.of(2026,9,1,7,20,50));
    String our_logs = ReflectionSerializer.serialize(new_summit_1);
    ReflectionSerializer.printDocument(our_logs);
    FileReaderStandalone.readAny("Serialize_Logs.txt");
    }
}
