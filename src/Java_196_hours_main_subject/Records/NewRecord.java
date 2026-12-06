package Java_196_hours_main_subject.Records;

public record NewRecord(String label, Integer id) {
    public NewRecord {
        if (id < 0){
            throw new IllegalArgumentException("Неккоректный id!");
        }

        label = label.trim();
    }
}
