import java.util.List;
import java.util.ArrayList;

class Category  { 
 
    int id;
    String name;
    List <Category> categories;


    Category(int id, String name, List<Category>categories){
        this.id = id;
        this.name = name;
        this.categories = categories;

    }
}

public class Recursion3 {
    public static void main(String[] args) {

        List<Category> AIstudcategories = new ArrayList<>();
        AIstudcategories.add(new Category(5,"Ana",null ));
        AIstudcategories.add(new Category(6,"Emily",null ));
        AIstudcategories.add(new Category(7,"Brad",null ));
        AIstudcategories.add(new Category(8,"Andrew",null ));
        
        List<Category> CSEstudcategories = new ArrayList<>();
        CSEstudcategories.add(new Category(9,"Jennifer", null));
        CSEstudcategories.add(new Category(10,"Jake", null));
        CSEstudcategories.add(new Category(11,"Ryan", null));

        List<Category> ITstudcategories = new ArrayList<>();
        ITstudcategories.add(new Category(12, "Gosling", null));
        ITstudcategories.add(new Category(13, "Tom", null));
        ITstudcategories.add(new Category(14, "Reynolds", null));

        List<Category> MECHstudcategories = new ArrayList<>();
        MECHstudcategories.add(new Category(15,"Cillian", null));
        MECHstudcategories.add(new Category(16,"Christopher", null));
        MECHstudcategories.add(new Category(17,"Tony", null));
        

        List <Category> categories = new ArrayList<>();
        Category department1 = new Category(1,"AI&DS", AIstudcategories );
        Category department2 = new Category(2,"CSE", CSEstudcategories);
        Category department3 = new Category(3,"IT",ITstudcategories);
        Category department4 = new Category(4,"BIO",MECHstudcategories);
        
        categories.add(department1);
        categories.add(department2);
        categories.add(department3);
        categories.add(department4);

        printCategory(categories,1);

    }

    static void printCategory(List<Category> categories, int level){
        for(Category categ : categories){

            for(int i=1; i<level;i++) {
                System.out.print(">>");
            }
            System.out.print(categ.name+"\n");

            if(categ.categories !=null){
                printCategory(categ.categories,level+1);
            }
        }
    }
}
