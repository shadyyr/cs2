/* COP 3503C Assignment 2 
This program is written by: Shade Rahman */

import java.util.*;

public class Main {
    //variable initilizations
    public static final Scanner myScan = new Scanner(System.in);
    static int M;
    static int N;
    static int S;
    
    public static void main(String[] args) {
        Main board = new Main();
        //collect rows, columns, and words to find
        M = myScan.nextInt();; //num of rows
        N = myScan.nextInt();; //num of columns
        S = myScan.nextInt();; //num of words we need to find

        //create initial matrix filled with user input chars
        char matrix[][] = new char[M][N];
        board.fill(matrix, M, N);

        board.solve(matrix);

        //[DEBUG]!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!!
        for(char x[] : matrix){
            System.out.println(x);
        }
        board.printSolution(matrix);

    }

    void fill(char matrix[][], int M, int N){
        //go through every row
        for(int i = 0; i < M; i++){
            //go through every column within said row
            for(int j = 0; j < N; j++){
                matrix[i][j] = myScan.next().charAt(0); //parse
            }
            myScan.nextLine(); //consumes newline
        }
    }

    boolean solve(char matrix[][]){
        char sol[][] = new char[M][N];

        return true;
    }

    void printSolution(char sol[][]){
        for(int i = 0; i < M; i++){
            System.out.print("[");
            for(int j = 0; j < N; j++){
                if(j == N - 1){
                    System.out.print(sol[i][j]);    //last char of row, dont print ", "
                }
                else{
                    System.out.print(sol[i][j] + ", ");
                }
            }
            System.out.println("]");
        }
    }
}
