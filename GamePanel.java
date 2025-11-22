package aff;

import action.ClavierListener;
import java.awt.Rectangle;
import animal.Snake;
import environnement.Kaly;
import environnement.Maison;
import java.awt.*;
import java.awt.Point;
import java.util.Vector;
import java.util.logging.Level;
import java.util.logging.Logger;
import javax.swing.*;

public class GamePanel extends JPanel {
    private JFrame fenetre;
    Rectangle terrain;
    Maison trano;
    Kaly food;
    Snake bibilava;

    public GamePanel(Rectangle rectangle, Kaly kefona, Maison home, Snake biby) throws InterruptedException {
        this.food = kefona;
        this.trano = home;
        this.bibilava = biby;
        this.terrain = rectangle;
        this.setFenetre();
    }
    
    public Snake getBibilava(){
        return this.bibilava;
    }
    
    public void setFenetre(){ // pour créer la fenetre qui va contenir ce panel
        this.fenetre = new JFrame("Game on!");
        this.fenetre.setSize(this.terrain.getSize());
        this.fenetre.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.fenetre.add(this);
        this.fenetre.setVisible(true);
        this.fenetre.addKeyListener(new ClavierListener(this)); // ny fenetre no asiana anle keyListener vao mety
    }

    public void paint(Graphics g) { // méthode redéfinissable pour afficher des formes sur le panel
        if(!this.bibilava.isDead){ // si le serpent est vivant
            g.setColor(Color.BLACK);
            g.fillRect(this.terrain.x, this.terrain.y, this.terrain.width, this.terrain.height);

            g.setColor(Color.WHITE);
            g.fillRect(food.getEfajoro().x, food.getEfajoro().y, food.getEfajoro().width, food.getEfajoro().height);

            g.setColor(Color.BLUE);
            g.fillRect(trano.getEfajoro().x, trano.getEfajoro().y, trano.getEfajoro().width, trano.getEfajoro().height);

            g.setColor(Color.RED);
            Vector<Point> lsPoints = bibilava.getlsPoints();
            for (int i = 0; i < lsPoints.size(); i++) {
                Point p = lsPoints.get(i);
                g.fillRect((int) p.getX(), (int) p.getY(), 10, 10); // dessiner un carré de 10x10 pixels pour chaque point du Snake
            }
            
            try {
                Thread.sleep(50);
            } catch (InterruptedException ex) {
                Logger.getLogger(GamePanel.class.getName()).log(Level.SEVERE, null, ex);
            }
            this.bibilava.avancer(); // le serpent avance en permanence selon la direction qu'on lui soummet
            repaint(); // on repaint pour réafficher les nouvelles choses
        }
    }
    /*
    boolean intersectSerpentKaly() {
        Point tete = (Point) bibilava.getlsPoints().get(0);
        Rectangle sakafo = food.efajoro;
        if (sakafo.contains(tete)) {
            return true;
        }
        return false;
    }

    void newFood_Place() {
        if (intersectSerpentKaly() == true) {
            int x = (int) (Math.random() * (this.terrain.getWidth() - food.efajoro.getWidth()));
            int y = (int) (Math.random() * (this.terrain.getHeight() - food.efajoro.getHeight()));
            Point positionvaovao = new Point(x, y);
            food.efajoro.setLocation(positionvaovao);
        }
    }

    void allongementSerpent() {
        if (intersectSerpentKaly() == true) {
            Point farany = (Point) bibilava.getlsPoints().lastElement();
            Point vaovao = new Point(farany);
            bibilava.getlsPoints().add(vaovao);
        }
    }
    */
}
