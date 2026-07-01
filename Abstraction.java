abstract class Shape {
    abstract double area(int r);
    void display() {
        System.out.println("This is a shape");
    }
}

class Circle extends Shape {
    double area(int r) {
        return 3.14*r*r;
    }
}


public class Abstraction {

    public static void main(String[] args) {
        Shape shape = new Circle();
       //shape.display();
        System.out.println("Area of the Circle:"+shape.area(5));
    }
}