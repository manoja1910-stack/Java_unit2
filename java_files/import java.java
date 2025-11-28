import java.util.Vector;

public class VectorWrapperDemo {
    public static void main(String[] args) {

        Vector<String> v = new Vector<>();
        v.add("Apple");
        v.add("Banana");
        v.add("Cherry");

        System.out.println(v);
        System.out.println(v.size());
        System.out.println(v.contains("Cherry"));

        Integer a = 10;  // autoboxing
        int b = a;        // unboxing

        System.out.println(a);
        System.out.println(b);

        System.out.println(Integer.max(10, 20));
        System.out.println(Integer.toBinaryString(10));
    }
}
