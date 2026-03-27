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
    }
    
}
