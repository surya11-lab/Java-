public class Matrixadd {
    
    public static void main(String[] args) {
        
        int[][] firstMatrix = { {1, 5, -7}, {6, 7, 3} };
        int[][] secondMatrix = { {11, 8, 3}, {-10, 3, 5} };

        
        int rows = firstMatrix.length;
        int columns = firstMatrix[0].length;

        int[][] sumMatrix = new int[rows][columns];

       
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                sumMatrix[i][j] = firstMatrix[i][j] + secondMatrix[i][j];
            }
        }

        System.out.println("Sum of the matrices:");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < columns; j++) {
                System.out.print(sumMatrix[i][j] + " ");
            }
            System.out.println(); 
        }
    }
}

