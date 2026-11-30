import java.util.Arrays;

public class J32_Array {
    public static void main(String[] args) {
        /*array : a collection of values of the same datatype  */

        String[] fruits = {"apple","orange","banana","coconut"};

        fruits[0]="pineapple";
        int numofFRUITS = fruits.length;
        Arrays.sort(fruits);
        Arrays.fill(fruits, "pineapple");

        System.out.println(fruits[0]);
        System.out.println(numofFRUITS);

        // for(int i=0;i<fruits.length;i++){
        //     System.out.print(fruits[i] + " ");

        for(String fruit : fruits){ //for each loop
            System.out.println(fruit);
        }
        
    }
}
// array loop always starts from i=0
