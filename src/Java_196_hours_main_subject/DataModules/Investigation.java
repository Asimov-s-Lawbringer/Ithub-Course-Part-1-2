package Java_196_hours_main_subject.DataModules;

import java.time.Duration;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class Investigation {
    private List<InvestigationEvent> events;

    public void addEvent(InvestigationEvent event_to_add){
        if (events == null){
            events = new ArrayList<>();
        }
        events.add(event_to_add);
    }

    public List<InvestigationEvent> getEventsForDate(LocalDate required_date){
        List<InvestigationEvent> temporary_list = new ArrayList<>();
        for (InvestigationEvent curr_event : events){
            if (curr_event.getDate().equals(required_date)){
                System.out.println(curr_event);
                temporary_list.add(curr_event);
            }
        }
        return temporary_list;
    }

    public Duration getInvestigationDuration(){
        LocalDateTime first_event = events.get(0).getTimestamp();
        LocalDateTime last_event = events.get(events.size() - 1).getTimestamp();

        return Duration.between(first_event,last_event);
    }

    public List<InvestigationEvent> getEventsBetween(LocalDate from,LocalDate to){
        List<InvestigationEvent> result = new ArrayList<>();

        for (InvestigationEvent currEvent : events){
            LocalDate date = currEvent.getDate();

            if (
                    (date.equals(from) || date.isAfter(from)) && (date.equals(to) || date.isBefore(to))
            ){
                result.add(currEvent);
            }
        }
        return result;
    }
}
