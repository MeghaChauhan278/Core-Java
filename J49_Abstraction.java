abstract class Z19_Shape {

    abstract double area();//abstract method
   
    void display(){//concrete method
        System.out.println("This is a shape");
    }
}

class Z20_Circle extends Z19_Shape {

    double radius;

    Z20_Circle(double radius){
        this.radius=radius;
    }
    @Override
    double area(){
        return Math.PI*radius*radius;
    }
}

class Z21_Triangle extends Z19_Shape{

    double base;
    double height;

    Z21_Triangle(double base,double height){
        this.base=base;
        this.height=height;
    }

    @Override
    double area(){
        return 0.5*base*height;
    }

}
class Z22_Rectangle extends Z19_Shape{

        double length;
        double width;

        Z22_Rectangle(double length,double width){
            this.length=length;
            this.width=width;
        }

        @Override
        double area(){
        return length*width;
    } 
}


public class J49_Abstraction {
    public static void main(String[] args) {
    /*Abstraction : used to define abstract classes and methods.
                    abs.. is the process of hiding implemenation details.
                    and showing only the essential features.
                    Abstract classes CAN'T be instantiated directly
                    can contain 'abstract' methods(which must be implemented)
                    can contain 'concrete' methods(which are inherited)
    
    */
   //z19-z22

        //Abstract class CANNOT be created
        //Z19_Shape s = new Z19_Shape(); ❌ ERROR

        Z20_Circle circle=new Z20_Circle(3);
        Z21_Triangle triangle = new Z21_Triangle(4,5);
        Z22_Rectangle rectangle=new Z22_Rectangle(6,7);
        
        circle.display();
        System.out.println(circle.area());
        System.out.println(triangle.area());
        System.out.println(rectangle.area());
        

    }
}
