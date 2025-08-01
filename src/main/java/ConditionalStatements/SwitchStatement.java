package ConditionalStatements;

public class SwitchStatement {
    //Switch Statement: this used when we have multiple cases or conditions and these keywords are used;
    // switch, case, break, and default;
    public static void main(String[] args) {
        //Let us print days of the week based on the below condition;

        int n = 5;

        // Let us check by using if else statement

        if (n == 1)
            System.out.println("Monday");
        else if (n == 2)
            System.out.println("Tuesday");
        else if (n == 3)
            System.out.println("Wednesday");
        else if (n == 4)
            System.out.println("Thursday");
        else if (n ==  5)
            System.out.println("Friday");
        else if (n == 6)
            System.out.println("Saturday");
        else
            System.out.println("Sunday");

        //b. Using switch statements

        int z = 9;
        switch (z){
            case 1:
                System.out.println("Monday");
                break;
            case 2:
                System.out.println("Tuesday");
                break;
            case 3:
                System.out.println("Wednesday");
                break;
            case 4:
                System.out.println("Thursday");
                break;
            case 5:
                System.out.println("Friday");
                break;
            case 6:
                System.out.println("Saturday");
                break;
            case 7:
                System.out.println("Sunday");
            default:
                System.out.println("Condition is not valid in all cases.");
        }
    }

}
