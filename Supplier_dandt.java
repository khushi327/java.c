import java.time.LocalDateTime;
import java.util.function.Supplier;
class Supplier_dandt{
    public static void main(String[]args){
        Supplier <LocalDateTime> dateTime=()->LocalDateTime.now();
        System.out.println(dateTime.get());
        Supplier <LocalDateTime> datetime=LocalDateTime::now;
        System.out.println(datetime.get());
    }
}