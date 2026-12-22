class typeConversion {
    public static void main(String[] args) {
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

        // int x = 5.6; //This case is actually not possible because it is a double value
        // so we have to conver this to float first, for which we do the below one

    }
}
