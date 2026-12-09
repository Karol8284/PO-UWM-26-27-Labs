public abstract class Shape {

    private String name = "";
    private double area = 0;

    public String getName(){
        return name;
    }
    public abstract double area();

    public  void printInformation(){
        System.out.println("");
    }
}
