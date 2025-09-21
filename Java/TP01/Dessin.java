import javax.swing.*;
import java.awt.*;
import java.util.ArrayList;


public class Dessin extends JPanel 
{
    private ArrayList<VisageRond> visages =new ArrayList<>();

    public void ajouterVisage(VisageRond visage)
    {
        visages.add(visage);

    }

    public void deplacerVisages()
    {
        for (VisageRond visage : visages)
        {
            visage.deplacer(getWidth(), getHeight());
        }
    }

    @Override
    protected void paintComponent(Graphics g)
    {
        super.paintComponent(g);
        g.setColor(Color.WHITE);
        g.fillRect(0,0, getWidth(),getHeight());

        for (VisageRond visage : visages)
        {
            visage.dessiner(g);
        }
    }

}