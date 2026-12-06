package Java_196_hours_main_subject.ArrayLists;

import java.util.ArrayList;

public class Student {
    private String name;
    private int age;
    private ArrayList<Discipline> list_of_Disciplines= new ArrayList<Discipline>() ;

    public Student(String name, int age, ArrayList<Discipline> list_of_Disciplines) {
        this.name = name;
        this.age = age;
        this.list_of_Disciplines = list_of_Disciplines;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public ArrayList<Discipline> getList_of_Disciplines() {
        return list_of_Disciplines;
    }

    public void setList_of_Disciplines(ArrayList<Discipline> list_of_Disciplines) {
        this.list_of_Disciplines = list_of_Disciplines;
    }

    public void addDiscipline(Discipline new_discipline){
        list_of_Disciplines.add(new_discipline);
    }
}
