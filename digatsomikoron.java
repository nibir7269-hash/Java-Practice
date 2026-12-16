import java.util.Scanner;
public class digatsomikoron {

    public static void main(String[] args) {
        double a,b,c,d,x,x1,x2;
        Scanner input= new Scanner(System.in);
        System.out.print("A= ");
        a=input.nextDouble();
        System.out.print("B= ");
        b=input.nextDouble();
        System.out.print("C= ");
        c=input.nextDouble();
        d=Math.pow(b,2)-(4*a*c);
        if(d==0){
            x=-b/(2*a);
            System.out.println("Roots are Real the value is X="+x);
        }else if(d>0){
            x1=(-b+Math.sqrt(d))/(2*a);
            x2=(-b-Math.sqrt(d))/(2*a);
            System.out.println("Roots are Real The vales are X1="+x1+" & X2="+x2);
        }else{
            System.out.println("Roots are emaginary");
        }
        input.close();
    }
}