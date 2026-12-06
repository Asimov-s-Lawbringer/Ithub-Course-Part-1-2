package Java_196_hours_main_subject.KT5;
import java.nio.file.Files;
import java.nio.file.Path;
import java.io.IOException;



public class FileReaderStandalone {
    public static String readAny(String target_path){
        String content_to_return = "";
        try {
            content_to_return = Files.readString(Path.of(target_path));
        } catch (IOException ignored) {

        }
        return content_to_return;
    }


}
