/* COP 3503C Assignment 2 
This program is written by: Shade Rahman */

import java.util.*;

public class Main {
    //variable initializations
    public static final Scanner myScan = new Scanner(System.in);
    static int M;
    static int N;
    static int S;
    
    public static void main(String[] args) {
        Main board = new Main();
        //collect rows, columns, and words to find
        M = myScan.nextInt(); //num of rows
        N = myScan.nextInt(); //num of columns
        S = myScan.nextInt(); //num of words we need to find
        //consume newline if there is one
        if(myScan.hasNextLine()){
            myScan.nextLine();
        }

        //create initial matrix filled with user input chars
        char matrix[][] = new char[M][N];
        board.fill(matrix, M, N);

        //collect all the words we need to find in the matrix
        String[] words = new String[S];
        for(int i = 0; i < S; i++){
            words[i] = myScan.next();
        }

        //go through every word, see if theres a solution in the matrix
        for(int i = 0; i < S; i++){
            board.solve(matrix, words[i]);
            System.out.println();
        }
    }

    //fills matrix with given inputs
    void fill(char matrix[][], int M, int N){
        //go through every row
        for(int i = 0; i < M; i++){
            //go through every column within said row
            for(int j = 0; j < N; j++){
                matrix[i][j] = myScan.next().charAt(0); //parse
            }
            if(myScan.hasNextLine()){
                myScan.nextLine();
            }
        }
    }

    //wrapper function
    boolean solve(char matrix[][], String word){
        //sol will hold solution, default to all empty fields
        char sol[][] = new char[M][N];
        for(char row[] : sol){
            Arrays.fill(row, ' ');
        }

        System.out.println("Looking for " + word);

        //check every cell as a starting point for the given word
        for(int i = 0; i < M; i++){
            for(int j = 0; j < N; j++){
                //start checking for word, print and return if successful
                if(solveUtil(matrix, i, j, word, 0, sol) == true){
                    printSolution(sol);
                    return true;
                }
            }
        }

        //word not found, all spots in matrix failed
        System.out.println(word + " not found!");
        return false;
    }

    //recursive function used in solve()
    boolean solveUtil(char matrix[][], int x, int y, String word, int z, char sol[][]){
        //found entire word (base case)
        if(z == word.length()){
            return true;
        }

        //check to see if pos is in valid spot
        if(isSafe(matrix, x, y) == true){
            //is current block already on solution path?
            if(sol[x][y] != ' '){
                return false;
            }

            //mark current position as part of solution path if char at current pos is the char we're looking for
            if(matrix[x][y] == word.charAt(z)){
                sol[x][y] = word.charAt(z);
            }
            else{
                return false;
            }

            //move onto next char, try each direction
            //move right
            if(solveUtil(matrix, x, y+1, word, z+1, sol) == true){
                return true;
            }
            //move left
            if(solveUtil(matrix, x, y-1, word, z+1, sol) == true){
                return true;
            }
            //move down
            if(solveUtil(matrix, x+1, y, word, z+1, sol) == true){
                return true;
            }
            //move up
            if(solveUtil(matrix, x-1, y, word, z+1, sol) == true){
                return true;
            }
            //move to top-right diagonal
            if(solveUtil(matrix, x-1, y+1, word, z+1, sol) == true){
                return true;
            }
            //move to bottom-left diagonal
            if(solveUtil(matrix, x+1, y-1, word, z+1, sol) == true){
                return true;
            }
            //move to top-left diagonal
            if(solveUtil(matrix, x-1, y-1, word, z+1, sol) == true){
                return true;
            }
            //move to bottom-right diagonal
            if(solveUtil(matrix, x+1, y+1, word, z+1, sol) == true){
                return true;
            }

            //nothing worked, so unmark and backtrack
            sol[x][y] = ' ';
            return false;
        }
        return false;
    }

    //make sure we're in valid coordinates within the board
    boolean isSafe(char matrix[][], int x, int y){
        if((x >= 0 && x < M) && (y >= 0 && y < N)){
            return true;
        }
        return false;
    }

    //print board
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
