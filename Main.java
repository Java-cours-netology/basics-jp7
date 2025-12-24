import java.util.Random;
import java.util.Scanner;

public class Main {
    public static final int SIZE = 8;

    public static void main(String[] args) {
        int[][] matrix = new int[SIZE][SIZE];
        fillMatrix(matrix);
        printMatrix(matrix);

        Scanner scanner = new Scanner(System.in);
        boolean flag = false;
        int step = 0;
        while (!flag) {
            System.out.print("\nВведите угол поворота, с которым\nбудет " +
                    "отображено текущее изображение (90, 180, 270): ");
            String answer = scanner.nextLine();
            int angle = Integer.parseInt(answer);
            flag = true;

            switch (angle){
                case 90:
                    step = 1;
                    break;
                case 180:
                    step = 2;
                    break;
                case 270:
                    step = 3;
                    break;
                default:
                    System.out.println("Ошибка ввода - попробуйте ещё раз!");
                    flag = false;
            }
        }

        turnMatrix(matrix, step);
        System.out.println("\nКонечный результат:");
        printMatrix(matrix);
    }

    public static void fillMatrix(int[][] matrix){
        Random random = new Random();

        for (int i = 0; i < SIZE; ++i){
            for (int j = 0; j < SIZE; ++j){
                matrix[i][j] = random.nextInt(256);
            }
        }
    }

    public static void printMatrix(int[][] matrix){
        for (int i = 0; i < SIZE; ++i){
            for (int j = 0; j < SIZE; ++j){
                System.out.format("%4d", matrix[i][j]);
            }
            System.out.println();
        }
    }

    public static void turnMatrix(int[][] matrix, int step){
        int iterCount = SIZE/2;

        for (int i = 0; i < iterCount; ++i){
            int edge = (SIZE - 2*i - 1);
            for (int k = 0; k < step; ++k){
                for (int j = 0; j < edge; ++j) {
                    int lastCell = matrix[SIZE - i - j - 1][i];
                    int tempCell = matrix[i][i + j];
                    matrix[i][i + j] = lastCell;
                    lastCell = tempCell;

                    tempCell = matrix[j + i][SIZE - i - 1];
                    matrix[j + i][SIZE - i - 1] = lastCell;
                    lastCell = tempCell;

                    tempCell = matrix[SIZE - i - 1][SIZE - i - j - 1];
                    matrix[SIZE - i - 1][SIZE - i - j - 1] = lastCell;
                    matrix[SIZE - i - j - 1][i] = tempCell;
                }
            }
        }
    }
}