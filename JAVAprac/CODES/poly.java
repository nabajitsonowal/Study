class shape{
    void area(){
        System.out.println("Area is:");
    }
    void perimeter(){
        System.out.println("Perimeter is:");
    }
}
class Circle extends shape{
    float r= 8;
    void area(){
        double area = (3.14)*(Math.pow(r,2));
        System.out.println(area);

    }
    void perimeter(){
        double perimeter = 2*(3.14)*r;
        System.out.println(perimeter);   
         }
}
class Rectangle extends shape{
    float length=6;
    float breadth=8;
    void area(){
        double area = length*breadth;
        System.out.println(area);  
    }
    void perimeter(){
        double perimeter= 2*(length + breadth);
        System.out.println(perimeter);

    }
}
class Triangle extends shape{
    float h=5;
    float b=7;
    void area(){
        double area = (0.5)*b*h;
        System.out.println(area);

    }
void perimeter(){
    double perimeter = 3*b;
    System.out.println(perimeter);
    }
}
public class poly{
    public static void main(String[] args){
      shape circle = new Circle(); 
      shape rectangle = new Rectangle();
      shape triangle = new Triangle();
      circle.area();
      circle.perimeter();
      rectangle.area();
      rectangle.perimeter();
      triangle.area();
      triangle.perimeter();



    }
}
