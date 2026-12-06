package Java_196_hours_main_subject.ArrayLists;

import java.util.ArrayList;
import java.util.Collections;

public class College {
    private ArrayList<Student> list_of_Students= new ArrayList<>();

    public College(ArrayList<Student> list_of_Students) {
        this.list_of_Students = list_of_Students;
    }

    public ArrayList<Student> getList_of_Students() {
        return list_of_Students;
    }

    public void setList_of_Students(ArrayList<Student> list_of_Students) {
        this.list_of_Students = list_of_Students;
    }

    //добавить ученика
    public void addStudent(Student student_to_add){
        list_of_Students.add(student_to_add);
    }
    //добавить дисциплину ученику
    public void addSubjectToStudent(Student target_student,Discipline discipline_to_add){
        target_student.addDiscipline(discipline_to_add);
    }

    public void addGrade(int grade,Student student,Discipline discipline){
        if (student.getList_of_Disciplines().contains(discipline)){
            int indOf_discipline = student.getList_of_Disciplines().indexOf(discipline);
            Discipline target_Discipline = student.getList_of_Disciplines().get(indOf_discipline);
            target_Discipline.addRate(grade);
        }
    }

    public void printStudentsGrades(Student student){
        System.out.println(student.getList_of_Disciplines());
    }
          //Student
    public void findVeryGreatStudent(){
        double mid_grade = 0;
        int count = 0;
        double curr_student_mid_grade;
        ArrayList<Double> list_of_mid_grades = new ArrayList<>();
        for (Student student : this.list_of_Students){
            for (Discipline discipline : student.getList_of_Disciplines()){
                for (int grade : discipline.getList_of_rates()){
                    mid_grade += grade;
                    count++;
                }
                curr_student_mid_grade = mid_grade / count;
                list_of_mid_grades.add(curr_student_mid_grade);

            }
            Double max_mid_grade = Collections.max(list_of_mid_grades);
            //return student;
        }

    }
}
