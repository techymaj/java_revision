/*
## Exercise 09 — Person and Student

**Concepts:** Inheritance, superclass, subclass, `extends` and `super`.

Create a `Person` class with:

- Name
- Age

Create a `Student` class that inherits from `Person` and introduces:

- Registration number
- Course

Create student objects and display their information.
*/

public class ExerciseNine {
    public static void main(String[] args) {
        Student arthur = new Student("Arthur", 22, "Qwerty", "comp sci");
        arthur.displayInfo();

        Student bridget = new Student("Bridget", 22, "Dvorak", "Comp Sci");
        bridget.displayInfo();
    }
}

class Person {
    String name;
    int age;

    // public Person() {}

    public Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
}


class Student extends Person {
    String regNumber;
    String course;

    // public Student(String name, int age) {}

    // public Student() {
    //     //super();
    // }
    // this -> refer to the current object instance
    // super -> refer to the current class' parent

    public Student(String name, int age, String regNumber, String course) {
        // super(); implicitly super 
        super(name, age); // explicitly/manually calling
        // this(); -> refer to the current class' constructor
        // this(name, age);
        this.regNumber = regNumber;
        this.course = course;
    }

    public void displayInfo() {
        System.out.println(name);
        System.out.println(age);
        System.out.println(regNumber);
        System.out.println(course);
        System.out.println();
    }
}