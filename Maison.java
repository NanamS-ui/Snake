package environnement;

import java.awt.Rectangle;

public class Maison{
    Rectangle efajoro;
    public Maison (Rectangle rectangle)
    {
        this.efajoro=rectangle;
    }

    public Rectangle getEfajoro() {
        return efajoro;
    }

    public void setEfajoro(Rectangle efajoro) {
        this.efajoro = efajoro;
    }
}