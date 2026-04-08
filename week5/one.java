package week5;

abstract class Shape {
 abstract void calculateArea();
 abstract void calculatePerimeter();
}

class Quadrilateral extends Shape {
 int length=11;
int breadth=5;


 void calculateArea() {
     double area = length * breadth;
     System.out.println("Area: " + area);
 }


 void calculatePerimeter() {
     double perimeter = 2 * (length + breadth);
     System.out.println("Perimeter: " + perimeter);
 }
}

public class one {
 public static void main(String[] args) {
     Quadrilateral q = new Quadrilateral();
     q.calculateArea();
     q.calculatePerimeter ();
 }
}
