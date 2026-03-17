import java.util.ArrayList;

public class Rectangle {
    private ArrayList<Point> coordinates = new ArrayList<>();
    private int length;
    private int width;
    private int xCorner;
    private int yCorner;

    public Rectangle(int length, int width, int xCorner, int yCorner){
        this.length = length;
        this.width = width;
        this.xCorner = xCorner;
        this.yCorner = yCorner;
    }

    public Rectangle(int length, int width){
        this.length = length;
        this.width = width;
        this.xCorner = 10;
        this.yCorner = 15;
    }
    public ArrayList<Point> getAllPointsInARectangle(){
        for (int x = xCorner; x < xCorner + length + 1; x++) {
            for (int y = yCorner - width ; y < yCorner + 1; y++) {
                coordinates.add(new Point(x,y));
            }
        }
        return coordinates;
    }

    public int getLength() {
        return length;
    }

    public int getWidth() {
        return width;
    }

    public int getxCorner() {
        return xCorner;
    }

    public int getyCorner() {
        return yCorner;
    }
}
