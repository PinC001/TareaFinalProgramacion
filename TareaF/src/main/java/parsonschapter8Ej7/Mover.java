package parsonschapter8Ej7;

public abstract class Mover {
	private BoardSquare targetSquare;
    public Mover(BoardSquare startSquare, BoardSquare targetSquare) {
        this.targetSquare = targetSquare;
        startSquare.addMover(this);
    }
    protected BoardSquare getTargetSquare() {
        return targetSquare;
    }
    public abstract void showMessage();
    public void movePlayerPiece(PlayerPiece counter) {
        showMessage();
        counter.setCurrentPosition(getTargetSquare());
    }
}

