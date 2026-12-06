package Java_196_hours_main_subject.SerializatorsAndDesors;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class Main {
    static void main() throws FileNotFoundException {
        List<String> test_pockets = new ArrayList(List.of("Beer level 3","Pillow level 1"));
        SerAndDeser player_Viktor = new SerAndDeser("Виктор",7,100,2567,test_pockets,true);

        try(ObjectOutputStream outStream = new ObjectOutputStream(new FileOutputStream("SavedPlayableCharacter.txt")))
        {
            outStream.writeObject(player_Viktor);
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        try(ObjectInputStream inStream = new ObjectInputStream(new FileInputStream("SavedPlayableCharacter.txt"))){
            Object probably_player = inStream.readObject();
            if (probably_player instanceof SerAndDeser){
                SerAndDeser definetely_player = (SerAndDeser) probably_player;
                System.out.println("Кто у нас здесь? Да это же: " + definetely_player.nickname + ", но онлайн ли он?- " + definetely_player.online);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        } catch (ClassNotFoundException e) {
            throw new RuntimeException(e);
        }
    }
}
