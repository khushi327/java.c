//import static sun.jvm.hotspot.oops.CellTypeState.value;

public class GenericException
{
    public static void main(String[]args){
        try{
            throw new MyException(123);
        }catch(MyException e){
            System.out.println("Caught exception:"+e.getMessage());
        }
        try{
            throw new MyException("String");
        }catch(MyException e){
            System.out.println("Caught exception:"+e.getMessage());
        }
    }
}
class MyException extends Exception{
    public <T> MyException(T value){
        super("Exception related to value:"+value.toString()+" Of Type:"+value.getClass().getName());
    }
}
