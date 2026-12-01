/*
# PART 3: CLASSES AND OBJECTS

## Exercise 07 — Student Registration

**Concepts:** Classes, objects, attributes, constructors and object instantiation.

Create a class called `Student` with the following attributes:

- Name
- Registration number
- Age
- Course

Create at least three student objects and display their information.
*/

public class ExerciseSeven {

    public static void main(String[] args) {

        Student student1 = new Student("Wilfried", "26/E/32173", 32, "Comp Sci");
        student1.displayInfo();

        Student student2 = new Student("arthur", "26/U/9973", 12, "SST");
        student2.displayInfo();

        Student student3 = new Student("john", "25/E/32173", 22, "Comp Sci");
        student3.displayInfo();

        new Student();
        // Student.displayInfo();

    }
    
}

class Student {
    String name; // null
    String regNumber; // null
    int age; // 0
    String course; // null

    Student() {} // package-default Student() {}

    Student(String name, String regNumber, int age, String course) {
        this.name = name;
        this.regNumber = regNumber;
        this.age = age;
        this.course = course;
    }

    public void displayInfo() {
        // Student specialStudent =  new Student();
        // System.out.println(specialStudent.name);
        System.out.println("Name: " + name);
        System.out.println("Registration Number: " + regNumber);
        System.out.println("Age: " + age);
        System.out.println("Course: " + course);
    }
}
