import strategies.WinningStrategy;

import java.util.List;

public class Game {
    private Board borad;
    private List<Player> players;
    private GameState gameState;
    private Player winner;
    private int nextPlayerIndex;
    private List<WinningStrategy> winningStrategies;
    private List<Move> moves;
}
