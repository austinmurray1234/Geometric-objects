/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package testgeometricobject;

/**
 *
 * @author 295516
 */
public class TestGeometricObject {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Circle myCircle = new Circle(1);
        String theString = myCircle.toString();
        String theColor = myCircle.getColor();
        double theRadius = myCircle.getRadius();
        double theArea = myCircle.getArea();
        double theDiameter = myCircle.getDiameter();
        
        System.out.println("A myCircle " + theString);
        System.out.println("The color is " + theColor);
        System.out.println("The raidus is " + theRadius);
        System.out.println("The area is " + theArea);
        System.out.println("The diameter is " + theDiameter);
        
        System.out.println();
        Rectangle myRectangle = new Rectangle(2,3);
        System.out.println("rectangle area is: " + myRectangle.getArea());
        System.out.println(myRectangle.toString());
    }
}
