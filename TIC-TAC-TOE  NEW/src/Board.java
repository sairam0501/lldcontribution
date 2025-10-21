public class Board {
    
    private int rows;
    private int colums;
    private Symbols[][] grid;
    
    public Board(int rows,int colums){
           this.rows=rows;
           this.colums=colums;
           grid=new Symbols[rows][colums];

           for(int i=0;i<rows;i++){
               for(int j=0;j<colums;j++){
                   grid[i][j]=Symbols.EMPTY;
               }
           }
    }

    public boolean isValidMove(Position pos){
        if(grid[pos.x][pos.y]==Symbols.EMPTY) return true;
        return false;
    }

    public void placeMove(Position pos,Symbols symbol){
             grid[pos.x][pos.y]=symbol;
    }

    public boolean checkHasWon(Symbols symbol){
             // Check whether all columns or rows or diagonals are of same symbol.
            if(symbol==Symbols.EMPTY) return false;

            for(int i=0;i<rows;i++){
                int ct=0;
                for(int j=0;j<colums;j++){
                     if(grid[i][j]==symbol) ct++;
                }
                if(ct==rows) return true;
            }

            for(int i=0;i<colums;i++){
                int ct=0;
                for(int j=0;j<rows;j++){
                    if(grid[i][j]==symbol)ct++;
                }
                if(ct==colums) return  true;
            }

            int ct1=0,ct2=0;
            for(int i=0;i<rows;i++){
                 if(grid[i][i]==symbol) ct1++;
                 if(grid[i][rows-i-1]==symbol) ct2++;
            }

            if(ct1==rows || ct2==rows) return true;

            return false;
    }

    public void printBoard(){
          for(int i=0;i<rows;i++){
              for(int j=0;j<colums;j++){
                  if(Symbols.X==grid[i][j]) {
                      System.out.print("X ");
                  }
                  else if (Symbols.O==grid[i][j]){
                      System.out.print("O");
                  }
                  else{
                       System.out.print(".");
                  }
              }
              System.out.println();
          }
    }




}
