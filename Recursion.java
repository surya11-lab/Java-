import java.util.List;
import java.util.ArrayList;

class Category {
    int id;
    String name;
    List<Category> categories;

    Category(int id, String name, List<Category> categories){
        this.id=id;
        this.name=name;
        this.categories = categories;
    }
}

public class Recursion {
    public static void main(String[] args) {
        
        List<Category> sareesSubCategories = new ArrayList<>();
        sareesSubCategories.add(new Category(15, "Silk Sarees", null));
        sareesSubCategories.add(new Category(16, "Cotton Sarees", null));

        List<Category> womensSubCategories = new ArrayList<>();
        womensSubCategories.add(new Category(9, "Sarees", sareesSubCategories));
        womensSubCategories.add(new Category(10, "Chudidhar", null));

        List<Category> mensSubCategories = new ArrayList<>();
        mensSubCategories.add(new Category(11, "Pant", null));
        mensSubCategories.add(new Category(12, "Shirts", null));
        mensSubCategories.add(new Category(13, "Trousers", null));
        
        Category womens = new Category(3, "Womens", womensSubCategories);
        Category mens = new Category(4, "Mens", mensSubCategories);
        Category kids = new Category(5, "Kids", null);

        List<Category> dressSubCategories = new ArrayList<>();
        dressSubCategories.add(womens);
        dressSubCategories.add(mens);
        dressSubCategories.add(kids);

        
        List<Category> elecSubCategories = new ArrayList<>();
        elecSubCategories.add(new Category(6, "Mobiles", null));
        elecSubCategories.add(new Category(7, "Tv", null));
        elecSubCategories.add(new Category(8, "Home appliances", null));

        
        List<Category> categories = new ArrayList<>();
        Category category1 = new Category(1, "Dresses", dressSubCategories);
        Category category2 = new Category(2, "Electronics", elecSubCategories);
        Category category3 = new Category(14, "Furnitures", null);
        
        categories.add(category1);
        categories.add(category2);
        categories.add(category3);

        // for(Category category:categories) {
        //     System.out.println(category.name);
        //     //System.out.println(category.categories);
        //     if(category.categories !=null) {
        //         for(Category subCategory:category.categories) {
        //             System.out.println("--"+subCategory.name);
        //             if(subCategory.categories!=null) {
        //                 for(Category subSubCategory: subCategory.categories) {
        //                     System.out.println("----"+subSubCategory.name);
        //                 }
        //             }
        //         }
        //     }

        // }

        printCategory(categories, 1);

    }

    static void printCategory(List<Category> categories, int level) {
        for(Category category:categories) {
             for(int i=0;i<level;i++) {
                System.out.print("--");
            }
             System.out.print(category.name+"\n");
             if(category.categories !=null) {
                printCategory(category.categories, level+1);
             }
        }
    }
}
