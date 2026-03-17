import java.util.ArrayList;
import java.util.Random;

public class Main {
    public static void main(String[] args) {
        int d = 0;
        Rectangle rectangle = new Rectangle(20,10);
        ArrayList<Point> n = rectangle.getAllPointsInARectangle();
        for (int i = 0; i < 50; i++) {
            ArrayList<Point> nN = generateRandomRectangle().getAllPointsInARectangle();
            if (hasCollision(n,nN)){
                d++;
            }
        }
        System.out.println(d);
    }

    public static boolean hasCollision(ArrayList<Point> n1, ArrayList<Point> n2){
        for (Point p1 : n1){
            for (Point p2 : n2){
                if (p1.getX() == p2.getX() && p1.getY() == p2.getY()){
                    return true;
                }
            }
        }
        return false;
    }

    public static Rectangle generateRandomRectangle(){
        Random random = new Random();
        int x = random.nextInt(51);
        int y = random.nextInt(51);
        int length = random.nextInt(41) + 10;
        int width = random.nextInt(6) + 5;
        return new Rectangle(length, width, x, y);
    }
}
