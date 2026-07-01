class Students {
    int regno;
    String name;
    String address;
    String mobile;
    int m1,m2,m3;

    void setDetails(int rno, String std_name, String std_address, String std_mobile, int std_m1, int std_m2, int std_m3) {
        this.regno = rno;
        this.name = std_name;
        this.address = std_address;
        this.mobile = std_mobile;
        this.m1 = std_m1;
        this.m2 = std_m2;
        this.m3 = std_m3;
    }

    void getDetailpublics() {
        System.out.println("RegNo:"+this.regno);
        System.out.println("Name:"+this.name);
        System.out.println("Address:"+this.address);
        System.out.println("Mobile:"+this.mobile);
        System.out.println("Total:"+this.total());
        System.out.println("Avg:"+this.avg());
    }

    

    int total () {
        int total =  this.m1+this.m2+this.m3;
        return total; 
    }

    float avg () {
        float avg = total() / 3;
        return avg;
    }
}


 class Person {
    public static void main(String[] args) {
        Students student1 = new Students();
        Students student2 = new Students();

        student1.setDetails(1, "asai", "123, tirunelveli", "9972935543", 50, 60, 70);
        System.out.println("Student1 name:" + student1.name);
        System.out.println("Student1 Mobile:" + student1.mobile);
        System.out.println("Student1 Total:"+ student1.total());
        

        student2.setDetails(2, "Raja", "123, KTC NAGAR", "9972935543", 60, 60, 70);
        System.out.println("Student 2 Total:"+ student2.total());
        System.out.println("Student 2 name:"+ student2.name);
        
    }
}

