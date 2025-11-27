package parsonschapter8Ej56;

import java.awt.Graphics;
import java.awt.Point;

public class RoundedRectangle extends Rectangle implements Drawable
{
    private int cornerRadius;

    private int getCornerRadius()
    {
        return cornerRadius;
    }

    private void setCornerRadius(int cornerRadius)
    {
        this.cornerRadius = cornerRadius;
    }
    
    public RoundedRectangle(Point location, int width, 
                              int height, int cornerRadius)
    {
        super(location, height, width); 
        setCornerRadius(cornerRadius); 
    }

    @Override
    public double getArea()
    {
        double innerWidth = getWidth() - (getCornerRadius() * 2);
        double innerHeight = getHeight() - (getCornerRadius() * 2);
        double rectangleArea = innerWidth * innerHeight + 2 * innerWidth * getCornerRadius() + 2 * innerHeight * getCornerRadius();
        double circleArea = (Math.PI * Math.pow(this.getCornerRadius(), 2.0));
        return rectangleArea + circleArea;
    }

    @Override
    public void draw(Graphics g)
    {
        g.fillRoundRect(getLocation().x, getLocation().y, 
                        getWidth(), getHeight(), 
                        getCornerRadius(), getCornerRadius());
    }
}
