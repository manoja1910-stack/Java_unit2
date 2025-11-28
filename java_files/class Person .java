class Person {

    public String name = "Alice";
    private int age = 25;
    protected String city = "Bengaluru";
    String country = "India";  // default

    public void showPublic() {
        System.out.println("Public Method");
    }

    private void showPrivate() {
        System.out.println("Private Method");
    }

    protected void showProtected() {
        System.out.println("Protected Method");
    }

    void showDefault() {
        System.out.println("Default Method");
    }

    public void accessPrivate() {
        System.out.println("Age = " + age);
        showPrivate();
    }
}

public class AccessDemo {
    public static void main(String[] args) {

        Person p = new Person();

        System.out.println(p.name);
        p.showPublic();

        p.accessPrivate();

        System.out.println(p.city);
        p.showProtected();

        System.out.println(p.country);
        p.showDefault();
    }
}
