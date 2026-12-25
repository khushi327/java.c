import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class GenericWildcard {
    public static void main(String[] args) {

        ArrayList<Integer> list = new ArrayList<>();
        list.add(1);
        list.add(5);
        list.add(10);
        //Integer result = GenericWildcard.Wildcard(list);
        //System.out.println(result);
        //System.out.println(sum(Arrays.asList(1,2.5,3)));
        GenericWildcard.addele(list);

    }

    /*    public static void Wildcard(ArrayList<?> list){        //jab kuch return nhi karna ho
            for(Object o:list){
                System.out.println(o);
            }


            public static<T>T Wildcard(ArrayList<T> list) {
                return list.get(2);

            }

    public static double sum(List<? extends Number> list) {
        double sum=0;//jab kuch return nhi karna ho
        for(Number o : list) {
            sum+=o.doubleValue();
        }
        return sum;
    }
    */
        public static void addele(ArrayList<? super Integer> list) {        //jab kuch return nhi karna ho
            list.add(8);
            list.add(69);
            System.out.println(list);
        }

}
