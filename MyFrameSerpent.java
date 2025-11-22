package monframe; 
import action.ListenersResct;

import javax.swing.*;
//import javafx.scene.layout.Border;
import java.awt.*;
//import java.awt.event;
public class MyFrameSerpent extends JFrame 
{
    JPanel pa1;
    JPanel pa2;
    JPanel pa3;
    JPanel pa;
    JLabel titre1;
    JLabel titre2;
    JLabel titre3;
    JTextField x_field;
    JTextField y_field;
    JButton ok;
    JTextField x_nourriture;
    JTextField y_nourriture;
    JTextField x_maison;
    JTextField y_maison;
    public MyFrameSerpent()
    {
        super("Formulaire Terrain");

         //Config fenetre
         setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
         setSize(400, 400);
         setLocationRelativeTo(null);
         setLayout(new GridLayout(2 , 0));
        
        /*--------------------------------------------------------------------------------------------------------- */ 
        pa1=new JPanel();
        pa1.setLayout(new FlowLayout());
        pa1.setBackground(Color.GRAY);

        pa2=new JPanel();
        pa2.setLayout(new FlowLayout());
        pa2.setBackground(Color.GRAY);

        pa3=new JPanel();
        pa3.setLayout(new FlowLayout());
        pa3.setBackground(Color.GRAY);

        pa=new JPanel();
        pa.setLayout(new FlowLayout());
        pa.setBackground(Color.GRAY);

        /*-------------------------------------------------------------------------------------------------------- */
        titre1=new JLabel("Formulaire Terrain : ");
        JLabel label_x=new JLabel("Coordonnee de x :");
        x_field=new JTextField(5);
        JLabel label_y=new JLabel("Coordonnee de y : ");
        y_field=new JTextField(5);

        /*-------------------------------------------------------------------------------------------------------- */
        titre2=new JLabel("Formulaire Nourriture");
        JLabel food_x=new JLabel("Coordonnee x :");
        x_nourriture=new JTextField(5);
        JLabel food_y=new JLabel("Coordonne y :");
        y_nourriture=new JTextField(5);
        /*-------------------------------------------------------------------------------------------------------- */
        titre3=new JLabel("Formulaire Maison");
        JLabel home_x=new JLabel("Coordonnee x :");
        x_maison=new JTextField(5);
        JLabel home_y=new JLabel("Coordonnee y :");
        y_maison=new JTextField(5);
        /*-------------------------------------------------------------------------------------------------------- */
        ok=new JButton("OK");
        //Atsofoka fenetre
        add(pa1);
        add(pa2);
        add(pa3);
        add(pa);

        //Atsofoka Panel
        pa1.add(titre1);
        pa1.add(new JLabel());
        pa1.add(label_x);
        pa1.add(x_field);
        pa1.add(label_y);
        pa1.add(y_field);
        
        /*------------------------------------------------------------------------------------------------------------- */
        pa2.add(titre2);
        pa2.add(new JLabel());
        pa2.add(food_x);
        pa2.add(x_nourriture);
        pa2.add(food_y);
        pa2.add(y_nourriture);
        /*-------------------------------------------------------------------------------------------------------------- */
        pa3.add(titre3);
        pa3.add(new JLabel());
        pa3.add(home_x);
        pa3.add(x_maison);
        pa3.add(home_y);
        pa3.add(y_maison);
        /*---------------------------------------------------------------------------------------------------------------- */
        pa.add(ok);
        
        setVisible(true);
    }

    public int getCoordX()
    {
        int x =Integer.parseInt(x_field.getText());
        return x;
    }

    public int getCoordY()
    {
        int y=Integer.parseInt(y_field.getText());  
        return y;     
    }

    public int getCoordX_food()
    {
        int x =Integer.parseInt(x_nourriture.getText());
        return x;
    }

    public int getCoordY_food()
    {
        int y=Integer.parseInt(y_nourriture.getText());  
        return y;     
    }

    public int getCoordX_home()
    {
        int x =Integer.parseInt(x_maison.getText());
        return x;
    }

    public int getCoordY_home()
    {
        int y=Integer.parseInt(y_maison.getText());  
        return y;     
    }

    public void setListenersRect(ListenersResct listener)
    {
        ok.addActionListener(listener);
    }
}
