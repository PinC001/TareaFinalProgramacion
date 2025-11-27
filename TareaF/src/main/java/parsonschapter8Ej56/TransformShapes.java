package parsonschapter8Ej56;
import java.awt.Color;
import java.awt.Graphics;
import java.awt.Point;
import javax.swing.JFrame;

public class TransformShapes extends JFrame
{
    /**
	 * 
	 */
	private static final long serialVersionUID = -8666496373789121923L;

	public void paint(Graphics g)
    {
        super.paint(g);
        
        Drawable[] drawables = 
        {
            new Rectangle(new Point(50, 150), 25, 50),
            new Oval(new Point(100, 220), 50, 30),
            new RoundedRectangle(new Point(110, 160), 40, 60, 20),
            new RightAndledTriangle(new Point(180, 210), 100, 50)
        };
        
        for (int i = 0; i < drawables.length; i++)
        {
            g.setColor(Color.GRAY);
            Drawable d = drawables[i];

            g.setColor(Color.DARK_GRAY);
            d.draw(g);
            
            if(d instanceof Rotatable) {
            	((Rotatable) d).rotate(i);;;
            }
            g.setColor(Color.DARK_GRAY);
            d.draw(g);
        }
    }

    public static void main(String[] args)
    {
        TransformShapes frame = new TransformShapes();
        frame.setTitle("Shapes transformed");
        frame.setSize(400, 400);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setVisible(true);
    }
}