public class Dog {
//private fields
     private String name;
     private int age;

     //getter for name
     public String getName() {
         return name;
     }

     //setter for name
    public void setName(String name) {
         this.name = name;
    }

    //getter for age
    public int getAge() {
         return age;
    }
    //setter for age
    public void setAge(int age) {
         if (age >= 0) { //simple validation
             this.age = age;
         }
    }
}
