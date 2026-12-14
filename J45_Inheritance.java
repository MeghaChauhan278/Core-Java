public class J45_Inheritance {
    public static void main(String[] args) {
        /*INheritance = one class inherits the attributes and methods
        from another class. 
        child <- parent <- grandparent */


        Z07_Dog dog=new Z07_Dog();
        Z08_Cat cat=new Z08_Cat();

        Z10_plants plant=new Z10_plants();
        System.out.println(plant.isAlive);
        plant.photosynthesis();

        System.out.println(dog.isAlive);
        dog.eat();

        System.out.println(dog.lives);
        System.out.println(cat.lives);

        dog.speak();
        cat.speak();
    }
}//                    organism
//                       /   \
//                    plant    animal
//                              /   \
//                            dog    cat






