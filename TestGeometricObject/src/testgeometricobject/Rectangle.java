/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package testgeometricobject;

/**
 *
 * @author 295516
 */
public class Rectangle extends GeometricObject {
    
    //instance variables
    private double width;
    private double height;

    public Rectangle() {
    }
    
    public Rectangle(double width, double height) {
        this.width = width;
        this.height = height;
    }

    public Rectangle(double width, double height, String color, boolean filled) {
        super(color, filled);
        this.width = width;
        this.height = height;
    }

    //set width
    public void setWidth(double width) {
        this.width = width;
    }

    //set height
    public void setHeight(double height) {
        this.height = height;
    }

    //retrun width
    public double getWidth() {
        return width;
    }

    //return height
    public double getHeight() {
        return height;
    }
    
    public double getArea() {
        double area = height * width;
        return area;
    }
    
    public double getPerimeter() {
        return height * 2 + width * 2;
    }

    @Override
    public String toString() {
        String newToString = super.toString();
        newToString = newToString + " and width/height of " + getWidth() + "/" + getHeight();
        return newToString;
    }
    
    
    
}
