import java.util.*;
import java.util.function.Supplier;
class Supplierforeach{
    public static void main(String[]args){
        Supplier <List<String>> str=()->Arrays.asList("Khushi","Sonali","Dolly");
        str.get().forEach(n->System.out.println("Name: "+n));
    }
}