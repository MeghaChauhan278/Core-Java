class Z02_Student {
    String name;
    int age;
    double gpa;
    boolean isEnrolled;

    Z02_Student(String name,int age, double gpa){
        this.name=name;
        this.age=age;
        this.gpa=gpa;
        this.isEnrolled=true;
    }
    void study(){
        System.out.println(this.name+" is studying");
    }
}


public class J41_Constructor {
    public static void main(String[] args) {
        /*Constructor : a special method to initialize objects.
                        U can pass arguements to a constructor and set 
                        up intialize value */

        Z02_Student student1=new Z02_Student("GO",30,3.2);
        Z02_Student student2=new Z02_Student("Pat",34,2.3);
        Z02_Student student3=new Z02_Student("Sandy",27 ,4.3 );

        System.out.println(student1.name);
        System.out.println(student1.age);
        System.out.println(student1.gpa);
        System.out.println(student1.isEnrolled);

        System.out.println(student2.name);
        System.out.println(student2.age);
        System.out.println(student2.gpa);
        System.out.println(student2.isEnrolled);

        student1.study();
        student2.study();
        student3.study();

    }
}
