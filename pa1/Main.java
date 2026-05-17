/* COP 3503C Assignment 1
This program is written by: Shade Rahman */

//package imports
import java.util.*;

public class Main {
    public static void main(String args[]){
        //variable initializations
        int k = -1; //num of test cases
        int sorted_status = -1;
        int n = -1; //size of array
        int T = -1; //num of points in game card
        Scanner myScan = new Scanner(System.in);

        //find number of test cases
        k = myScan.nextInt();
        myScan.nextLine(); //grabs '\n'

        //parse through each test case, each test case has two lines
        for(int i = 2*k; i != 0; i-= 2){
            //parse through test case line 1
            sorted_status = myScan.nextInt();
            n = myScan.nextInt();
            myScan.nextLine(); //grabs '\n'

            //parse through test case line 2
            T = myScan.nextInt();
            myScan.nextLine(); //grabs '\n'

            //[DEBUG] check values to see if scanner is working
            System.out.println(k + " " + sorted_status + " " + n + " " + T);
        }

    }
}
