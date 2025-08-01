package JavaBasicFundamental;

public class TypeCastingAndConversion {

    public static void main(String[] args) {
        /**
         * Implicit and Explicit Conversion
         * Explicit Conversion: This involves casting to the data type you intended converting to.
         * While Implicit is direct conversion
         */

        int a = 100;

        //Explicit Conversion (Type casting)
        byte k = (byte) a;
        System.out.println(k);

        // Implicit (Direct Conversion)
        float f = 5.6f;
        double t = f;
        System.out.println(t);

    }
}
