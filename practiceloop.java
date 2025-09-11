import java.util.Scanner;
public class practiceloop {
    public static void main(String [] args){
        Scanner sc=new Scanner(System.in);
        System.out.println("enter a number ");
        int n=sc.nextInt();
        if(n<=1){
            System.out.println("it is not prime number"+n);
        }
        boolean isprime=true;
        for (int i=2;i<n;i++){
            if(n%i==0){
                isprime=false;
                break;
            }
        }
        if(isprime){
            System.out.println("it is prime number");
        }else{
            System.out.println("it is not prime number");
        }

    }
    
}
