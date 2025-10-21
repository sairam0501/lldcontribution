public class OWonState implements GameState{
    public void next(GameContext gameContext,Player player,boolean hasWon){
          // no further state is possible.
    }
    public boolean isGameOver(){
        return true;
    }
}
