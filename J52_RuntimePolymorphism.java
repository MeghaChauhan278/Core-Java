import java.util.Scanner;

abstract class Animal{
    abstract void speak();
}


class Dog extends Animal{
    @Override
    void speak(){
        System.out.println("The dog goes *woof*");
    }
}

class Cat extends Animal{
    @Override
    void speak(){
        System.out.println("The cat goes *meow*");
    }
}

public class J52_RuntimePolymorphism {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        Animal animal;
        System.out.println("Would u like a dog or cat? (1=dog,2=cat): ");
        int choice=sc.nextInt();

        if(choice==1){
            animal=new Dog();
            animal.speak();
        }
        else if(choice==2){
            animal=new Cat();
            animal.speak();
        }
    }
    
}

/*RuntimePolymorphism/dynamic = when the mwthod that gets executed is decided
                        at runtime based on the actual type of the object */