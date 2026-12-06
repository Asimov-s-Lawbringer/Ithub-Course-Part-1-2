package Java_196_hours_main_subject.Static_and_Embeded;

public class Main {

    public static void main(String[] args) {
        Game Minecraft = new Game("Minecraft","Pickle213",500);
        Game.GameInfo info = new Game.GameInfo("Sandbox","Mojang");
        info.showInfo();
        Game.Player player = Minecraft.new Player();
        player.showPlayerInfo();

    }
}
