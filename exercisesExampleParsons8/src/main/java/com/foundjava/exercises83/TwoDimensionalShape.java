package com.foundjava.exercises83;
import java.awt.Point;

public abstract class TwoDimensionalShape extends Shape implements Transformable
{
    public TwoDimensionalShape(Point location,
                               int dimension1, int dimension2)
    {
        super(location);
        int[] tempArray = {dimension1, dimension2};
        setDimensions(tempArray);
    }

    public int getHeight()
    {
        return dimensions[0];
    }

    public int getWidth()
    {
        return dimensions[1];
    }

    @Override
    public void setDimensions(int[] dim)
    {
        if (dim.length == 2) {
            super.setDimensions(dim);
        }
    }
    public void switchDimensions() {
    	int temp = dimensions[0];
    	dimensions[0] = dimensions[1];
    	dimensions [1]= temp;
    }
    
    public void resizeBy(double scaleFactor) {
    	int height = getHeight();
    	int width = getWidth();
    	setDimensions(new int[] {height *= scaleFactor,
    			width *= scaleFactor});
    	}
    }
  