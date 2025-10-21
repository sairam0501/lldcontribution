public class GameContext {

       GameState gameState;

       public GameContext(){
             gameState=new XState(); // inital state of the game
       }

       public void setGameState(GameState gameState){
             this.gameState=gameState;
       }

       public void next(Player player,boolean hasWon){
               gameState.next(this,player,hasWon);
       }

      public GameState getGameState() {
        return gameState;
       }

       public boolean isGameOver(){
             return gameState.isGameOver();
       }
}
