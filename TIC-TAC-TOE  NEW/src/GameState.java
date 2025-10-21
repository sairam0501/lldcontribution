public interface GameState {
   // game state
    public void next(GameContext gameContext, Player player, boolean hasWon);

    public boolean isGameOver();

    // Merge

}
