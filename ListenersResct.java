package action;
import aff.GamePanel;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import environnement.*;
import monframe.MyFrameSerpent;
import animal.*;
import java.util.logging.Level;
import java.util.logging.Logger;

public class ListenersResct implements ActionListener
{
    MyFrameSerpent form;
    Snake bibilava;

    public ListenersResct (MyFrameSerpent rect){
        this.form=rect;
    }

    public void actionPerformed(ActionEvent e){
        int x=form.getCoordX();
        int y=form.getCoordY();

        int x_food=form.getCoordX_food();
        int y_food=form.getCoordY_food();

        int x_maison=form.getCoordX_home();
        int y_maison=form.getCoordY_home();

        Rectangle terrain=new Rectangle(x , y ,400 , 400);
        Kaly k=new Kaly(new Rectangle(x_food + 100, y_food +150 , 10 , 10));
        Maison m=new Maison(new Rectangle(x_maison + 25, y_maison +50, 20 , 20));
        //bibilava=new Snake(new Point(3,1), new Point(2,1),new Point(1,1));
        bibilava = new Snake();
        try {
            GamePanel panel= new GamePanel(terrain, k, m , bibilava);
        } catch (InterruptedException ex) {
            Logger.getLogger(ListenersResct.class.getName()).log(Level.SEVERE, null, ex);
        }
        System.out.println("Aona eee");
    }

}