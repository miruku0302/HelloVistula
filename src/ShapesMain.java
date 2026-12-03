public class ShapesMain {

    public static void main(String[] args) {
        for (Shape shape : Shape.values()) {
            System.out.println("Shape: " + shape.name() + ", Ordinal value: " + shape.ordinal());
        }
    }
}
