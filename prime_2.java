import java.util.*;
public class prime_2 {
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.print("Number= ");
        int num=s.nextInt();
        int count=0;
        if(num<=1){
            System.out.println(num+" is not a Prime number");
        }else{
            for (int x=1;x<=num;x++){
                if (num%x==0) {
                    count++;
                    
                }else{
                    continue;
                }
            } 
        }if (count==2) {
            System.out.println(num+" is a prime");
            
        }else{
            System.out.println(num+" is not a Prime");
        }


        s.close();    
    }
}
