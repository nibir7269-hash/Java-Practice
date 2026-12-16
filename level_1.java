import java.util.*;
public class level_1{
    public static void main(String[] args) {
        Scanner s=new Scanner(System.in);
        System.out.print("Number= " );
        int m=s.nextInt();
        // for(int num =1;num<=10;num+=1){
        //     int sum=m*num;
        //    System.out.println(m+"*"+num+"= "+sum);
        // }
        // int sum=0;
        // for(int i=1;i<=m;i++){
        //     sum+=i;

        // }
        // System.out.println("The addition between 1 to "+m+ " is "+sum);
        int count=0;
        if (m<=1) {
            System.out.println(m+" is not prime number");
            
        }else{
            for(int i =1;i<=m;i++){
                if (m%i==0) {
                    count++;
                    
                }
            }
        }if (count==2) {
            System.out.println( m+" is a Prime Number ");
        }
        else{
            System.out.println(m+" is not Prime Number");
        }
        s.close();    
    }
}