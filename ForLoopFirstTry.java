import java.util.Scanner;
    public class ForLoopFirstTry{
        public static void main(String[]args){
        Scanner s = new Scanner(System.in);
        
        int input_user;


        System.out.println("\n\n------ WELCOME to Nested forLoop V1 ------\n\n");

        System.err.print("Enter your Choose number: ");
        input_user = s.nextInt();
        
        for(int i = 1; i <= input_user; i++ ){
            for(int j = 1 ; j <= i ; j++){
                  System.out.print(j + " ");
            }
            System.out.print("\n");

        }

            System.out.println("\n\n------ Thank you  ------\n\n");
            System.out.println("------   BenZic  ------\n\n");

        }
    }