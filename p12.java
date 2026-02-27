import java.util.Scanner;

public class p12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.println("Enter a number from 1 to 200: ");
        System.out.print("n= ");
        int n = input.nextInt();

        if (n < 1 || n > 200) {
            System.out.println("Invalid input");
            return;
        }

        int Sum[] = new int[1000];
        int cSum = 1;
        Sum[0] = 0;


        for (int x = 1; x <= n; x++) {

            int Prime[] = new int[100];
            int cPrime = P11.FindNthPrime(x, Prime);

            int Fib[] = new int[1000];
            int cFib = P11.FindNthFibonacci(x, Fib);

            int Div[] = new int[1000];
            int cDiv =P11. BigDiv(cFib, Fib, cPrime, Prime, Div);


            int temp[] = new int[1000];
            int cTemp =P11. BigSum(cSum, Sum, cDiv, Div, temp);

            for (int y = 0; y < cTemp; y++)
                Sum[y] = temp[y];
            cSum = cTemp;


            PrintArray( cFib, Fib, cPrime, Prime, cSum, Sum);

        }

        System.out.print("Sum = ");
        for (int y = cSum - 1; y >= 0; y--) {
            System.out.print(Sum[y]);
        }
        System.out.println();
    }//end of main

    public static void PrintArray(int cFib,int Fib[],int cPrime,int Prime[],int cSum,int Sum[]){


        System.out.print("Sum+(");
        for (int y = cFib - 1; y >= 0; y--) {
            System.out.print(Fib[y]);
        }
        System.out.print("/");
        for (int y = cPrime - 1; y >= 0; y--) {
            System.out.print(Prime[y]);
        }
        System.out.print(") = ");
        for (int y = cSum - 1; y >= 0; y--) {
            System.out.print(Sum[y]);

        }
        System.out.println();


    }//end of PrintArray
}//end of class
