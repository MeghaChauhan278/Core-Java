//wecan use abstract or interface 
abstract class Vehicle{
    abstract void go();
}

class Carr extends Vehicle{
    @Override
    void go(){
        System.out.println("You drive the car");
    }
}

class Bike extends Vehicle{
    @Override
    void go(){
        System.out.println("You drive the bike");    
    }
}

class Boat extends Vehicle{
    @Override
    void go(){
        System.out.println("You sail the boat");    
    }
}
public class J51_Polymorphism {
    public static void main(String[] args) {
        Carr car=new Carr();
        Bike bike=new Bike();
        Boat boat=new Boat();

//        Carr[] cars={car,bike,boat};         this is wrong we will choose common in all

        Vehicle[] vehicles={car,bike,boat};
        
        for(Vehicle vehicle:vehicles){
            vehicle.go();
        }




    //     car.go();
    //     bike.go();
    //     boat.go();
    }
}
/* POLy="MANY"
   MORPH="SHAPE"
   Objects can identify as other objects.
   Objects can be treated as objects of a common superclass. */
