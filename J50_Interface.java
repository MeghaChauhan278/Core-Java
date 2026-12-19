interface Prey {
    void flee();
}

interface Predetator {
    void hunt();
}

class Z23_Rabbit implements Prey {
 @Override
 public void flee(){
    System.out.println("The rabbit is running away*");
    }   
}


class Z24_Fish implements Prey,Predetator{
    @Override
    public void flee(){
        System.out.println("the fish is swimming away");
    }
    @Override
    public void hunt(){
        System.out.println("the fish is hunting");
    }
    
}


class Z25_Hawk implements Predetator{
    
    @Override
    public void hunt(){
        System.out.println("*The hawk is hunting");
    }
}

public class J50_Interface {
    public static void main(String[] args) {
        /*Interface : A blueprint for a class that specifies a set 
                    of abstract method that implementing classes must
                    define.
                    support multiple inheritance like behavior.
        */
    Z23_Rabbit rabbit = new Z23_Rabbit();  
    Z25_Hawk hawk=new Z25_Hawk();
    Z24_Fish fish=new Z24_Fish();
    rabbit.flee();
    hawk.hunt();
    fish.flee();
    fish.hunt();

    }
}
