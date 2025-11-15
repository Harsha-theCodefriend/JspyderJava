
class Person {
    private String name;
    private int age;

    public Person setName(String name) {
        this.name = name;
        return this; // Returns the current Person object
    }

    public Person setAge(int age) {
        this.age = age;
        return this; // Returns the current Person object
    }

    public void displayInfo() {
        System.out.println("Name: " + name + ", Age: " + age);
    }
}

public class PatternPractise {
    public static void main(String[] args) {
        // Without method chaining
        Person person1 = new Person();
        person1.setName("Alice");
        person1.setAge(30);
        person1.displayInfo();

        // With method chaining
        Person person2 = new Person();
        person2.setName("Bob")
               .setAge(25)
               .displayInfo(); // Chained method calls
    }
}