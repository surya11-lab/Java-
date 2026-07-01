public class Person1 {
    String name;
    String address;
    int age;

    Person1(String name, int age, String address) {
        this.name = name;
        this.age = age;
        this.address = address;
    }

    void getDetails() {
        System.out.println(this.name);
        System.out.println(this.age);
        System.out.println(this.address);
    }
}

class Student extends Person1 {
    int rollno;
    int m1, m2, m3;

    Student(String name, int age, String address, int rollno, int m1, int m2, int m3) {
        super(name, age, address);

        this.rollno = rollno;
        this.m1 = m1;
        this.m2 = m2;
        this.m3 = m3;
    }

    void displayDetails() {

        super.getDetails();
        System.out.println(this.rollno);
        System.out.println(this.m1);
        System.out.println(this.m2);
    }
}

class Faculty extends Person1{
    String dept;
    int salary;

    Faculty(String name, int age, String address, String dept, int salary) {
        super(name, age, address);
        this.dept = dept;
        this.salary = salary;
    }

     void displayDetails() {
            
        super.getDetails();
        System.out.println(this.dept);
        System.out.println(this.salary);
    }
}

class Inheritance1 {
    public static void main(String[] args) {
        System.out.println("Welcome");
        Person1 p1 = new Person1("Asai", 30, "4353, adasda");
        Student s1 = new Student("Asai", 30, "4353, adasda", 1, 50, 60, 70);
        Student s2 = new Student("Raja", 25, "'1233, adasda", 1, 70, 80, 70);
        Faculty f1 = new Faculty("Padma", 45, "13434 wefwrw", "CSE", 30000);
        
        s1.displayDetails();
        s2.displayDetails();
        f1.displayDetails();    
    }
}
