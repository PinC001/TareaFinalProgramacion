package parsonschapter7Ej1;

public class SnakesAndLadders {
	private GameBoard board;
	public SnakesAndLadders()
	{
	board = new GameBoard();
	}
	public void play() {
	    PlayerPiece redCounter = new PlayerPiece("Red");
	    PlayerPiece blueCounter = new PlayerPiece("Blue");
	    PlayerPiece greenCounter = new PlayerPiece("Green");

	    PlayerPiece[] players = { redCounter, blueCounter, greenCounter };

	    boolean winnerFound = false;

	    while (!winnerFound) {
	        for (PlayerPiece player : players) {
	            board.movePlayerPiece(player);

	            if (player.getCurrentPosition().getPosition() == GameBoard.MAX_SQUARES) {
	                System.out.println(player.getColor() + " counter finished first!");
	                winnerFound = true;
	                break;
	            }
	        }
	    }
	}
		public static void main(String[] args)
		{
		SnakesAndLadders myGame = new SnakesAndLadders();
		myGame.play();
		}
	}