class Z11_Person {
    String first;
    String last;

    Z11_Person(String first,String last){
        this.first=first;
        this.last=last;
    }
    void showName(){
        System.out.println(this.first + " " + this.last);
    }
}


class Z12_Student extends Z11_Person {

    double gpa;

    Z12_Student(String first,String last,double gpa){
        super(first,last);
        this.gpa=gpa;
    }
    void showGPA(){
        System.out.println(this.first + "'s gpa is: "+ this.gpa);
    }
    
}


class Z13_Employee extends Z11_Person {
    int salary;

    Z13_Employee(String first, String last,int salary){
        super(first, last);
        this.salary=salary;
    }

    void showSalary(){
        System.out.println(this.first + "'s salary is $"+ this.salary);
    }
    
}


public class J46_Super {
    public static void main(String[] args) {
        
    
    /*Super = Refer to the parent class(subclass <- superclass)
              used in constructor and methods overiding
              calls the parent constructor to initialize attributes */

        Z11_Person person=new Z11_Person("Tom", "Cruise");
        Z12_Student student=new Z12_Student("harry","potter" ,3.5 );
        Z13_Employee employee=new Z13_Employee("TUNTun", "Masi", 88000);
        
        person.showName();
        student.showName();
        student.showGPA();
        employee.showSalary();
    }

}
