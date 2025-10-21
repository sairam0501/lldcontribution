/*
  - Strategy Pattern
 */
public class Player {
    Symbols symbol;
    PlayerStrategy playerStrategy;

    public  Player(Symbols symbol,PlayerStrategy playerStrategy){
            this.symbol=symbol;
            this.playerStrategy=playerStrategy;
    }

    public Symbols getSymbol(){
          return symbol;
    }

    public Position makeMove(Board board){
           return playerStrategy.makeMove(board);
    }

}
