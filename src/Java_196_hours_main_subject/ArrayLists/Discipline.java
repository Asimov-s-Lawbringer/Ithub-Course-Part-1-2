package Java_196_hours_main_subject.ArrayLists;
import java.util.ArrayList;
import java.util.List;

public class Discipline {
    private String label_of_the_Discipline;
    private ArrayList<Integer> list_of_rates = new ArrayList<>();

    public Discipline(ArrayList<Integer> list_of_rates, String label_of_the_Discipline) {
        this.list_of_rates = list_of_rates;
        this.label_of_the_Discipline = label_of_the_Discipline;
    }

    public String getLabel_of_the_Discipline() {
        return label_of_the_Discipline;
    }

    public void setLabel_of_the_Discipline(String label_of_the_Discipline) {
        this.label_of_the_Discipline = label_of_the_Discipline;
    }

    public ArrayList<Integer> getList_of_rates() {
        return list_of_rates;
    }

    public void setList_of_rates(ArrayList<Integer> list_of_rates) {
        this.list_of_rates = list_of_rates;
    }

    public void addRate(int rate){
        this.list_of_rates.add(rate);
    }

    @Override
    public String toString() {
        return "Discipline{" +
                "Название дисциплины: " + label_of_the_Discipline + '\'' +
                "Оценка: " + list_of_rates +
                '}';
    }
}
