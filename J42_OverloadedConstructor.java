class Users {
    String username;
    String email;
    int age;

    Users(){
        this.username="Guest";
        this.email="Not provided";
        this.age=0;

    }
    Users(String username){
        this.username=username;
        this.email="Not provided";
        this.age=0;
    }
    Users(String username,String email){
        this.username=username;
        this.email=email;
        this.age=0;
    }
    Users(String username,String email,int age){
        this.username=username;
        this.email=email;
        this.age=age;
    }
}


public class J42_OverloadedConstructor {
    public static void main(String[] args) {
        
    /*Overloaded Constructor: Allow a class to have multiple constructor
                            with different parameter lists.
    Enable objects to be intialized in various ways */

        Users user1 = new Users("Spongebob");
        Users user2 = new Users("pat","pat123@gmail.com");
        Users user3 = new Users("mji","abv123@gmail.com",27);
        Users user4 = new Users();

        System.out.println(user1.username);
        System.out.println(user1.email);
        System.out.println(user1.age);

        System.out.println(user2.username);
        System.out.println(user2.email);
        System.out.println(user2.age);

        System.out.println(user3.username);
        System.out.println(user3.email);
        System.out.println(user3.age);

        System.out.println(user4.username);
        System.out.println(user4.email);
        System.out.println(user4.age);

    }
}
