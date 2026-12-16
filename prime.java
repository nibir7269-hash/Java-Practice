import java.util.*;
public class prime {

    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        int num=s.nextInt();
        int count=0;
        if (num<=1) {
            System.out.println("The number was not Prime num.");
            
        }else{
            for(int i =1;i<=num;i++){
                if (num%i==0) {
                    count++;
                    
                }
            }
        }if (count==2) {
            System.out.println("The number was Prime");

            
        }else{
            System.out.println("The number was not Prime");
        }    
        s.close();    
    }
}