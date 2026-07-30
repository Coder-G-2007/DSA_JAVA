package Demo;
public class Demo {
    public static void main(String[] args) {
        System.out.println("Hello Swatantra");
        //below code is for creating user comment not executed when you run your program tells user what it code is doing
        //single line comment no closing line
        /*
        Multi line comment
        pari
        harsh
        krish
        rohan
         */
//        System.out.println("Welcome to world of java");
        //Need of variables it is container where you store data in memory
//        container have their own types of data which we can store in it
//        18,20,30 number(int)
//        "Kamlesh" string
//        ; it is termination of data
//        it uses compile time
        int ram;//decleration
        ram=50; //initialization
        int age=20;
        age=19;//assigning of data because it is second time not initialization
        System.out.println(age);
        String name="Swatantra";//see that String start with capital letter
        System.out.println(name);
//        10 int+10 int=20int
//        10 string+10 string=1010 string concatination
//        it tells us that if you operate on same datatypes then it will result also that datatypes only
//        int +string=string concatination
        System.out.println(10+"Swatantra");
        int a=10;
        int b=20;
        int sum=a+b;
        System.out.println(sum);
        System.out.println("Sum of "+ a +" and "+ b +" is: " +(a+b));
        System.out.println("Sum of 10 and 20 is:"+ (a + b));
//        it get stop on one operator and two operand
//        "Sum of 10 and 20 is 10" + 20
//        "Sum of 10 and 20 is 1020"
//        when we apply bracket it gets priority and get sum but it get concat with string hence resultant value is in string
//        it always start with left hand side and require one operator and two operand see below
        System.out.println(a+b +" is sum of 10 and 20");//but the type is string
        System.out.println("Sum of two number"+a*b);
    }
}
//some variable also contain object reference also
//brackets give priority first it get solve other than moving from left