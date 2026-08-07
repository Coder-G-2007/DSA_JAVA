import java.util.Scanner;

public class Demo {
    public static void main(String[] args){
        //Advance question of conditional statement
        Scanner sc=new Scanner(System.in);
//        int amount=sc.nextInt();
//        int dis=0;
//        if(amount>=0&&amount<=5000){
//            dis=0;
//        } else if (amount>=5001&&amount<=10000) {
//            dis=5;
//        }
//         else if (amount>=10001&&amount<=15000) {
//            dis=10;
//        } else if (amount>=15001&&amount<=20000) {
//            dis=20;
//        }
//        System.out.println("Your total payable amount is:"+(amount-(amount*dis)/100));
//        Month ques--->
//        int month= sc.nextInt();
//        if(month==1||month==3||month==5||month==7||month==8||month==10||month==12){
//            System.out.println("Days are 31");
//        } else if (month==2) {
//            System.out.println("Days are 28");
//        } else if (month==4||month==6||month==9||month==11) {
//            System.out.println("Days are 30");
//        }
//        else {
//            System.out.println("Invalid input");
//        }
//        Bill calculator-->>
        int bill= sc.nextInt();
        double amount=0;
        if(bill>=0&&bill<=100){
            amount=bill*4.2;
        } else if (bill<=200) {
            amount=100*4.2+(bill-100)*6;
        } else if (bill<=400) {
            amount=100*4.2+100*6+(bill-200)*8;
        } else if (bill>400) {
            amount=100*4.2+100*6+200*8+(bill-400)*13;
        }
        System.out.printf("The total bill amount is %.2f%n:",amount);
    }
}



