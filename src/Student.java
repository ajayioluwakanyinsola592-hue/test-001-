
public class Student {

    String name;
    int age;
    String course;

    public Student(String name, int age, String course) {
        this.name = name;
        this.age = age;
        this.course = course;
    }


    public void introduce() {
        System.out.println("Hi, my name is " + name +
                ". I am " + age +
                " years old and I study " + course + ".");
    }


    public static void main(String[] args) {

        Student student1 = new Student("Kanyinsola", 20, "Computer Science");
        Student student2 = new Student("David", 22, "Software Engineering");

        student1.introduce();
        student2.introduce();
    }
}
