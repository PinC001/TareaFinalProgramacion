package parsonschapter8Ej7;

class BoardSquare
{
	private Mover aMover = null;
	private int position;
	
	BoardSquare(int position) {
		setPosition(position);
	}

	int getPosition() {
		return position;
	}

	private void setPosition(int position) {
		this.position = position;
	}
	void addMover(Mover m) {
		aMover = m;
	}
	private boolean hasMover() {
		return aMover != null;
	}

	public void movePlayerPiece(PlayerPiece counter) {
		counter.setCurrentPosition(this);
		if (hasMover()) {
			aMover.movePlayerPiece(counter);
		}
	}
}
