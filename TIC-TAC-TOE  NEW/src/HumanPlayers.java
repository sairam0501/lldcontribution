import java.awt.desktop.SystemEventListener;
import java.util.Scanner;

public class HumanPlayers implements PlayerStrategy{

    private Scanner scanner;
    private String playerName;

    public HumanPlayers(String playerName){
          this.playerName=playerName;
    }
    @Override
    public Position makeMove(Board board) {

          while(true){
              System.out.println("Please enter the row and column");
              scanner=new Scanner(System.in);
              int x=scanner.nextInt();
              int y=scanner.nextInt();

              Position pos=new Position(x,y);
              if(board.isValidMove(pos)){
                 return pos;
              }
              else{
                  System.out.println("Invalid move please try again...");
              }
          }

    }
}
