public class J36_TwoDarray {
    public static void main(String[] args) {
        
        String[] fruits={"apple","orange","banana"};
        String[] vegetables={"pea","onion","potato"};
        String[] vegan={"milk","paneer","curd"};

        String[][] groceries={{"apple","orange","banana"}
                              ,vegetables
                              ,vegan};

        groceries[0][0]="pineapple";//to replace element

        for(String[] foods: groceries){
            for(String food : foods){
                System.out.print(food + " ");
            }
            System.out.println();

        }

    //---------------------------------------------------------------------
        
    char[][] telephone =     {{'1','2','3'},
                              {'4','5','6'},
                              {'7','8','9'},
                              {'*','0','#'}};

        for(char[] row:telephone){
            for(char number:row){
                System.out.print(number + " ");
            }
            System.out.println();
        }
    
    
    }
}
