import java.util.Scanner;
public class J34_SearchArray {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] numbers={1,9,2,8,3,5,4};
        int target=2;
        boolean isFound=false;
        
        String[] fruits={"apple","orange","banana"};
        boolean isFounds=false;
        String targets;

        System.out.println("enter a fruit to search for: ");
        targets=sc.nextLine();

        for(int j=0;j<fruits.length;j++){
            if(fruits[j].equals(targets)){
                System.out.println("Elements found at index: " + j);
                isFounds=true;
                break;
            } 
        
        }
        if(!isFounds){
            System.out.println("Element not found in the array");   

    //----------------------------------------------------------

        // for(int i=0;i<numbers.length;i++){
        //     if(target==numbers[i]){
        //         System.out.println("Elements found at index: " + i);
        //         isFound=true;
        //         break;
        //     }
        // }
        // if(!isFound){
        //     System.out.println("Element not found in the array");
        // }
        
    }

    }
}
