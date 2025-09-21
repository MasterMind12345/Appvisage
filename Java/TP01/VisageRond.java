import java.awt.*;

public class VisageRond{
    private int x,y; 
    private int diametre = 60;
    private int dx=5, dy=5;

    public VisageRond(int x, int y)
    {
        this.x = x;
        this.y = y;
    }

    public void deplacer(int largeurZone, int hauteurZone)
    {
      x += dx;
      y += dy;

      if (x <= 0 || x+diametre >= largeurZone )
      {
        dx = -dx;
      }

     if (y <= 0 || y+diametre >= hauteurZone )
      {
        dy = -dy;
      }
    }

    public void dessiner(Graphics g)
    {
        g.setColor(Color.YELLOW);
        g.fillOval(x,y, diametre, diametre);

        g.setColor(Color.BLACK);
        g.fillOval(x+15, y+15, 10,10);
        g.fillOval(x+35, y+15, 10, 10);

        g.drawArc(x+15, y+30, 30, 20,0,-180);
    }

    public int getX(){ return x;}
    public int getY(){ return y;}
    public int getDiametre() {return diametre; }

}