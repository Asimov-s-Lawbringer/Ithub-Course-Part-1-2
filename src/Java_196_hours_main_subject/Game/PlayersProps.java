package Java_196_hours_main_subject.Game;

public class PlayersProps {
    public String name;
    public int level;
    public int score;
    public byte lives;
    public boolean isVip;

    public boolean isTenLevel(){
        return this.level >= 10;
    }

    public static String whoIsMassive(PlayersProps Player_one, PlayersProps Player_second){
        if(Player_one.level > Player_second.level) {
            return Player_one.name + " " + "is better";
        } else if (Player_one.level < Player_second.level) {
            return Player_second.name + " " + "is better";
        }
        else {
            return Player_one.name + " " + "and" + " " + Player_second.name + " " + "are equal";
        }
    }
}
