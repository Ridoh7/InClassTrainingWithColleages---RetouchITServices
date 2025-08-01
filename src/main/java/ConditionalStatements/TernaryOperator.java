package ConditionalStatements;

public class TernaryOperator {
    public static void main(String[] args) {
        // Ternary Operator: Is simply operated by using ?:

        //check if number is even

        int n = 9;
        int result = 0;

        //let us use if else statement

        if (n % 2 == 0)
            System.out.println("result = 10");
        else
            System.out.println("result = 20");

        //Using ternary operator
        result = n % 2 == 0 ? 10 : 20;

        System.out.println(result);
    }
}
