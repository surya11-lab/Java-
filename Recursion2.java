import java.util.List;
import java.util.ArrayList;

class Electro {
    int id;
    String name;
    List <Object> categories;

    Electro(int id, String name, List<Object> categories) {
        this.id=id;
        this.name=name;
        this.categories=categories;
    }
}

public class Recursion2 {
    public static void main(String[] args) {
        
        List<Object> Mencategories = new ArrayList<>();                         //6
        Mencategories.add(new Electro(14, "Shirts", null ));
        Mencategories.add(new Electro(15, "Pants", null ));

        List<Object> SareesSubCategories = new ArrayList<>();                    //7
        SareesSubCategories.add(new Electro (18, "Silk Saress", null));
        SareesSubCategories.add(new Electro(19, "Cotton Saress", null));


        List<Object> Womencategories = new ArrayList<>();                        //8
        Womencategories.add(new Electro(16, "Sarees", SareesSubCategories ));
        Womencategories.add(new Electro(17, "Chudidhar", null ));

        List<Object> Dressescategories = new ArrayList<>();                      //5
        Dressescategories.add(new Electro(12, "Mens", Mencategories));
        Dressescategories.add(new Electro(13, "Womens", Womencategories));
        
        List<Object> Audcategories = new ArrayList<>();                          //3
        Audcategories.add(new Electro(6,"Bluetooth headphones",null ));
        Audcategories.add(new Electro(7,"wired headphones",null ));
        Audcategories.add(new Electro(8,"Speakers",null ));
        
        List<Object>Lapcategories = new ArrayList<>();                           //4
        Lapcategories.add(new Electro(9, "MSI", null));
        Lapcategories.add(new Electro(10, "acer", null));
        Lapcategories.add(new Electro(11, "Lenovo", null));

        List<Object> Electrocategories = new ArrayList<>();                      //2
        Electrocategories.add(new Electro(4,"Audio devices",Audcategories));
        Electrocategories.add(new Electro(5,"laptops ",Lapcategories));
        
        
        List<Object> categories = new ArrayList<>();
        Object category1 = new Electro(1,"Electronics",Electrocategories);       //1
        Object category2 = new Electro(2,"Dresses",Dressescategories);
        Object category3 = new Electro(3,"Furnitures",null);
        
        categories.add(category1);
        categories.add(category2);
        categories.add(category3);
    
        printElectro(categories, 1);

    }    


    static void printElectro(List<Object> categories , int level){
        for (Object obj : categories) {
            Electro electro = (Electro) obj;
            for(int i=1;i<level;i++){
                System.out.print(">>");
            }
            System.out.println(electro.name);
            if (electro.categories != null) {
                printElectro(electro.categories, level + 1);
            }
        }
    }
}