package Java_196_hours_main_subject.KT5;

import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;



public class ReflectionDeSerializer {

    static DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy");
    static DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HH:mm:ss");
    static DateTimeFormatter dateTimeFormatter = DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public static Object deserialize(String serializedData, String className) throws Exception {
        Class<?> target_class = Class.forName(className);
        Object obj = target_class.getConstructor().newInstance();

        for(String row : serializedData.split("\n")){
            String [] parts = row.split("=");
            String left_hand_part = parts[0].replace("'","");
            String right_hand_part = parts[1].replace("'","");

            Field field = target_class.getDeclaredField(left_hand_part);
            field.setAccessible(true);
            Class<?> fieldType = field.getType();
            Object value = valuesParser(fieldType,right_hand_part);
            field.set(obj,value);
        }
        return obj;
    }

    public static Object valuesParser(Class<?> target_type, String target_value){
        if(target_value == null){
            System.out.println("Значения нет");
        } else if (target_type == String.class) {
            return  target_value;
        } else if (target_type == int.class) {
            return Integer.valueOf(target_value);
        } else if (target_type == LocalDate.class) {
            return LocalDate.parse(target_value,dateFormatter);
        } else if (target_type == LocalTime.class) {
            return LocalDate.parse(target_value,timeFormatter);
        } else if (target_type == LocalDateTime.class) {
            return  LocalDateTime.parse(target_value,dateTimeFormatter);
        }
        return null;
    }
}