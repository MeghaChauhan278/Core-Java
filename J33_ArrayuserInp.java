import java.util.Scanner;

public class J33_ArrayuserInp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String[] foods;
        int size;

        System.out.print("What no of food do u want?: ");
        size=sc.nextInt();
        sc.nextLine();

        foods = new String[size];


        for(int i=0;i<foods.length;i++){
            System.out.print("Enter a food: ");
            foods[i]=sc.nextLine();
        }

        // foods[0]="pizza";
        // foods[1]="taco";
        // foods[2]="hamburger";

        for(String food : foods){
            System.out.println(food);
        }
        sc.close();
    }
}
