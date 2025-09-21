import javax.swing.*;
import java.awt.*;

public class AppliVisage {
    public static void main(String[] args) {
        JFrame fenetre = new JFrame("Animation de Visages");
        fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        fenetre.setSize(512, 512);
        
        Dessin zoneDessin = new Dessin();
        fenetre.add(zoneDessin);
        
        fenetre.setVisible(true);
        
        VisageRond visage1 = new VisageRond(50, 50);
        VisageRond visage2 = new VisageRond(200, 200);
        
        zoneDessin.ajouterVisage(visage1);
        zoneDessin.ajouterVisage(visage2);
        
        while (true) {
            zoneDessin.deplacerVisages();
            
            zoneDessin.repaint();
            
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
        }
    }
}