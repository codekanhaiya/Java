

public class rectangle {
    //properties(attributes)(instance variable)
    private double length;
    private double breadth;

    //behaviour(method)
    public void getArea(){
        System.out.println("Area = "+length*breadth);
    }
    public void getPerimeter(){
        System.out.println("Perimeter = "+2*(length+breadth));
    }

    // Getter And Setter
    public double getLength() {                        //getLength = something we can write
        return length;
    }
    public void setLength(double length) {             //setLength = something we can write
        this.length = length;
    }


    public double gtBreadth() {                         //getBreadth = something we can write
        return breadth;
    }

    public void setBreadth(double breadth) {            //setBreadth = something we can write
        this.breadth = breadth;
    }
}
