import java.util.Scanner;

public class Demo {
    public static void main(String[] args){
        //Control flow statement-->decide weather how many times your program get execute
        //conditional statements:execution of task on the basis of certain condition
        //like discount in zomoto above 500
        //if(condition)--if condition gets true then if gets executed or else get executedif false
        Scanner sc=new Scanner(System.in);
        int age=sc.nextInt();
        if(age>=18){
            System.out.println("Valid voter");
        }
        else{//if nahi chala toh mai chaluga
            System.out.println("You are not eligible to vote");
        }
        //else or else if without if nahi chalega lekin if is independent
        int marks=sc.nextInt();
        if(marks>90){
            System.out.println("Excellent");
        } else if (marks>80) {
            System.out.println("A+");
        } else if (marks>60) {
            System.out.println("B+");
        } else if (marks>40) {
            System.out.println("C+");
        }
        else {
            System.out.println("Fail");
        }
        //you can use multiple elesif but single if and else we can use
        //Nested if else you can also use
        if(20<50){
            if(10>20){
                System.out.println("nested if executed");
            }else {
                System.out.println("nested else executed");
            }
        }
        //independent if-->jo sari condition true hogi sari chalegi
        if(20>10) System.out.println("20 is greater than 10");
        if(10<20) System.out.println("10 is less than 20");

        //greater between two number
        int a=sc.nextInt();
        int b=sc.nextInt();
        if(a>b){
            System.out.println(a+" is greater");
        }else {
            System.out.println(b+" is greater");
        }
        int num=sc.nextInt();
        if(num%2==0){
            System.out.println("Number is even");
        }
        else{
            System.out.println("Number is odd");
        }
    }
}







