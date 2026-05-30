import java.util.*;

public class Main {
    public static final Scanner myScan = new Scanner(System.in);
    public static void main(String[] args) {
        int N = myScan.nextInt();
        MagicSquare ms = new MagicSquare(N);

        System.out.println("N = " + N);
        ms.solve(0, 0);
    }
}

class MagicSquare{
    //variable initializations
    private int[][] square;
    private boolean[] placeable;
    private int totalSquares;
    private int magicConstant;

    public MagicSquare(int N){
        //ensure n > 2
        if(N < 2){
            System.out.println("N must be greater than 2");
            System.exit(1);
        }

        //setting up the variables/square
        square = new int[N][N]; 
        magicConstant = (N * ((N * N) + 1)) / 2;
        totalSquares = N * N;
        placeable = new boolean[totalSquares];
        for(int i = 0; i < totalSquares; i++){
            placeable[i] = true;
        }
    }

    private boolean validSquare(){
        //check each row
        for(int i = 0; i < square.length; i++){
            int test = 0;
            for(int j = 0; j < square[i].length; j++){
                test = test + square[i][j];
                if(square[i][j] == 0){
                    return false;
                }
            }
            if(test != magicConstant){
                return false;
            }
        }

        //check each column
        for(int j = 0; j < square.length; j++){
            int test = 0;
            for(int i = 0; i < square[j].length; i++){
                test = test + square[i][j];
                if(square[i][j] == 0){
                    return false;
                }
            }
            if(test != magicConstant){
                return false;
            }
        }

        //check lhs diagonal
        int test = 0;
        for(int i = 0; i < square.length; i++){
            test = test + square[i][i];
            if(square[i][i] == 0){
                return false;
            }
        }
        if(test != magicConstant){
            return false;
        }

        //check rhs diagonal
        test = 0;
        for(int i = 0, j = square.length - 1; i < square.length && j > -1; i++, j--){
            test = test + square[i][j];
            if(square[i][j] == 0){
                return false;
            }
        }
        if(test != magicConstant){
            return false;
        }

        //passed every check, square is valid
        return true;
    }

    private void printSquare(){
        System.out.println("Done!!");
        for(int[] rows : square){
            System.out.println(Arrays.toString(rows));
        }
    }

    public void solve(int row, int column){
        //base case, rows are filled
        if(row == square.length){
            if(validSquare()){
                printSquare();
            }
            return;
        }

        //try to place nums 1 - N^2 in square
        for(int i = 0;  i < totalSquares; i++){
            if(placeable[i]){
                square[row][column] = i + 1;
                placeable[i] = false;

                //find next position
                int nextColumn = column + 1;
                int nextRow = row;
                if(nextColumn == square.length){
                    nextRow++;
                    nextColumn = 0;
                }

                //backtrack
                solve(nextRow, nextColumn);

                //try next number
                square[row][column] = 0;
                placeable[i] = true;
            }
        }
    }
}
