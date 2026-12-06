package Java_196_hours_main_subject.DataModules;

import java.time.LocalDate;
import java.time.LocalDateTime;

public class InvestigationEvent {
    private String description;
    private LocalDate date;
    private LocalDateTime timestamp;

    public InvestigationEvent(String description, LocalDate date, LocalDateTime timestamp) {
        this.description = description;
        this.date = date;
        this.timestamp = timestamp;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public LocalDate getDate() {
        return date;
    }

    public void setDate(LocalDate date) {
        this.date = date;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }
    @Override
    public String toString() {
        return String.format("[%s] — %s", date, description);
    }
}
