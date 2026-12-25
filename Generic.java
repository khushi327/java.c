class add<T extends Number>{
    T a;
    T b;
    add(T a,T b){
        this.a=a;
        this.b=b;
        double c=a.doubleValue()+b.doubleValue();
        System.out.println("Result is:"+c);
    }
}
public class Generic {
    public static void main(String[]args){
        add<Integer> r=new add<>(4,5);
        add<Double> r1=new add<>(4.5,5.5);

        //System.out.println(r);
        //System.out.println(r1);
    }
}
