package com.foundjava.exercises83;

import java.awt.Graphics;
import java.awt.Point;

public class RightAndledTriangle extends TwoDimensionalShape implements Transformable 
{
    public RightAndledTriangle(Point location,
                               int dimension1, int dimension2)
    {
        super(location, dimension1, dimension2);
    }
    
    Transformable t = new RightAndledTriangle 
    		(new Point(180, 180), 100, 50);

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
}