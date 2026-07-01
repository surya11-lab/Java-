interface IShape {
    double area(int r);
    void display();
}

interface Drawable {
    void draw();
}

class ICircle implements IShape, Drawable {
    @Override
    public double area(int r) {
        return 3.14*r*r;
    }
    @Override
    public void display() {
        System.out.println("This is a circle");
    }
    @Override
    public void draw() {
        System.out.println("Drawn Cricle");
    }
}


public class InterfaceEx {

    public static void main(String[] args) {
        ICircle shape = new ICircle();
        shape.display();
        System.out.println("Area of the Circle:"+shape.area(5));
        shape.draw();
    }
}