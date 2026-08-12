import java.util.Scanner;

public class Demo {
    public static void main(String[] args){
        //Ternary operator  and typecasting
        Scanner sc=new Scanner(System.in);
        int a=sc.nextInt();
        int b=sc.nextInt();
//        int max;
//        if(a>b){
//            max=a;
//        }else {
//            max=b;
//        }
        //ternary operator make if else as short
        int max=a>b?a:b;
        System.out.println(max);
        //storing of ternary operator needs to stor or directly print it
        //fast calculation and fast execution of it
        //nested also possible
        String nest=18<19?(10==10?"Pass":"Fail"):"xyz";
        System.out.println(nest);
        //Widening conversion(Chote se bade ki taraf) or implicit casting:chote type ka data in bada type me rakh rahe ho
        byte c=10;
        int d=c;
        //narrowing conversion or explixi conversion
        double e=19.8;
        int f=(int)e;

        //type promotion--on performing operation the data type with largest range get promoted
        byte g=19;
        short b1=180;
        int c1=23455;
        int d1=b1+c1+g;

    }
}
