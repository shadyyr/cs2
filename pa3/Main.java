/* 
                Summer 26 
        COP 3503C Assignment 3 
This program is written by: Shade Rahman*/ 

import java.util.*;

public class Main {
    public static final Scanner myScan = new Scanner(System.in);
    public static void main(String[] args) {
        int n = myScan.nextInt(); //num of computers in enemy network
        int m = myScan.nextInt(); //num of connections between pairs of computers in enemy network
        int d = myScan.nextInt(); //num of connections that will be destroyed
        //consume newline if there is one
        if(myScan.hasNextLine()){
            myScan.nextLine();
        }
    }    
}
