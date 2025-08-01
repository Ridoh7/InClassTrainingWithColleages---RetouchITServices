package ConditionalStatements;

public class FoorLoop {
    // We have finite and infinite loop
    //finite loop: is a loop that a start and an end
    //Infinte loop: is a loop that has no end because no condition or break is being declared or set.
    public static void main(String[] args) {
        int i = 1;

        // using while loop

        while (i <= 4){
            System.out.println("Hi " + i);

            //increment
            i++;
        }

        //using foor loop (increment)
        for (int j = 1; j <= 4; j++){
            System.out.println("Hi! You are highly to the for loop exploration. " + j);
        }

        //Using for loop (decrement)

        for (int z = 4; z >= 1; z--){
            System.out.println("Thank you for your. " + z);
        }
    }

}
