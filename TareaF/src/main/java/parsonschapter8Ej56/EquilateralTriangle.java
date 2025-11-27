package parsonschapter8Ej56;

import java.awt.Graphics;
import java.awt.Point;

public class EquilateralTriangle extends OneDimensionalShape implements Drawable
{
    public EquilateralTriangle(Point location, int sideLength)
    {
        super(location, sideLength);
    }
    private int getAltitude()
    {
        double side = getDimension();
        return (int) (side * Math.sqrt(3.0) / 2.0);
    }

    @Override
    public double getArea()
    {
        double side = getDimension();
        return (Math.sqrt(3.0) / 4.0) * Math.pow(side, 2.0);
    }

    @Override
    public void draw(Graphics g)
    {
        int side = getDimension();
        int altitude = getAltitude();
        
        int xLocation = this.getLocation().x;
        int yLocation = this.getLocation().y;
        int x1 = xLocation + side / 2;
        int y1 = yLocation; 
        int x2 = xLocation;
        int y2 = yLocation + altitude;
        int x3 = xLocation + side;
        int y3 = yLocation + altitude;
        
        int[] xValues = {x1, x2, x3};
        int[] yValues = {y1, y2, y3};
        g.fillPolygon(xValues, yValues, 3);
    }
}