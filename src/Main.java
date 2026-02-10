import java.util.ArrayList;
import java.util.List;

public class Main {

    public static void main(String[] args) {

        Rectangle rectangle = new Rectangle(2, 5);
        Circle circle = new Circle(3);
        Triangle triangle = new Triangle(4, 3);

        List<Shape> shapeList = new ArrayList<Shape>();
        shapeList.add(rectangle);
        shapeList.add(circle);
        shapeList.add(triangle);

        System.out.printf("The total area of all figures is %.2f",totalArea(shapeList));
    }

    static double totalArea(List<Shape> shapeList) {
        double sumArea = 0;

        for (Shape figure : shapeList) {
            sumArea += figure.getArea();
        }

        return sumArea;
    }
}
