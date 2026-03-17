import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        int d = 0;
        Rectangle rectangle = new Rectangle(20,10);
        ArrayList<Point> n = rectangle.getAllPointsInARectangle();
        System.out.println(n);
        for (int i = 0; i < 50; i++) {
            ArrayList<Point> nN = generateRandomRectangle().getAllPointsInARectangle();
            System.out.println(nN);
            if (hasCollision(n,nN)){
                d++;
            }
        }
        System.out.println(d);
    }
    public static boolean hasCollision(ArrayList n, ArrayList n2){
        HashSet<Point> h1 = new HashSet<>(n);
        for (Object element : n2){
            if (h1.equals(element)){
                return true;
            }
        }
        return false;
    }
    public static Rectangle generateRandomRectangle(){
        return new Rectangle((int) (Math.random() * 51),(int) (Math.random() * 51),(int) (Math.random() * 41 + 10),(int) (Math.random() * 6 + 5));
    }
}
