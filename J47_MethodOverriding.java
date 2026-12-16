class Z14_Animal {
    void move(){
        System.out.println("This animal is running");
    }
}

class Z15_Dog extends Z14_Animal {}

class Z16_Cat extends Z14_Animal {}

class Z17_fish extends Z14_Animal{

    @Override
    void move(){
        System.out.println("This animal is swimming");
    }
    
}

public class J47_MethodOverriding {
    public static void main(String[] args) {
    /*Method overriding = when a subclass provides its own implementation
                        of a method that is already defined.
                        Allows for code reusability and give specific
                        implementations. */
//z14-17
        Z15_Dog dog = new Z15_Dog();
        Z16_Cat cat = new Z16_Cat();
        Z17_fish fish = new Z17_fish();

        dog.move();
        cat.move();
        fish.move();
    }
}
