class Workers {

    String name;
    int age;
    String position;
    int salary;
    String[] skills= new String[3];
    String message;

    Workers(String message) {
        this.message = message;
    }

    void setDetails(String emp_Name, int emp_Age, String emp_Position, int emp_Salary, String[] emp_Skills) {
        this.name = emp_Name;
        this.age = emp_Age;
        this.position = emp_Position;
        this.salary = emp_Salary;
        this.skills = emp_Skills;
    }

    void getdetails() {
        System.out.println("Name:" + this.message+ " "+this.name);
        System.out.println("Age:"+this.age);
        System.out.println("Position:"+this.position);
        System.out.println("Salary:"+this.salary);
        System.out.println("Skills:"+this.skills[0]+"," + this.skills[1] + "," + this.skills[2]);
    }

}

public class Employee {
    public static void main(String[] args) {

        String[] skills1 = {"Java", "python", "type writting"};
        String[] skills2 = {"Java", "C++", "Python"};
        Workers worker1 = new Workers("Hi"); 
        Workers worker2 = new Workers("Hello");


        worker1.setDetails("Surya", 19, "TL", 40000, skills1);
        worker2.setDetails("Santhosh", 19, "Developer", 40000, skills2);

        worker1.getdetails();
        worker2.getdetails();


    }
    
}
