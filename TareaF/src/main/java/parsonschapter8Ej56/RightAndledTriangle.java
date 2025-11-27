package parsonschapter8Ej56;

import java.awt.Graphics;
import java.awt.Point;

public class RightAndledTriangle extends TwoDimensionalShape implements Transformable, Drawable 
{
    public RightAndledTriangle(Point location,
                               int dimension1, int dimension2)
    {
        super(location, dimension1, dimension2);
    }
    
    @Override
    public double getArea()
    {
        return (this.getDimensions()[0] * this.getDimensions()[1] / 2.0);
    }

    @Override
    public void draw(Graphics g)
    {
        int xLocation = this.getLocation().x;
        int yLocation = this.getLocation().y;
        int[] xValues = 
            {xLocation, xLocation, xLocation + getWidth() };
        int[] yValues = 
            {yLocation, yLocation + getHeight(), yLocation + getHeight() };
        g.fillPolygon(xValues, yValues, 3);
    }

	@Override
	public void switchDimensions() {
		super.switchDimensions();
		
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