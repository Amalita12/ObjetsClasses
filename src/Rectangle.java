

public class Rectangle {
    double length;
    double width;
    public Rectangle(double length, double width){
        this.length= length;
        this.width= width;
    }
    public double calculateArea(){
        return length*width;
    }
    public void displayRectangle(){
        System.out.println("La longeur= "+length+", la largeur= "+width+", surface= "+calculateArea());
    }
}
