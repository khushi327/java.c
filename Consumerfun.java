//Java 8 Consumer
import java.util.Scanner;
import java.util.function.Consumer;
class Consumerfun{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter number:");
        Consumer <Integer> result=n->{
            System.out.println("Cube is:"+(n*n*n));
        };
        int num=sc.nextInt();
        result.accept(num);
        sc.close();
    }
}