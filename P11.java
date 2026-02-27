import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

public class P11 {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner input=new Scanner(System.in);
        System.out.println("Enter a number from 1 to 200");
        System.out.print("n= ");
        int n=input.nextInt();
        if(n<1 || n>200){
            System.out.println("Invalid input");
            return;
        }

        //عدد اول
        int Prime[]=new int[10];
        int cPrime =FindNthPrime(n, Prime);

        int Fib[]=new int[100];
        int cFib =FindNthFibonacci(n,Fib);
        String p="p_";
        String f="f_";

        //ذخیره در فایل
        SaveToFile(p,cPrime,Prime);
        SaveToFile(f,cFib,Fib);


    }//end of main



    public static int BigSum(int cA,int A[],int cB,int B[],int C[]){
        //صفر کردن آرایه ی کوچکتر
        int max=cA;
        if(cA>cB){
            for(int x=cB;x<cA;x++)
                B[x]=0;
        }

        else if(cA<cB) {
            for (int x = cA; x < cB; x++)
                A[x] = 0;
            max = cB;
        }

        //جمع
        int cC=max;
        int p=0;//عدد نقلی
        for(int x=0;x<max;x++){
            C[x]=(A[x]+B[x]+p)%10;
            p=(A[x]+B[x]+p)/10;
        }

        while(p>0){
            C[cC++]=p%10;
            p=p/10;
        }

        while(cC>1&&C[cC-1]==0){
            cC--;
        }

        return cC;

    }//end of BigSum


    public static int BigMinus(int cA,int A[],int cB,int B[],int C[]){

        int max = cA;
        if (cA < cB) {
            for (int x = cA; x < cB; x++)
                A[x] = 0;
            max = cB;
        }

        else if (cA > cB) {
            for (int x = cB; x < cA; x++)
                B[x] = 0;
        }


        boolean negative = false;//برای علامت منفی
        int flag=0;

        for(int x=max-1;x>=0;x--) {

            if (A[x] > B[x]) {
                flag = 1;
                break;
            }

            if (A[x] < B[x]) {
                flag = -1;
                break;
            }

        }

        if(flag==-1){
            negative=true;
            for(int y=max-1;y>=0;y--){
                int temp=A[y];
                A[y]=B[y];
                B[y]=temp;
            }

        }

        int cC=max;
        int q = 0;
        int t;

        for (int x = 0; x < max; x++){

            t = A[x] - B[x] - q;
            if(t <0){
                t = t +10;
                q=1;
            }

            else{
                q=0;
            }

            C[x]= t;
        }

        while(cC>1&&C[cC-1]==0){
            cC--;
        }

        if(negative){
            C[cC-1]=-C[cC-1];
        }

        return cC;

    }//end of BigMinus


    public static int BigMultiple(int cA,int A[],int cB,int B[],int C[]){

        int cC = cA + cB;
        for (int x = 0; x < cA; x++) {

            int q = 0;//رقم نقلی
            int t;
            for (int y = 0; y < cB; y++) {
                t = A[x] * B[y] + C[x + y] + q;
                C[x + y] = t % 10;
                q = t / 10;
            }

            int k= x +cB;
            while (q > 0) {
                int p=C[k]+q;
                C[k++]=p%10;
                q=p/10;
            }

        }

        //حذف صفر های اضافه
        while (cC > 1 && C[cC - 1] == 0) {
            cC--;
        }

        return cC;

    }//end of BigMultiple


    public static int BigCompare( int cA,int A[],int cB, int B[]) {

        if(cA > cB) {
           return 1;
        }
        if(cB > cA) {
           return -1;
        }


        for(int x = cA-1; x >= 0; x--) {
            if(A[x] > B[x])
                return 1;   // A > B

            if(B[x] > A[x])
                return -1;  // A < B
        }

        return 0;  // A == B
    }//end of BigCompare


    public static int BigDiv(int cA, int A[], int cB, int B[], int C[]) {

        int temp[] = new int[10000];
        int cTemp = 0;

        int cC = 0;

        // حرکت از رقم پرارزش به کم‌ارزش
        for (int y = cA - 1; y >= 0; y--) {


            for (int z = cTemp; z > 0; z--)
                temp[z] = temp[z - 1];

            if (cTemp > 0 || A[y] != 0)
                cTemp++;
            temp[0] = A[y];

            int x = 0;
            int result[] = new int[10000];
            while (BigCompare(cTemp, temp, cB, B) >= 0) {
                BigMinus(cTemp, temp, cB, B, result);

                for (int k = 0; k < cTemp; k++)
                    temp[k] = result[k];

                while (cTemp > 1 && temp[cTemp - 1] == 0)
                    cTemp--;

                x++;
            }

            C[cC++] = x;
        }

        // برعکس کردن خارج قسمت
        for (int x = 0; x < cC / 2; x++) {
            int t = C[x];
            C[x] = C[cC - 1 - x];
            C[cC - 1 - x] = t;
        }

        while (cC > 1 && C[cC - 1] == 0)
            cC--;

        return cC;
    }//end of BigDiv


    public static int BigMod(int cA, int A[], int cB, int B[], int C[]) {

        int Div[] = new int[10000];
        int cDiv = BigDiv(cA, A, cB, B, Div);

        int M[] = new int[10000];
        int cM = BigMultiple(cDiv, Div, cB, B, M);

        int R[] = new int[10000];
        int cR = BigMinus(cA, A, cM, M, R);

        for(int x = 0; x <cR; x++)
            C[x] = R[x];

        return cR;
    }//end of BigMod


//متدهای کمکی
//______________________________________________________________________________________________________________________
    public static int FindNthPrime(int n, int P[]) {
        int k = 0;
        int x = 2;

        while(k < n) {
            int c = 0;
            for(int y = 1; y <= x; y++) {
                if(x % y == 0)
                    c++;
            }

            if(c == 2) {
                k++;

                if(k == n) {
                    int temp = x;
                    int cP = 0;
                    while(temp > 0) {
                        P[cP++] = temp % 10;
                        temp = temp / 10;
                    }

                    return cP;
                }
            }
            x++;
        }
        return 0;
    }//end of FindNthPrime



    public static int FindNthFibonacci(int n, int F[]) {
        if(n == 1) {
            F[0] = 1;
            return 1;
        }

        if(n == 2) {
            F[0] = 1;
            return 1;
        }

        int A[] = new int[1000];
        int B[] = new int[1000];

        A[0] = 1;
        B[0] = 1;
        int cA = 1;
        int cB = 1;

        for(int y = 3; y <= n; y++) {

            int C[] = new int[1000];
            int cC = BigSum(cA, A, cB, B, C);

            // جابجایی
            for(int x = 0; x < cB; x++)
                A[x] = B[x];
            cA = cB;

            for(int x = 0; x < cC; x++)
                B[x] = C[x];
            cB = cC;
        }

        // کپی آخرین عدد
        for(int x = 0; x < cB; x++)
            F[x] = B[x];

        return cB;

    }//end of FindNthFibonacci

    public static void SaveToFile(String filename,int cA , int A[]) throws FileNotFoundException {

        File f1 = new File("C:"+filename+"n.txt");
        PrintWriter outfile = new PrintWriter(f1);

        for(int x = cA - 1; x >= 0; x--) {
            outfile.print(A[x]);
        }

        outfile.close();
        System.out.println("text created.");
    }

}//end of class
