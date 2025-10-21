public interface GameState {

    public void next(GameContext gameContext, Player player, boolean hasWon);

    public boolean isGameOver();
}
