enum Operation{
    ADD,SUBTRACT,MULTIPLY,DIVIDE;
    public <T extends Number> double apply(T a,T b){
        switch(this) {
            case ADD:
                return a.doubleValue() + b.doubleValue();
            case SUBTRACT:
                return a.doubleValue() - b.doubleValue();
            case MULTIPLY:
                return a.doubleValue() * b.doubleValue();
            case DIVIDE:
                return a.doubleValue() / b.doubleValue();
            default:
                throw new AssertionError("Unknown Operation:"+this);
        }
    }

}
public class Generic2 {
    public static  void main(String[]args){
        double value=Operation.MULTIPLY.apply(10.5,20.6);
        System.out.println(value);
    }
}
