package JavaProgrammingCourse.chapter14;
/*
 * COIN TOSS GAME
 * Fields called name and guess
 * encapsulation
 * a constructor which accepts name
 */

public class Player {

    private static String playerName;
    private static String playerGuess;

    public static String getPlayerName() {
        return playerName;
    }

    public static void setPlayerName(String playerName) {
        Player.playerName = playerName;
    }

    public static String getPlayerGuess() {
        return playerGuess;
    }

    public static void setPlayerGuess(String playerGuess) {
        Player.playerGuess = playerGuess;
    }

    public Player(String name){
        setPlayerName(name);
    }
}
