package animal;
import java.util.Vector;
import java.awt.Point;

public class Snake {
    public boolean isDead=false;
    static String[]opposites={"droite-gauche", "haut-bas"};
    int longueur = 3; // longueur initialisée à 3;
    String direction = "droite"; //direction  initialisée à droite
    Vector lsPoints;

    public Snake (Point x1,Point x2,Point x3){
        this.lsPoints=new Vector();
        this.lsPoints.add(x1);
        this.lsPoints.add(x2);
        this.lsPoints.add(x3);
        this.isDead = false;
    }
    
    public Snake(){
        this.lsPoints=new Vector();
        
        this.lsPoints.add(new Point(8,1));
        this.lsPoints.add(new Point(7,1));
        this.lsPoints.add(new Point(6,1));
        this.lsPoints.add(new Point(5,1));
        this.lsPoints.add(new Point(4,1));
        this.lsPoints.add(new Point(3,1));
        this.lsPoints.add(new Point(2,1));
        this.lsPoints.add(new Point(1,1));
        
        this.isDead = false;
    }

    public Vector getlsPoints (){
        return this.lsPoints;
    }
    
    public void virer(String newDirection){ //changer de direction
        for(String opp: Snake.opposites){
            if(opp.contains(newDirection) && !opp.contains(this.direction)){ // si les directions ne sont pas opposées
                this.direction = newDirection;
                System.out.println("changement de direction => "+this.direction);
            }
        }
    }
    
    public void avancer(){
        //on supprime du vecteur et récupère son dernier element pour le mettre en premier
        Point nouveauPrem =(Point) lsPoints.remove(lsPoints.size()-1);
        Point prem = (Point)lsPoints.get(0); // on récupère le premier élément (prem contient le pointeur du premier element)
        switch (this.direction) {
            case "droite":
                nouveauPrem.y = prem.y;
                nouveauPrem.x = prem.x+1;
                break;
            case "gauche":
                nouveauPrem.y = prem.y;
                nouveauPrem.x = prem.x-1;
                break;
            case "haut":
                nouveauPrem.x = prem.x;
                nouveauPrem.y = prem.y-1; // tsy manaraka logique le y fa miakatra lasa négatif moa ny midina lasa positif
                break;
            case "bas":
                nouveauPrem.x = prem.x;
                nouveauPrem.y= prem.y +1;
                break;
            default:
                break;
        }
        lsPoints.add(0, nouveauPrem); // ajout du nouvel element en première place
        //lsPoints.insertElementAt(nouveauPrem, 0); // ajout du nouvel element en premiere place
        this.print();
    }
    
    public void print(){ // juste pour afficher tous les points représentant le serpent
        System.out.println("---");
        Vector<Point> lsPoints = this.getlsPoints();
        for (int i = 0; i < lsPoints.size(); i++){
            Point p = lsPoints.get(i);
            System.out.println("("+p.x+","+p.y+")");
        }
    }
}