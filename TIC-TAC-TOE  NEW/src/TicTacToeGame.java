public class TicTacToeGame implements  BoardGames{
      private Board board;  // Board as the variable
      private Player playerX; // player with x as the symbol
      private Player playerO; // player with o as symbol
      private Player curPlayer; // to know the current player
      private GameContext gameContext;   // to know the current state of the game

      public TicTacToeGame(int rows,int columns,PlayerStrategy xStrategy,PlayerStrategy oStrategy){

               board=new Board(rows,columns);
               playerX=new Player(Symbols.X,xStrategy); // created both the players with the same playerStrategy
               playerO=new Player(Symbols.O,oStrategy);
               gameContext=new GameContext();
               curPlayer=playerX;
      }

      public void playGame(){
              // start the game from here

               /*
                - This game with continue if all the positions are in winning state or is in draw state
                */

              do{
                  System.out.println("current player: "+curPlayer.getSymbol());
                  board.printBoard();
                  Position pos=curPlayer.makeMove(board);
                  board.placeMove(pos,curPlayer.getSymbol());
                  boolean hasWon=board.checkHasWon(curPlayer.symbol);
                  gameContext.next(curPlayer,hasWon); // find the next state
                  switchPlayer();
              }while(!gameContext.isGameOver());
              announceResult();

      }

      public void switchPlayer(){
             if(curPlayer==playerX) curPlayer=playerO;
             else curPlayer=playerX;
      }

      public void announceResult(){
            GameState gameState= gameContext.getGameState();
           if(gameState instanceof XWonState){
                 System.out.println("X has won the game");
           }
           else if(gameState instanceof OWonState){
                 System.out.println("O has won the game");
           }
           else{
                System.out.println("It is a draw");
           }

      }


}
