public class Main {

    public static void main(String[] args) {

          PlayerStrategy humanPlayer1=new HumanPlayers("Player-X");
          PlayerStrategy humanPlayer2=new HumanPlayers("Player-O");
          TicTacToeGame ticTacToeGame=new TicTacToeGame(3,3,humanPlayer1,humanPlayer2);
          ticTacToeGame.playGame();
    }

}