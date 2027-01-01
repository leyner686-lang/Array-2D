public class Matrices3x3 {

    public static void main(String[] args) {
        int [] [] matrix = new int [3] [3];
        
        matrix [0][0] = 1;
        matrix [0][1] = 2;
        matrix [0][2] = 3;
        
         matrix [1][0] = 4;
        matrix [1][1] = 5;
        matrix [1][2] = 6;
        
         matrix [2][0] = 8;
        matrix [2][1] = 8;
        matrix [2][2] = 9;
        
        System.out.println("Matriz original");
        for (int i=0; i<3; i++) {
            System.out.println();
            for (int j=0; j<3; j++) {
                System.out.print(matrix[i][j] + " ");
            }
        }
        System.out.println();
        
        System.out.println("\nMatriz Transpuesta ");
        for (int i=0; i<3; i++) {
            System.out.println();
            for (int j=0; j<3; j++) {
                System.out.print(matrix[j][i] + " ");
            }
        }
        
        System.out.println();
        
    }
    
}
