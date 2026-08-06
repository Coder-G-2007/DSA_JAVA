import java.util.Scanner;
public class Demo {
    public static void main(String[] argstring){
        //scanner is an api used for taking value from the user
        //it is an predefined class
        Demo obj = new Demo();
        Scanner sc=new Scanner(System.in);

        //        int age=sc.nextInt();//number type data
//        System.out.println("age="+age);


//        String str=sc.next();//string type data till there is no escape character
//        String str1=sc.nextLine();//string type data having complete string jab tak enter nhi aayega tab tak data leta rahega
        //System.out.println("String="+str);
//        System.out.println("String without the escape="+str1);

//how to pick character
        //positon=index
        //String have method str.charAt(index)
        //le rahe ho string hi usme se char nikal rahe ho
//        char ch=sc.nextLine().charAt(0);
//       System.out.println(ch);

       //hasnext method it returns boolean data
//        while(sc.hasNext()){
//            System.out.println(sc.next());//jab tak data milega next line pr print kata jayega
//        }

        //problem with scanner
//        System.out.println("Enter Your name:");
//        String name=sc.nextLine();//next line ke pahle koi method hai toh wo problem degi
//        System.out.println("Enter Your age:");
//        int age= sc.nextInt();
//        System.out.println("My name is:"+name+" and my age is:"+age);

        System.out.println("Enter Your age:");
        int age= sc.nextInt();
        sc.nextLine();//ye jo hai next line se hone wali problem ko kahatam karega aur pura input lene me madata karega
        System.out.println("Enter Your name:");
        String name=sc.nextLine();//next line ke pahle koi method hai toh wo problem degi

        System.out.println("My name is:"+name+" and my age is:"+age);


        //Swapping of two number with extra variable
        int a=10;
        int b=20;
        System.out.println("Value of a,b before swapping:"+a+" "+b);
        int c;
        c=a;
        a=b;
        b=c;
        //zigzac chalta hai
        System.out.println("Value of a,b after swapping:"+a+" "+b);

        //Swapping of two number without extra variable
        a=a+b;
        b=a-b;
        a=a-b;
        System.out.println("Value of a,b after swapping without extra variable:"+a+" "+b);

    }
}
