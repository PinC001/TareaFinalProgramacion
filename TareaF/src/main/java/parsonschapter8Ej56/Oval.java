package parsonschapter8Ej56;

import java.awt.Graphics;
import java.awt.Point;

public class Oval extends TwoDimensionalShape implements Drawable
{
    public Oval(Point location, int height, int width)
    {
        super(location, height, width);
    }

    @Override
    public double getArea()
    {
        return Math.PI * 0.25 * getHeight() * getWidth();
    }

    @Override
    public void draw(Graphics g)
    {
        g.fillOval(getLocation().x, getLocation().y,
                   getHeight(), getWidth());
    }

	@Override
	public void rotate90() {
		
	}

	@Override
	public void rotate180() {
		
	}

	@Override
	public void rotate(double degrees) {
		
	}
}