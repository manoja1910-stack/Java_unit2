public class StringDemo {
    public static void main(String[] args) {

        String s1 = "Hello";
        String s2 = "Hello";
        String s3 = new String("Hello");

        System.out.println(s1 == s2);   
        System.out.println(s1 == s3);   
        System.out.println(s1.equals(s3));

        String original = "Java";
        String modified = original.concat(" Programming");

        System.out.println(original);
        System.out.println(modified);

        String name = "Christ University";
        System.out.println(name.length());
        System.out.println(name.toUpperCase());
        System.out.println(name.substring(0, 6));
        System.out.println(name.contains("Uni"));

        StringBuilder sb = new StringBuilder("Hello");
        sb.append(" Students");
        System.out.println(sb);

        StringBuffer sf = new StringBuffer("Welcome");
        sf.append(" All");
        System.out.println(sf);
    }
}
