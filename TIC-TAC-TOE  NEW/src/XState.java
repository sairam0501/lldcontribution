public class XState implements GameState {
    public void next(GameContext gameContext,Player player,boolean hasWon){
                 if(hasWon){
                   gameContext.setGameState(player.getSymbol()==Symbols.X ? new XWonState():new OWonState() );
                 }
                 else{
                     gameContext.setGameState(new OState());
                 }

    }
    public boolean isGameOver(){
        return false;
    }
}
