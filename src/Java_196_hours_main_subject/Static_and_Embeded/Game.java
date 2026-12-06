package Java_196_hours_main_subject.Static_and_Embeded;

public class Game {
    private static String title;
    private String playerName;
    private float score;

    public Game(String title, String playerName, float score) {
        this.title = title;
        this.playerName = playerName;
        this.score = score;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getPlayerName() {
        return playerName;
    }

    public void setPlayerName(String playerName) {
        this.playerName = playerName;
    }

    public float getScore() {
        return score;
    }

    public void setScore(float score) {
        this.score = score;
    }

    static public class GameInfo {
        private String genre;
        private String developer;

        public GameInfo(String genre, String developer) {
            this.genre = genre;
            this.developer = developer;
        }

        public String getGenre() {
            return genre;
        }

        public void setGenre(String genre) {
            this.genre = genre;
        }

        public String getDeveloper() {
            return developer;
        }

        public void setDeveloper(String developer) {
            this.developer = developer;
        }

        public void showInfo(){
            System.out.println("Игра: " + title);
            System.out.println("Жанр: " + genre);
            System.out.println("Разработчик: " + developer);
        }
    }

    public class Player {
        int level_of_player;

        public void showPlayerInfo(){
            System.out.println("Игрок: " + playerName);
            System.out.println("Уровень: " + this.level_of_player);
            System.out.println("Очки: " + score);
        }
    }
    public void giveReward(String name,float add_score){

        class Reward {
            public String name_of_reward;
            public float bonus_score;

            public Reward(String name_of_reward, float bonus_score) {
                this.name_of_reward = name_of_reward;
                this.bonus_score = bonus_score;
            }

            public void showReward(){
                System.out.println("Награда: " + this.name_of_reward);
                System.out.println("Бонусные очки: " + this.bonus_score);
            }
        }
        Reward reward = new Reward(name,add_score);

    }

}
