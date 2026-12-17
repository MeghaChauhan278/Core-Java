class Z18_Car {
    String make;
    String model;
    String color;
    int year;

    Z18_Car( String make,String model,String color,int year){
        this.make=make;
        this.model=model;
        this.color=color;
        this.year=year;
    }
    @Override
    public String toString(){
        return  this.color + " " +this.year + " " + this.make + " " + this.model;

    }
}


public class J48_ToStringMethod {
    public static void main(String[] args) {
    /*.toString() = Method inherited from the object class.
                    Used to return a string representation of an object.
                    By default, it returns a hash code as a unique identifier.
                    It can be overridden to provide meaningful */

        Z18_Car car1=new Z18_Car("Ford", "Mustang", "Red", 2025);
        Z18_Car car2=new Z18_Car("chev", "bmw", "blue", 2025);

        System.out.println(car1);
        System.out.println(car2);

    }
}
