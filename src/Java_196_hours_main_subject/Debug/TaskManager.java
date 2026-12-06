package Java_196_hours_main_subject.Debug;
import java.io.*;
import java.nio.charset.StandardCharsets;
import java.util.LinkedList;
import java.util.List;

public class TaskManager {
    private List<Task> list_of_all_tasks = new LinkedList<>();


    public void addTask(Task task_to_add){
        list_of_all_tasks.add(task_to_add);
    }

    public boolean deleteTask(Task task_to_add){
        return list_of_all_tasks.remove(task_to_add);
    }

    public void changeTaskStatus(Task task_target, Task_Statuses desired_status){
        for (Task curr_task : list_of_all_tasks){
            if (curr_task.equals(task_target)){
                curr_task.setTaskStatus(desired_status);
            }
        }
    }

    public String readTasks() throws FileNotFoundException {
        StringBuilder fileContent = new StringBuilder();
        try(FileInputStream reader = new FileInputStream("taskLogs.txt")){
            int valueFromFile;
            while((valueFromFile = reader.read()) != -1){
                fileContent.append((char) valueFromFile);
            }
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return fileContent.toString();
    }

    public void saveTasks() throws IOException {
        StringBuilder fileContent = new StringBuilder();

        try(FileOutputStream writer = new FileOutputStream("taskLogs",false)) {
            for (Task task : list_of_all_tasks){
                fileContent.append(task.toString());
            }
            writer.write(fileContent.toString().getBytes(StandardCharsets.UTF_8));
        }
    }

    public void loadTasks() throws IOException {
        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(new FileInputStream("taskLogs"), StandardCharsets.UTF_8))) {
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }
    }

}
