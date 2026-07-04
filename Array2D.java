public class Array2D {
	public static void main(String[] args) {

        int r1 = 2, c1 = 3;
        int r2 = 3, c2 = 2;
        int[][] m1 = { {3,-2,5}, {3,0,4} };
        int[][] m2 = { {2,3}, {-9,0}, {0,4} };
        int rows = m1.length, cols = m2[0].length, common = m2.length;
        int[][] product = new int[rows][cols];

        for(int i=0; i<rows; i++) {
            for(int j=0; j<cols; j++) {
                for(int k=0; k<common; k++) {
                    product[i][j] += m1[i][k] * m2[k][j];

                }
            }
        }
        for(int[] row:product) {
            for(int column:row) {
                System.out.print(column + "    ");
            }
        System.out.println();
        }
    }
}