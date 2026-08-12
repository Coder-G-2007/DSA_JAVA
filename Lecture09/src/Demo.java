import java.util.Scanner;
import java.util.*;
public class Demo {
    public static void main(String[] args){
        //loops -->executed till certain condition(for repeated task)
        //for execution of repeated task we also have recursion
        //loops types:Entry control loop and exit control loop
        //Entry control loop:Validation before execution(for,while)
        //Exit control loop:Task get executed one time then for next time condition get changed(do while loop)
        //for(init;condition;increemnt/decrement(change))
        int i;
        for(i=0;i<=5;i++){//it affected with two semicolon thats are used in between removing all the parameter also make the loop to execute
            //for(;;);--it ge executed till infinite if there are any statement below it gets error
            System.out.println("Hello World");
        }
        System.out.println("fail at :"+i);

        //problem on for loop

        //natural no up to n
        Scanner sc=new Scanner(System.in);
        int n=sc.nextInt();
        for(i=1;i<=n;i++){
            System.out.print(i+" ");
        }
        System.out.println(" ");
        //reverse n to 1
        for(i=n;i>=1;i--){
            System.out.print(i+" ");
        }
        System.out.println(" ");
        //sum of n number
        int sum=0;
        for(i=1;i<=n;i++){
            sum+=i;
        }
        System.out.print("Sum of the numbers:"+sum);
        System.out.println(" ");
        //factorial of number
        int fact=1;
        for(i=1;i<=n;i++){
            fact*=i;
        }
        System.out.print("factorial of the number is "+fact);
        System.out.println(" ");
        //sum of even and odd number seprately
        int sume=0;
        int sumo=0;
        for(i=1;i<=n;i++){
            if(i%2==0){
                sume+=i;
            }else{
                sumo+=i;
            }
        }
        System.out.print("Sum of even no is :"+sume+" and sum of odd no is:"+sumo);
        System.out.println(" ");

        //print all factors of number
        int nums=sc.nextInt();
        for(i=1;i<=nums/2;i++){
           if(nums%i==0) System.out.print(i+" ");
        }
        System.out.print(nums);
        System.out.println(" ");

        //prime number checker
        //a prime is a positive divisior have its divisor as 1 and itself
//        int count=0;
//        if(nums<=1){
//            System.out.println("Not prime");
//        }
//        else{
//        for(i=2;i<=n/2;i++) {
//            if (nums % i == 0) {
//                count++;
//            }
//            if (count != 0) {
//                System.out.println(nums + " is not a prime number");
//            } else {
//                System.out.println(nums + " is a prime number");
//            }
//        }
//        }
        //mentosh zindgi for this prime number
        if(nums<=1){
            System.out.println("Not prime");
        }
        else if(nums==2||nums%2==0){
            System.out.println("Not Prime");
        }
        else {
            boolean isPrime = true;
            for (i = 3; i <= (int) Math.sqrt(n); i += 2) {
                if (nums % i == 0) {
                    isPrime = false;
                    break;
                }
            }
            if (isPrime) {
                System.out.println(nums + " is not a prime number");
            } else {
                System.out.println(nums + " is a prime number");
            }
        }
    }
}
