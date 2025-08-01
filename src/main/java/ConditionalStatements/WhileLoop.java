package ConditionalStatements;

public class WhileLoop {
    public static void main(String[] args) {
        int i =1;

        while (i <= 4){
            System.out.println("Hi " + i);

            //Nested while loop
            int j = 1;
            while (j <= 3){
                System.out.println("Hello " + j);
                j++;
            }
            i++;
        }
        System.out.println("Bye " + i);
    }
}
