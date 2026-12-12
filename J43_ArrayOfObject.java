class Cars {
    String model;
    String color;

    Cars(String model, String color){
        this.model=model;
        this.color=color;
    }

    void drive(){
        System.out.println("You drive the " + this.color +" " + this.model);
    }
}


public class J43_ArrayOfObject {
    public static void main(String[] args) {
        
        // Cars car1=new Cars("Mustang","Red");
        // Cars car2=new Cars("corvette","Blue");
        // Cars car3=new Cars("Charger","Yellow");

        // Cars[] cars={car1,car2,car3};

        Cars[] cars={new Cars("Mustang","Red"),
                        new Cars("corvette","Blue"),
                        new Cars("Charger","Yellow")

        };


        for(Cars car:cars){
            car.color="black";
        }

        for(Cars car:cars){
            car.drive();
        }


    }
    
}
