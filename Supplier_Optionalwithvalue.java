import java.util.Optional;
class Supplier_Optionalwithvalue{
    public static void main(String[]args){
        Optional <Integer> value=Optional.of(200);
        int result=value.orElseGet(()->10);
        System.out.println(result);
        int result2 = value.orElse(20);
        System.out.println(result2);
    }
}