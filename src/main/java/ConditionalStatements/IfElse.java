package ConditionalStatements;

public class IfElse {
    public static void main(String[] args) {

        // Initiating a variable
        //a.
        int x = 18;

        //Setting a condition

        if (x > 20)
            System.out.println("Welcome to today's class");
        else
            System.out.println("Goodbye we are done for today");

        //b.
        int y = 12;

        if(y > 19 && y <= 20)
            System.out.println("Goodbye");
        else
            System.out.println("Welcome home");

        //c.
        //check greatest between x and y

        if (x > y){
            System.out.println("The greatest number is: " + x);
        }
        else {
            System.out.println("The greatest number is: " + y);
        }
    }
}
