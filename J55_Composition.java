class Car1{
    String model;
    int year;
    Engine engine;
    Car1(String model, int year, String engineType){
        this.model=model;
        this.year=year;
        this.engine=new Engine(engineType);

    }
    void start(){
        this.engine.start();
        System.out.println("The " + this.model + " is running");

    }
}

class Engine{
    String type;
    Engine(String type){
        this.type=type;
    }
    void start(){
        System.out.println("You start the " + this.type + " engine" );
    }
}

public class J55_Composition {
    public static void main(String[] args) {
        Car1 car = new Car1("Corvette", 2025, "V8");
        System.out.println(car.model);
        System.out.println(car.year);
        System.out.println(car.engine);// hash value
        System.out.println(car.engine.type);

        car.start();
    }
}

/*Composition = Represents a "part-of" relationship b/w objects.
                For example, an Engine is "part of" a Car
                Allows complex objects to be constructed from smaller objects  
                
                if we delete car obj that we no longer has access to the engine*/
//Child object depends on parent