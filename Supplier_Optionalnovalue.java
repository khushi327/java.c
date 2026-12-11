import java.util.Optional;
class Supplier_Optionalnovalue{
    public static void main(String[]args){
        Optional <String> op=Optional.empty();
        String result2 = op.orElse("Hii");
        System.out.println(result2);
        String result= op.orElseGet(()->"Hello");
        System.out.println(result);
        
    }
}