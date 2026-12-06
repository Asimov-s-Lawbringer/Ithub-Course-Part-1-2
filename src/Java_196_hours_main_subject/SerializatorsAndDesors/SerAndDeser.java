package Java_196_hours_main_subject.SerializatorsAndDesors;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class SerAndDeser implements Serializable {
    String nickname;
    int level;
    int health;
    int coins;

    List<String> inventory = new ArrayList<>();
    transient boolean online;


    public SerAndDeser(String nickname, int level, int health, int coins, List<String> inventory, boolean online) {
        this.nickname = nickname;
        this.level = level;
        this.health = health;
        this.coins = coins;
        this.inventory = inventory;
        this.online = online;
    }
}
