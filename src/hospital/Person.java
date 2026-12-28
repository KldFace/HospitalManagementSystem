package hospital;

public class Person {
    protected int id;
    private String name;
    private int age;
    private static int idGenerator = 1;

    public Person() {
        this("Unknown", 0);
    }

    public Person(String name, int age) {
        id = idGenerator++;
        this.name = isNonBlank(name) ? name.trim() : "Unknown";
        this.age = isValidAge(age) ? age : 0;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public int getAge() {
        return age;
    }

    public boolean setName(String name) {
        if (!isNonBlank(name)) {
            return false;
        }
        this.name = name.trim();
        return true;
    }

    public boolean setAge(int age) {
        if (!isValidAge(age)) {
            return false;
        }
        this.age = age;
        return true;
    }

    // Package-private helper: also used by Patient, Doctor and other classes.
    static boolean isNonBlank(String value) {
        return value != null && !value.isBlank();
    }

    private static boolean isValidAge(int age) {
        return age >= 0 && age <= 120;
    }

    public void displayInfo() {
        System.out.println(toString());
    }

    @Override
    public String toString() {
        return "Person #" + id + " | Name: " + name + " | Age: " + age;
    }
}
