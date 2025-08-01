package AssignmentSolutions;

public class NumberPrintLoops {
    public static void main(String[] args) {
        //Using for loops
        // Your print format should be e.g: For Loop: 1 2 3 4 5
        //                                      While Loop: 1 2 3 4 5
        //                                      Do - While Loop: 1 2 3 4 5
        System.out.print("For Loop: ");
        for (int i =1; i <= 5; i++){
            System.out.print(i + " ");
        }
        System.out.println(); // moving to next line

        // Using While Loop
        System.out.print("While Loop: ");
        int j = 1;
        while (j <= 5){
            System.out.print(j + " ");
            j++;
        }
        System.out.println();

        // Using Do-while Loop
        System.out.print("Do - While Loop: ");
        int k = 1;
        do{
            System.out.print(k + " ");
            k++;
        }while (k <= 5);
        System.out.println();
    }
}
