package aff;
//import animal.Snake;

import action.ListenersResct;
import monframe.MyFrameSerpent;

public class Affichage {

    public static void main(String[] aa) throws Exception {
        /*Point one= new Point (4,2);
        Point two= new Point (4,3);
        Point three = new Point (4,4);

        Snake snake_test = new Snake (one,two,three);
        snake_test.miodina_gauche_verticale();
        for (int i=0;i<3;i++)
        {
            System.out.println(""+snake_test.getlsPoints().get(i));
        }
         */
        //new MyFrameSerpent();
        
        MyFrameSerpent accueil= new MyFrameSerpent();
        ListenersResct listener=new ListenersResct(accueil);
        accueil.setListenersRect(listener);
        
        
        /*
        Snake s = new Snake();
        System.out.println("init");
        s.print();
        System.out.println("avance");
        s.avancer();
        s.print();
        */
        
    }
}
