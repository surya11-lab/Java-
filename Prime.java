public class Prime {
     public static void main(String[] args) {
         
         
         for(int n=2;n<=100;n++) {
             boolean primeNum = true;

            for (int i=2;i<=n/2;i++) {
                if(n%i==0) {
                    primeNum = false;
                    break;
                }
            }
            if(primeNum) {
                System.out.println(n+"");
            }
        }
     }
}