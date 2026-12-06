package Java_196_hours_main_subject.Copies;

import java.util.ArrayList;
import java.util.List;
import java.lang.Cloneable;

public class UserProfile implements Cloneable {
    String name;
    int age;
    Address address_obj;
    List<String> skills = new ArrayList<>();

    public UserProfile(String name, int age, Address address, List<String> skills) {
        this.name = name;
        this.age = age;
        this.address_obj = address;
        this.skills = skills;
    }

    @Override
    public UserProfile clone() {
        UserProfile cloned;
        try {
            cloned = (UserProfile) super.clone();
            cloned.address_obj = new Address(this.address_obj.address);
            cloned.skills = new ArrayList<>(this.skills);
        } catch (CloneNotSupportedException e) {
            throw new RuntimeException(e);
        }
        return cloned;
    }

    @Override
    public String toString() {
        return "UserProfile{" +
                "name='" + name + '\'' +
                ", age=" + age +
                ", address_obj=" + address_obj +
                ", skills=" + skills +
                '}';
    }
}
