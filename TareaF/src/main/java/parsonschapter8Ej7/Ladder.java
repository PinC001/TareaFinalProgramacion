package parsonschapter8Ej7;

class Ladder extends Mover 
{
	Ladder(BoardSquare top, BoardSquare foot)
{
		super(top, foot);
}
	public void showMessage() {
		System.out.println("Up to ladder to" + getTargetSquare().getPosition() + "! " );
	}
}