package Java_196_hours_main_subject.Streams;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        int cha;
        int counter = 0;
        int counter_of_rows = 1;
        int word_counter = 0;

        try (FileReader notes_reader = new FileReader("Notes.txt")) {

            while ((cha = notes_reader.read()) != -1){
                counter++;
                System.out.println((char) cha);
                if ((char) cha == '\n'){
                    counter_of_rows++;
                    counter--;
                }

                if (Character.isWhitespace(cha)){
                    word_counter++;
                }
            }

            if (word_counter >= 1){
                word_counter +=1;
            }
            System.out.println("Всего символов: " + counter);
            System.out.println("Всего строчек: " + counter_of_rows);
            System.out.println("Всего словечек: " + word_counter);


        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try (FileWriter writer = new FileWriter("Scroll.txt", true)) { // true включает режим append
            writer.write("\nВсего символов: " + counter);
            writer.write("\nВсего строчек: " + counter_of_rows);
            writer.write("\nВсего словечек: " + word_counter);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
