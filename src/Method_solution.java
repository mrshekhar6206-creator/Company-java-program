import java.util.Scanner;
public class Method_solution {

// check palindrome..................

    static void palindrome(int n){
        int rev=0;
        int org=n;
        while(n>0){
            int d=n%10;
            rev=(rev*10)+d;
            n=n/10;
        }
        if(org==rev) {
            System.out.println("Yes! palindrome");
        }
        else{
            System.out.println("not ! palindrome...");
        }
    }
//Add two integers...............
    static int sum(int a, int b){

        return a+b;

    }

// check taller
    static void taller(int h1, int h2, int h3){
        if(h1>h2 && h1>h3){
            System.out.println("h1 is taller  : "+ h1);
        } else if (h2>h1 && h2>h3) {
            System.out.println("h2 is taller  : "+h2);
        }else{
            System.out.println("h3 is taller : "+ h3);
        }
    }
    public static void main(String[]args){

        // palindrome
        palindrome(121);
        palindrome(132);

        // Add two integer
        System.out.println(sum(2,5));

        // check taller
        taller(14,12,15);





    }
}
