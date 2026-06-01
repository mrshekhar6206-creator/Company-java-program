package Practice;
import java.sql.SQLOutput;
import java.util.Scanner;
import java.util.Arrays;
public class TNP {
    public static void main(String[]args){
    /*
//    Q>> 1...    Write a Java program to swap two numbers using a temporary variable

        int a=4;
        int b=5;
        int temp;
        System.out.println("before swapping ");
        System.out.println("a : "+a+"\n"+"b : "+b);
        temp=a;
        a=b;
        b=temp;
        System.out.println("after swapping ");
        System.out.println("a : "+a+"\n"+"b : "+b);



//  Q.2 Write a Java program to print the first n terms of the Fibonacci series.

        Scanner sc=new Scanner(System.in);
        System.out.println("enter number : ");
        int n=sc.nextInt();
        int a=0;
        int b=1;
        System.out.println("fibonaacci series ");
        for(int i=0;i<=n;i++){
            System.out.print(a+" ");
            int c=a+b;
             a=b;
             b=c;
        }



// Q . 3>> Write a Java Program to Print all palindrome numbers between 1 and 1000


        int n=1000;
        System.out.println(" print palintdrome no 1 to 1000 ");
        for(int i=1;i<=n;i++){
            int nums=i;
            int reverse=0;

            while(nums>0){
                int digit=nums%10;
                reverse=(reverse*10)+digit;
                nums=nums/10;
            }
            if(i==reverse){
                System.out.print(i+" ");
            }
        }


Q4>> Write a Java program to check whether a number is a palindrome

        Scanner sc=new Scanner(System.in);
        System.out.println("enter number : ");
        int n= sc.nextInt();
        int orginal=n;
//
        int rev=0;
        while(n>0){
            int digit=n%10;
            rev=(rev*10)+digit;
            n=n/10;
        }if(orginal==rev){
            System.out.println("is_palindrome !");
        }
        else{
            System.out.println("not_palindrome !");
        }

//  5>....Write a Java program to check whether a number is an Armstrong number.
            int n =153 ;  1cube+5cube+3cube==n is armstrong .

        Scanner sc=new Scanner(System.in);
        System.out.println("enter number : ");
        int n=sc.nextInt();

        int duplicate=n;
        int sum=0;
        while(n>0){
            int d=n%10;
            sum=sum+(d*d*d);
            n=n/10;
        }
        if(duplicate==sum){
            System.out.println("is armstrong.....");
        }else {
            System.out.println("not a armstrong.....");
        }



// Qn0.6>>....Write a program to sort an array in ascending order.

        int []A={1,6,5,3,4,2};
        int n=A.length;
        Arrays.sort(A);
        for(int i=0;i<n;i++){
            System.out.print(A[i]);
        }
// Q no . 7>> Write a program to count digits in a number.

        Scanner sc=new Scanner(System.in);
        System.out.println("enter number");
        int S=sc.nextInt();

        int count=0;
        while(S>0){
            int d=S%10;
            count++;
            S=S/10;
        }
        System.out.println(count);



// Q. 8 no . 8>>Write a program to find second largest element in array.

        int []arr={1,2,3,4,5,6};
        int max=arr[0];
        int second_max=arr[0];
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max ){
                second_max=max;
                max=arr[i];
            } else if (arr[i]>second_max && arr[i]!=max) {
                second_max=arr[i];
                
            }
        }
        System.out.println("max is="+max);
        System.out.println("second_max is="+second_max);

// Q.9 >> Write a program to find sum of digits of a number;


        Scanner sc=new Scanner(System .in);
        System.out.println("eneter number : ");
        int num=sc.nextInt();
        int sum=0;
        while (num>0) {
            int digit = num % 10;
            sum+=digit;
            num=num/10;
        }
        System.out.println("sum of anumber : "+sum);

// Write a program to search an element in array.

        Scanner sc=new Scanner(System.in);
        System.out.println("enter number : ");
        int nums=sc.nextInt();

        boolean isfound=false;
        int []A={6,5,4,8,9,1,3};
        for(int i=0;i<A.length;i++){
            if(nums==A[i]){
                isfound=true;
                System.out.println("found at index :"+i);
            }
        }
        if(isfound==false){
            System.out.println("not exist");
        }


Q. no>> (11.)Write a program to remove duplicate elements from array

        int A[]={1,2,1,3,2,3,3};

        for(int i=0;i<A.length;i++){
            boolean isduplicate=false;
            for(int j=0;j<i;j++){
                if(A[i]==A[j]){
                    isduplicate=true;
                    break;
                }
            }
        if(!isduplicate){
            System.out.print(A[i]+" ");
        }
        }


  // Q nO..12>>..Write a program to find transpose of matrix.


        int[][]A=new int [2][3];
        // create a loop for take input in array
        System.out.println("take input in array ");

        Scanner sc=new Scanner(System.in);
        for(int i=0;i<2;i++){
            for(int j=0;j<3;j++){
                System.out.println("enter number: ");
                A[i][j] =sc.nextInt();
            }
        }
        System.out.println(" matrix... ");
        for(int i=0;i<2;i++){
            for(int j=0;j<3;j++){
                System.out.print(A[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println(" transpose matrix");
        for(int i=0;i<3;i++){
            for(int j=0;j<2;j++){
                System.out.print(A[j][i]+" ");
            }
            System.out.println();
        }

// write a java program to add two matrix

        int A[][]=new int[2][2];
        int B[][]=new int[2][2];
        int c[][]=new int[2][2];

        Scanner sc=new Scanner(System.in);
        System.out.println(" fill element array in A ");
        for(int i=0;i<A.length;i++){
            for(int j=0;j<A.length;j++) {
                System.out.println("eneter number : ");
                A[i][j]= sc.nextInt();
            }
        }
        System.out.println("print matrix");
        for(int i=0;i<A.length;i++){
            for(int j=0;j<A.length;j++) {
                System.out.print(A[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println(" fill element array in B ");
        for(int i=0;i<B.length;i++){
            for(int j=0;j<B.length;j++) {
                System.out.println("eneter number : ");
                B[i][j]= sc.nextInt();
            }
        }
        System.out.println("print matrix");
        for(int i=0;i<B.length;i++){
            for(int j=0;j<B.length;j++) {
                System.out.print(B[i][j]+" ");
            }
            System.out.println();
        }

        System.out.println(" After adding matrix ");
        for(int i=0;i<c.length;i++){
            for(int j=0;j<c.length;j++) {
                c[i][j]=A[i][j]+B[i][j];
                System.out.print(c[i][j]+" ");
            }
            System.out.println();
        }

// find maximum element in array

        int Array[]={1,4,3,2,8,7,9};
        int n=Array.length;
        int temp;
        int max=0;
        for(int i=0;i<n;i++) {
           if(Array[i]>max){
               temp=max;
               max=Array[i];
               temp=max;
           }
        }
        System.out.println(max);

        ********Find largest element
********************Find minimum element

        int []A={4,3,5,6,1,2};
        int n=A.length;
        int max=A[0];
        int temp;
        for(int i=0;i<n;i++){
            if(A[i]>max){
                temp=max;
                max=A[i];

            }
        }
        System.out.println(max);


        Scanner sc=new Scanner(System.in);

        System.out.println("enter key element : ");
        int key=sc.nextInt();
        int []A={2,5,4,3,7,8,9};
        int n =A.length;
        boolean isfound =false;
        System.out.println(key);
        for(int i=0;i<n;i++){
            if(key==A[i]){
                isfound=true;
                System.out.println("element is found at index : "+i);
            }
        }
        if(isfound==false){
            System.out.println("not exist");
        }




        // find max and min
        int A[]={1,5,3,7,9,3,2};
        int n=A.length;
        int max=A[0];
        int temp;
        for(int i=0;i<n;i++){
            if(A[i]>max){
                temp=max;
                max=A[i];
            }
        }
        System.out.println("max element is : "+max);
        find number
//        max/min
//        sum
//        count frequency
//        reverse
//        even/odd count

//        sum
        int A[]={1,5,3,7,9,3,2};
        int n=A.length;
        int sum=0;
        for(int i=0;i<n;i++){
            sum+=A[i];
        }
        System.out.println("sum iS : "+sum);


//        count frequency

        int A[]={1,5,3,5,5,7,7,7,7,7,9,3,2};
        int n=A.length;
        int count=0;
        int key =7;
        for(int i=0;i<n;i++){
            if(A[i]==key){
                count++;
                System.out.print(i+" ");
            }
        }
        System.out.println(" the count frequency is : "+count);
 //       reverse

// ...............................................................................................................
    // TWO SUM:--->>>
        int []ARR={2,3,7,11,15,16};
        int n=ARR.length;
        int target=10;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(ARR[i]+ARR[j]==target){
                    System.out.println("index is : "+i+" "+j);
                }
            }
        }


// Rmove duplicate (using two pointer........)

        int[] A={1,1,2,6,3,4,4,3,5};
        int n=A.length;
        Arrays.sort(A);
        int i=0;
        int unique=1;       //(After sorted array is the  first element is unique element )
        int j=1;
        while(j<n){ // the loop run from j less than A.length.
            if(A[j]==A[j-1]){
                j++;
                continue;
            }
//            System.out.println(A[j]);
            A[i+1]=A[j];
            i++;
            j++;
            unique++;
        }
        System.out.println(unique);

//Sorted check

        Scanner sc=new Scanner(System.in);
        System.out.println("enter element  ");
         int n=sc.nextInt();

         int []A=new int[n];
        System.out.println("take input ");
         for(int i=0;i<A.length;i++){
             A[i]=sc.nextInt();
        }
         boolean issorted=true;
         for(int i=0;i<n-1;i++){
             if(A[i]>A[i+1]){
                 issorted=false;
                 break;
             }
         }
        if(issorted){
            System.out.println("array is sorted");
        }else{
            System.out.println("not sorted ");
        }


//Rotate Array
     */
        int []A={1,2,3,4,5};
        int n=A.length;
        int l=(A.length)/2;
        int temp;
        for(int i=0;i<l;i++){
            temp=A[i];
            A[i]=A[n-i-1];
            A[n-i-1]=temp;
        }
        for(int X:A){
            System.out.print(X+" ");
        }
    }
}
