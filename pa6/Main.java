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

        //dp[r][i] = best total ending in row r at student i or earlier
        long[][] dp = new long[2][n];

        //when only 0th student available
        dp[0][0] = p[0][0];
        dp[1][0] = p[1][0];

        //skip student i or take and add to best group ending in other row
        for(int i = 1; i < n; i++){
            dp[0][i] = Math.max(dp[0][i-1], p[0][i] + dp[1][i-1]);
            dp[1][i] = Math.max(dp[1][i-1], p[1][i] + dp[0][i-1]);
        }

        //best group ends at either row at last student
        System.out.println(Math.max(dp[0][n-1], dp[1][n-1]));
    }
}