import java.util.Scanner;
import java.util.function.Consumer;
class Consumer3{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter name:");
        String name=sc.nextLine();
        Consumer <String> print=n->{
            System.out.println("Name:" +n);
        };
        Consumer <String> printhello=n->{
            System.out.println("Welcome " +n);
        };
        Consumer <String> result=print.andThen(printhello);
        result.accept("Khushi");
        sc.close();
    }
}