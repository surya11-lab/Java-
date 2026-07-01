public class ExceptionEx {
    public static void main(String[] args) {
        try {
            int[] numbers = new int[3];
            numbers[0] = 1;
            numbers[1] = 2;
            numbers[2] = 3;

            System.out.println("Numbers in 2 nd index:"+ numbers[3]);
            
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println(e);
        }
    }
}
