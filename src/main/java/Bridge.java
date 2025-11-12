public class Bridge {
    public static void main(String[] args) {
        System.out.println("\n~Комбинация фигур и цветов~");

        Shape redCircle = new Circle(new Red());
        redCircle.drow();

        Shape blueSquare = new Square(new Blue());
        blueSquare.drow();

        Shape greenCircle = new Circle(new Green());
        greenCircle.drow();
    }
}

interface Color{
    String apply(String shape);
}

class Red implements Color{
    @Override
    public String apply(String shape) {
        return "Красный "+ shape;
    }
}

class Blue implements Color{
    @Override
    public String apply(String shape) {
        return "Голубой " + shape;
    }
}

class Green implements Color{
    @Override
    public String apply(String shape) {
        return "Зеленый " + shape;
    }
}

abstract class Shape{
    protected Color color;

    public Shape(Color color) {
        this.color = color;
    }

    public abstract void drow();
}

class Circle extends Shape{
    public Circle(Color color){
        super(color);
    }

    @Override
    public void drow() {
        System.out.println(color.apply("круг"));
    }
}

class Square extends Shape{
    public Square(Color color){
        super(color);
    }

    @Override
    public void drow() {
        System.out.println(color.apply("квадрат"));
    }
}









