class Customer {
    String name;
    String mobile;
    String carModel;

    Customer(String name, String mobile, String carModel) {
        this.name = name;
        this.mobile = mobile;
        this.carModel = carModel;
    }

    void getdetails() {
        System.out.println(this.name);
        System.out.println(this.mobile);
        System.out.println(this.carModel);
    }
}

class Worker extends Customer{
    String emp_Name;
    String sold_Model;
    int emp_Id;


    Worker(String name, String mobile, String carModel,String emp_Name, String sold_Model, int emp_Id){
        super(emp_Name, mobile, carModel);

        this.emp_Name = emp_Name;
        this.sold_Model = sold_Model;
        this.emp_Id = emp_Id;
    }

    void getdetails(){

        super.getdetails();
        System.out.println(this.emp_Name);
        System.out.println(this.sold_Model);
        System.out.println(this.emp_Id);;


    }
}


public class Car {
    public static void main(String[] args) {
      
        //Customer c1 = new Customer("Surya", "790445355", "Toyoto");
        Worker w1 = new Worker("Surya", "790445355", "Toyoto", "sam", "Toyoto", 12345);
     
        //c1.getdetails();
        w1.getdetails();
       
    }
}
