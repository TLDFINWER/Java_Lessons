package Abstract.Figure;

public class Circle extends Figure{
    private int raidous;
    private int pi = 3;

    public Circle(int x, int y, int raidous) {
        super(x, y);
        this.raidous = raidous;
    }

    public int getPerimeter() {
        return (2 * pi * raidous);
    }

    public int getArea() {
        return (pi * raidous * raidous);
    }


}
