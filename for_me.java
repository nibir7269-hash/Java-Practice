import java.util.*;
public class for_me{
    public static void main(String[] args) {
        // for(int i=1;i<=100;i+=1){
        //     System.err.println( i+" Fuck you mukul ");
        // }
        Scanner digit = new Scanner(System.in);
        System.out.print("The number=");
        int n=digit.nextInt();
        System.out.println("The addition of the number of 1 to " +n);
        int sum=0;
        // for (int i=1;i<=10;i+=1){
        //     int s= n*i;
        //     System.out.println(s);
        // }
        // for(int i =1;i<=n;i++)
        //     sum+=i;
        // System.out.println(sum);
         for(int i=1;i<=n;i+=1){
            sum+=i;
        
         }
        System.out.println(sum);  

        digit.close();
    }
}