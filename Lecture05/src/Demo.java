import java.util.Locale;
import java.util.Scanner;

public class Demo {
    public static void main(String[] args){
        Scanner sc=new Scanner(System.in);
        //package-->it is used for management of code it help in group of similar set of classes
        //there are various default library in java
        //class-->java.lang.* by default package in java
        System.out.println(Math.min(10,12));
        //Math Api:
        System.out.println(Math.abs(-22));//negative value to positive value
        System.out.println(Math.max(20,67));
        System.out.println((int)Math.floor(17.8));//niche wale integer pe le aayega ye float return karta hai
        System.out.println((int)Math.ceil(17.8));//upar wale integer pe le aayega ye float return karta hai
        System.out.println(Math.round(10.4));//.4 aur usse niche floor dega 0.5 aur uske upar ceil dega
        System.out.println(Math.sqrt(36));//square root
        System.out.println(Math.cbrt(27));//cube root
        System.out.println(Math.pow(3,3));//power dega

        //compound intrest
        double p=1000.0;
        double r=5.0;
        int t=3;
        double ci=p*Math.pow(1+r/100,t);
        double num1=ci-p;
        System.out.printf("%.2f%n",num1);

        //area of triangle
        System.out.println("Enter first side:");
        double s1=sc.nextInt();
        System.out.println("Enter second side:");
        double s2=sc.nextInt();
        System.out.println("Enter third side:");
        double s3=sc.nextInt();

        double s=(s1+s2+s3)/2;
        double area=Math.sqrt(s*(s-s1)*(s-s2)*(s-s3));
        System.out.printf("area of triangle is:%.3f%n",area);



    }
}
