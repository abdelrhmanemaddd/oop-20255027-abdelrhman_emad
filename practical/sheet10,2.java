/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication87;

/**
 *
 * @author STUDENT
 */
abstract class shape {
    private String color;

    public shape(String color) {
        this.color = color;
    }

    public String getColor() {
        return color;
    }

    public abstract double calculateArea();

    public void displayInfo() {
        System.out.printf("Color: %s | Area: %.2f%n", color, calculateArea());
    }
}
/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication87;

/**
 *
 * @author STUDENT
 */
 class Circle extends shape {

  private double radius;

    public Circle(String color, double radius) {
        super(color);
        this.radius = radius;
    }

    @Override
    public double calculateArea() {
        return Math.PI * radius * radius;
    }
}
    

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication87;

/**
 *
 * @author STUDENT
 */
class rectangle extends shape {
    private double width;
    private double height;

    public rectangle(String color, double width, double height) {
        super(color);
        this.width = width;
        this.height = height;
    }

    @Override
    public double calculateArea() {
        return width * height;
    }
}

/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

package javaapplication87;

/**
 *
 * @author STUDENT
 */
public class graphicsapp {
    public static void main(String[] args) {
   
        shape[] shapes = new shape[2];
        shapes[0] = new Circle("Red", 5.0);
        shapes[1] = new rectangle("Blue", 4.0, 6.0);

        for (shape shape : shapes) {
            shape.displayInfo();
        }

    }
}

