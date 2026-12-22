class typeConversion {
    public static void main(String[] args) {
        // CONVERSION - This is something which is implicit
        // CASTING - This is something which is explicit
        byte b = 127;
        int a = 256;

        // We can put small iterms in a bigger box, but the vice versa is not possible
        // b = a; // This is not possible - error: incompatible types: possible lossy conversion from int to byte
        a = b; // This is possible - this is an example of implicit conversion

        // What if you want to store the value as a byte
        // when you want to do the same thing explicitly - this is called as Type Casting
        byte b1 = 127;
        int a1 = 12;
        b = (byte) a;
        System.out.println(b);

        // int x = 5.6; //This case is actually not possible because it is a double value
        // so we have to conver this to float first, for which we do the below one
        float f = 5.6f;
        int x = (int) f; // we lose the decimal part (.6), x becomes 5
        System.out.println(x);

        int a2 = 12;
        // NEW CASE - We can also type without spaces as well and this will work
        byte k2 = (byte)a2;
        System.out.println(k2);

        // What if we go beyond the byte range
        int a3 = 257;
        // What Happens - byte can hold 256 values in the range -128 to 127.
        // 257 is out of range, so it wraps around: 257 % 256 = 1, so k3 becomes 1
        byte k3 = (byte) a3;
        System.out.println(k3);

        // What happens below - we lose the decimal part (.6), t1 becomes 5
        float f1 = 5.6f;
        int t1 = (int) f1;
        System.out.println(t1);

        byte a_new = 10;
        byte b_new = 30;

        // Case 1: Assign result as byte WITHOUT cast
        // byte result1 = a * b;  // COMPILATION ERROR: incompatible types: possible lossy conversion from int to byte
        // System.out.println(result1);

        
        // Case 2: Assign result as int (no cast needed)
        int result2 = a_new * b_new;  // Works fine - 10 * 30 = 300
        System.out.println(result2); // prints 300

        // Case 3: Assign result as byte WITH explicit cast
        byte result3 = (byte) (a_new * b_new);  // Compiles, but overflows: 300 wraps around to 44
        System.out.println(result3); // prints 44
    }
}
