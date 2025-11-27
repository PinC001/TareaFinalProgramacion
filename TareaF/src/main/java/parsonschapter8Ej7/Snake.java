package parsonschapter8Ej7;

class Snake extends Mover
{
	Snake(BoardSquare head, BoardSquare tail)
	{
		super(head, tail);
	}
	@Override
    public void showMessage() {
        System.out.print("Down the snake to " + getTargetSquare().getPosition() + "! ");
    }
}