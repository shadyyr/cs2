        /* COP 3503C Assignment 6
This program is written by: Shade Rahman */

import java.util.*;

public class Main{
    public static final Scanner myScan = new Scanner(System.in);
    public static int n = myScan.nextInt(); //num of students in each row
    public static int[][] p = new int[2][n]; //problems solved by students in 1st and 2nd row
    public static void main(String[] args) {
        //read each row's n score
        for(int r = 0; r < 2; r++){
            for(int i = 0; i < n; i++){
                p[r][i] = myScan.nextInt();
            }
        }

    }
}