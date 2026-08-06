public class Demo {
    public static void main(String[] args){
        int a=25;
        int b=30;

        //divide '/'-->give quotient point me nhi aata hai int/int=int hota hai
        //modulo '%'--> give remainder point possible hi nahi hai
        //modulo floting point se karne pe ambiguity produce karta hai division badiya kam karta hai
        int quo=a/b;
        int rem=a%b;
        System.out.println(quo);
        System.out.println(rem);

        //find sum of digit of a number 5342
        int num=5342;
        int sum=0;
        while(num!=0){
            sum=sum+num%10;
            num=num/10;
        }
        System.out.println(sum);

        //unary operators --work on single operand(++,--)
        //++a=a+1 -->pre increment(pahle incerement then print)
        //a++=a+1 -->post increment(pahle print then increment)
        //--a=a-1 -->pre decrement(pahle decrement then print)
        //--a=a-1 -->pre decrement(pahle print then decrement)
        int c=++a;//a aur c dono ki valure change ho jayegi
        System.out.println(a+" "+c);
        int d=a+++b;//a,++,+,b=a++,+,b isse jayada use bhi nhi hota hai
        //boolean pe incerement decrement gives you the error syntax error hai
        //constant pe nahi laga shakte ho aap
        //nested bhi appli nhi ho shakte hai ++(++b)=++(constant) ab ye error ho gya
        System.out.println(d);

        //Realtional operator: for comparision returns booleans
        //<,>,==,!=,<=,>=
        System.out.println(10<8);

        //logical operator used for multiple condition
        //&&(and)-->both condition must be true,
        // ||(or)-->any one may be true,
        // !(not)
        System.out.println(1<=8 && 1>3);//false--pahla his condition false toh ye false dega ise ampersand rule kahte hai
        System.out.println(1<=8 || 1>3);//true--pahle hi condition true hai toh pura true hi hoga
        //app inko mix me bhi me bhi use kar shakte ho
        //precedence --left se right solve hoga
        System.out.println(!(10>9));

        //Shorthand operator(+=,-+,:?)
        int e=10;
        e=e+5;
        System.out.println(e);
        e+=5;//-= bhi use hota hai kisi ke liye bhi use kar shakte ho
        System.out.println(e);

        //byte d=10;
//        d+=5;//ye byte me ho gya
//        d=d+10 byte use karne pr error dega kyu ki typecasting byte me hai aur tum integer(10) add kar rahe ho error dega


        //associativity:same precedence ke operator aa jaye tab
        //left to right associativity:arithematic,logical,relational
        //right to left associativity:ternary operator(:?)
    }
}
