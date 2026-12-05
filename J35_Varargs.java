public class J35_Varargs {
    public static void main(String[] args) {
        /* varargs=allow a method to accept a varying # of arguments
        makes method more flexible , noneed for overloaded methods
        java will pack the arguments into an array
        ... (ellipsis)*/
        
        System.out.println(add(1,2,3,4));


        System.out.println(average(1,2,3,4));
    }
     
    static int add(int... numbers){
        
        int sum =0;

        for(int number : numbers){
            sum+=number;
        }
        return sum;
    
    }
    static double average(double... nums){
        double sums=0;

        if(nums.length==0){
            return 0;
        }
        
        for(double num : nums){
            sums += num;
        }
        return sums/nums.length;
    }

}
