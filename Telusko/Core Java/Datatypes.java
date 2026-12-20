class Datatypes {
    public static void main(String[] args) {
        // Primitive is the basic datatype - and this one can be divided into 4 categories
        // Integer - Negative Range to Positive Range - -2, -1, 0, 1, 2
        // Inside Integer we have - byte, short, int, long
        // Byte - 8 bits - 1 byte - (-128) to (+127)
        // Short - 2 bytes - approx (-3.3 x 10^4) to (+3.3 x 10^4)
        // Int - 4 bytes - approx (-2.1 x 10^9) to (+2.1 x 10^9)
        // Long - 8 bytes - approx (-9.2 x 10^18) to (+9.2 x 10^18)
        // Also we have to make sure the value which we assign must be of the given range of the respective datatype
        byte by = 127;
        short sh = 558;
        int num1 = 9;
        // Similarly for the case of long, you have to add (l) at the end to specify that it is a long value
        long l = 5854l;
        System.out.println("by = " + by);
        System.out.println("sh = " + sh);
        System.out.println("num1 = " + num1);
        System.out.println("l = " + l);


        // Float - Decimal numbers - 3.14, 2.5, -1.7
        // Inside Float we have - float, double
        // Float values are good only when you have limited precision set whereas double will have comparatively longer precision set
        // Float - 4 bytes - approx (-3.4 x 10^38) to (+3.4 x 10^38)
        // Double - 8 bytes - approx (-1.7 x 10^308) to (+1.7 x 10^308)

        // The moment you mention decimal values it will be considered as double by default
        // If you want to consider something as float value, then we have to add a (f) at the end
        float marks = 99.5f;
        double d = 5.8;
        System.out.println("marks = " + marks);
        System.out.println("d = " + d);


        // character - Single character - 'a', 'B', '9'
        // Char -> 2 bytes. Follows something called UNICODE
        char c = 'K';
        // Character can also be numbers as well
        char ch = '8';
        char ab = '@';

        // Boolean - True or False (The only value we can have here is True (or) False)
        boolean isFun = true;
        System.out.println("c = " + c);
        System.out.println("ch = " + ch);
        System.out.println("isFun = " + isFun);
    }   
}