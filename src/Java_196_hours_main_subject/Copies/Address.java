package Java_196_hours_main_subject.Copies;

public class Address implements Cloneable{
    int address;

    public Address(int address) {
        this.address = address;
    }

    @Override
    public Address clone() throws CloneNotSupportedException {
        return (Address) super.clone();
    }
}
