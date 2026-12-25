public class J56_wrapperclasses {
    public static void main(String[] args) {
        //AUTOBOXING
        Integer a = 123;
        Double b = 3.14;
        Character c='$';
        Boolean d = true;

        //UNBOXING

        int x=a;
        char u=c;

        char letter ='b';
        System.out.println(Character.isLetter(letter));
        System.out.println(Character.isUpperCase(letter));

// convert primitive datatype in string using tostring method
        String p=Integer.toString(123);
        String q=Double.toString(3.14);
        String r=Character.toString('@');
        String s=Boolean.toString(false);

        String z=p+q+r+s;
        System.out.println(z);

// String to primitive datatype
        // int m=Integer.parseInt("123");
        // double n=Double.parseDouble("3.14");
        // char o="pizza".charAt(0);//dont have parse method
        // boolean l=Boolean.parseBoolean("true");

        // String g=m+n+o+l;
        // System.out.println(g);


    }
    
}

/*wrapperclasses = Allow primitive values (int, char, double, boolean) to be used 
                   as objects. "Wrap them in an object"
                   Generally, don't wrap primitives unless you need an object.
                   Allows use of collections Framework and static utility Methods. */
