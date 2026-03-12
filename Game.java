public class Game {
    Deck deck= new Deck();
   public Player player[];

    Game(int numOfPlayers) {
        player = new Player[numOfPlayers];//---> but we can also use constructor to pass number of players and then another constructor to which will be taking name as parameters

        player[0]= new Player("Shahid");
    }



    Game(String names[]) {
        player = new Player[names.length];
        for (int i = 0; i < names.length; i++) {
            player[i] = new Player(names[i]);
        }
    }

    public String toString() {
        StringBuilder playersDetails = new StringBuilder();
        for (int i = 0; i < player.length; i++) {
            playersDetails.append(player[i]).append("\n");
        }
        return playersDetails.toString();
    }
}

