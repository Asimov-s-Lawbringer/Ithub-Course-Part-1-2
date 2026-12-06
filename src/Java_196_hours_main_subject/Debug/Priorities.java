package Java_196_hours_main_subject.Debug;

public enum Priorities {
    LOW(0),
    MID(1),
    HIGH(2);

    int value;

    Priorities(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }
}
