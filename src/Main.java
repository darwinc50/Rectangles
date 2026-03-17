public class Main {
    public static void main(String[] args) {
        Rectangle rectangle = new Rectangle(20,10);
        System.out.println(rectangle.getAllPointsInARectangle());
        for (int i = 0; i < 50; i++) {
            Rectangle a =new Rectangle((int) (Math.random() * 51),(int) (Math.random() * 51),(int) (Math.random() * 41 + 10),(int) (Math.random() * 6 + 5));
            System.out.println(a.getAllPointsInARectangle());
        }
    }
}
