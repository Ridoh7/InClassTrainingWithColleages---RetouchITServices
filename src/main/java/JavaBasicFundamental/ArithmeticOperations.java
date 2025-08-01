package JavaBasicFundamental;

public class ArithmeticOperations {
    public static void main(String[] args) {

        int num1 = 7;
        int num2 = 5;

        //a. Performing Addition Operation
        int result1 = num1 + num2;
//        System.out.println(result1);

        //b. Subtraction Operation

        int result2 = num1 - num2;
//        System.out.println(result2);

        //c. Multiplication Operation
        int result3 = num1 * num2;
//        System.out.println(result3);

        //d. Division Operation
        int result4 =  num1 / num2;
//        System.out.println(result4);

        //Increment
//        num1 = num1 + 2;
//        System.out.println(num1);
//
//        num1 +=2;
//        System.out.println(num1);

        //Pre Increment
//        ++num2;
//        System.out.println(num2);

        //Post-Increment
//        num1++;

        int result = ++num1;
        int result7 = num1++;
        int result8 = --num1;
        int result9 = num2--;

        System.out.println(result9);
        System.out.println(result);
        System.out.println(result8);
        System.out.println(result7);



    }
}
