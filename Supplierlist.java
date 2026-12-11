import java.util.*;
import java.util.function.Supplier;
class Supplierlist{
    public static void main(String[]args){
        Supplier <List<String>> str=()->Arrays.asList("Khushi","Sonali","Dolly");
        System.out.println("Name: " +str.get());
    }
}