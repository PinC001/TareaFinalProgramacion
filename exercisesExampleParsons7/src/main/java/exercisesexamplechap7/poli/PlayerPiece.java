package exercisesexamplechap7.poli;

class PlayerPiece {
	  private BoardSquare currentPosition;
	    private String color;

	    public PlayerPiece(BoardSquare startSquare, String color) {
	        this.currentPosition = startSquare;
	        this.color = color;
	    }

	    public PlayerPiece(String color) {
	        this.color = color;
	        this.currentPosition = new BoardSquare(GameBoard.START_SQUARE);
	    }

	    public BoardSquare getCurrentPosition() {
	        return currentPosition;
	    }
	    public void setCurrentPosition(BoardSquare startSquare) {
	        this.currentPosition = startSquare;
	    }

	    public String getColor() {
	        return color;
	    }

	    public void setColor(String color) {
	        this.color = color;
	    }

	    public void moveTo(BoardSquare boardSquare) {
	        boardSquare.movePlayerPiece(this);
	    }
	}