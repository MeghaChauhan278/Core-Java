class Friends {
    String name;
    static int numOfFriends;

    Friends(String name){
        this.name=name;
        numOfFriends++;

    }
    static void showFriends(){
        System.out.println("You have "+ numOfFriends + " total friends" );
    }
    
}


public class J44_Static {
    public static void main(String[] args) {
        /*static : makes a variable or method belong to the class
        rather than to any specific object.
        commonly used for utility methods or shared resources */
    Friends friend1= new Friends("Spongebob");
    Friends friend2= new Friends("bob");

    // System.out.println(friend1.numOfFriends);
    // System.out.println(friend2.numOfFriends);
     System.out.println(Friends.numOfFriends);

     Friends.showFriends();

     Math.round(3.99);//utility method
    }
}
