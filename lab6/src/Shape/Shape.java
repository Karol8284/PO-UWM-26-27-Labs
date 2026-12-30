package Shape;

public abstract class Shape {
    private  final String name;

    protected Shape(String name) {
        this.name = name;
    }

    public abstract double area();

    public void printInformaction(){

    }
    protected String getName() {
        return name;
    }

}
