import java.util.List;
import java.util.Arrays;
import java.util.function.Consumer;
class Consumer_foreach{
    public static void main(String[]args){
        List <String> Employee=Arrays.asList("Sonali","Khushi","Dolly","Bharat","Shyam");
        Consumer <String> print= System.out::println;
        Employee.forEach(print);
    }
}
