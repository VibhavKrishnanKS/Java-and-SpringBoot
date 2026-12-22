class Literals {
    public static void main(String[] args) {

        // Literal - Value written directly in your code - a fixed value that appears exactly as written with no computation
        // Values that are computer via expression/method/variable - even though they get assigned at the end they aren't considered as Literals

        // ASCII - hold around 128 values
        // UNICODE - nearly holds around (~ 1.1 Million)
        
        // What if you want to work with Binary formats
        int num1 = 0b101; // Binary Representation of (5)
        System.out.println(num1);

        //We can also print Hexadecimal Numbers
        int num2 = 0x7e; // Hexadecimal Representation of (126) - Capital E (or) Small E anything is fine
        System.out.println(num2);

        // If you get confused between 0's we can add an underscore between them as stated below
        int num3 = 10_00_00_000;
        System.out.println(num3);
        
        // When you try to assign an integer value to float/double, it will get converted automatically
        double num4 = 56;
        System.out.println(num4);

        //If i want to store a very big number
        double num5 = 12e10; // This is the representation of 12 * 10^10
        System.out.println(num5);

        // // What if we assign a boolean
        // Only 2 types of assignment are possible for boolean datatype - true/false (or) an expression (1==1)
        // Also True/TRUE - are not accepted
        // boolean num6 = 1; // We get Compilation error for this case
        // System.out.println(num6);
        boolean num6 = true;
        System.out.println(num6);

        char c = 'a';
        System.out.println(c);
        c++; // What if we increment this value
        System.out.println(c); // and print it here again - we get the updated value to b
    }
}
