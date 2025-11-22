package action;

import aff.GamePanel;
import java.awt.event.KeyEvent;
import java.awt.event.KeyListener;
import javax.swing.JPanel;

public class ClavierListener implements KeyListener{
    GamePanel gpan;
    
    public ClavierListener(JPanel pan){
    }
    public ClavierListener(GamePanel pan){
        gpan=pan;
    }
    
    public void keyTyped(KeyEvent e) { // ny atao ref manitsaka touche iray
        System.out.println("typed - appui sur une touche");
    }

    public void keyPressed(KeyEvent e) { // tsy haiko le différence amle typed, mila midoc
        System.out.println("pressed - appui sur une touche");
    }

    public void keyReleased(KeyEvent e) { // ny atao ref relâchée le touche 
        System.out.println("released - la touche est relâchée");
        System.out.println("code touche = "+ e.getKeyCode()+" char touche = "+e.getKeyChar());
        String direction ="";
        switch(e.getKeyCode()){ // ovao arakze tinlah le touches
            case 37: //touche <-
                direction="gauche";
                break;
            case 38: // touche flèche haut
                direction="haut";
                break;
            case 39: // ->
                direction="droite";
                break;
            case 40: // flèche bas
                direction="bas";
                break;
        }
        System.out.println("Nouvelle direction= "+direction);
        this.gpan.getBibilava().virer(direction);
    }
    
}
