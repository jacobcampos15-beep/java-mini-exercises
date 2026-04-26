
public class Main {
    public static void main(String[] args) {
        Dog dog = new Dog();

        //use setters to assign values
        dog.setName("Jack");
        dog.setAge(3);

        //use getters to retrieve values
        System.out.println("Jack's name: " + dog.getName());
        System.out.println("Jack's age: " + dog.getAge());
    }
}