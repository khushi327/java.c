import java.util.*;
import java.util.function.Consumer;
class Consumer2{
    public static void main(String[]args){
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Name:");
        String name=sc.nextLine();
        Consumer <String> print=n->{
            System.out.println("Name is:" +n);
        };
        print.accept(name);
        sc.close();
    }
}