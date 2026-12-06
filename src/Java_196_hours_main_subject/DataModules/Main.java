package Java_196_hours_main_subject.DataModules;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

public class Main {
    public static void main(String[] args) {
    Investigation investigation_engine = new Investigation();
    InvestigationEvent new_event1 = new InvestigationEvent("Дело о разбитой Кинеме", LocalDate.of(2026,9,20), LocalDateTime.of(2026,9,20,11,59,59,59));
    InvestigationEvent new_event2 = new InvestigationEvent("Дело в Танцах в Тряпье", LocalDate.of(2026,10,25), LocalDateTime.of(2026,10,25,17,29,30,59));
    investigation_engine.addEvent(new_event1);
    investigation_engine.addEvent(new_event2);
    System.out.println(investigation_engine.getInvestigationDuration());
    List<InvestigationEvent> listOfActions = investigation_engine.getEventsForDate( LocalDate.of(2026,9,20));
    for (InvestigationEvent event : listOfActions) { System.out.println(event); }

    }
}
