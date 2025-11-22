package environnement;

import java.awt.Rectangle;

public class Kaly{
    Rectangle efajoro;
    public Kaly (Rectangle rectangle){
        this.efajoro=rectangle;
    }
   
    /*public JTextField getText_x ()
    {
        int x= (int) this.efajoro.getX();
        return x;
    }*/

    public Rectangle getEfajoro() {
        return efajoro;
    }

    public void setEfajoro(Rectangle efajoro) {
        this.efajoro = efajoro;
    }
}