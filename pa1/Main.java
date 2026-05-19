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
        for(int i = 2*k; i != 0; i -= 2){
            //parse through first two integers from test case line 1
            sorted_status = myScan.nextInt();
            n = myScan.nextInt();

            //create an array of size n
            int A[] = new int[n];

            //fill up the array with the rest of the integers from case line 1
            for(int j = -n; j != 0; j++){
                A[j+n] = myScan.nextInt();
            }
            myScan.nextLine(); //end of case line 1, so grab '\n'

            //parse through the last integer from test case line 2
            T = myScan.nextInt();
            myScan.nextLine(); //end of case line 2, so grab '\n'

            //Pair object, will hold the output of the getCandidatePair methods
            Pair output = new Pair();

            //determine whether to use sorted or unsorted method
            if(sorted_status == 1){         //sorted method
                output = getCandidatePair(A, T);
            }
            else if(sorted_status == 0){    //unsorted method
                output = getCandidatePairUnsorted(A, T);
            }

            //[DEBUG]
            System.out.println("pair debug: (" + output.getNum_1() + ", " + output.getNum_2() + ")");
            System.out.println("variables debug: " + k + " " + sorted_status + " " + n + " " + T);
            System.out.print("array debug: ");
            for (int g: A){
                System.out.print(g);
            }
        }

    }

    //find pair in sorted array
    public static Pair getCandidatePair(int A[], int target){
        //pair object, will return at the end
        Pair pair = new Pair();

        //initialize two trackers
        int i = 0, j = (A.length - 1); //i is at the start of the list, j is at the end of the list

        //go through entire array
        while((i < A.length) && (j > -1)){
            //skip if theyre at the same index
            if(i == j){
                i++;
                continue;
            }
            //no pair match found, decide which tracker to move
            if(A[i] + A[j] != target){
                if(A[i] < A[j]){
                    i++;
                }
                else{
                    j--;
                }
            }
            //pair match found, use class Pair setters to put values into Pair object
            else{
                pair.setNum_1(A[i]);
                pair.setNum_2(A[j]);
                break;  //dont need to check anymore values
            }
        }

        //went through entire array and didn't find a match, then pair == (0, 0)
        if ((i == A.length || j == -1) && (pair.getNum_1() == -1)){
            pair.setNum_1(0);
            pair.setNum_2(0);
        }

        return pair;
    }

    //find pair in unsorted array
    public static Pair getCandidatePairUnsorted(int A[], int target){
        //pair object, will return at the end
        Pair pair = new Pair();

        //create a new hashmap and put all values from A[] into it
        HashMap<Integer, Integer> A_hash = new HashMap<>();
        for(int i = 0; i < A.length; i++){
            A_hash.put(i, A[i]);
        }

        //go through entire hashmap
        for(int i = 0; i < A_hash.size(); i++){
            //given the num at current index, find the num (complement) needed to equal target
            int complement = target - A_hash.get(i);
            //complement found within hashmap
            if(A_hash.containsValue(complement)){
                pair.setNum_1(A_hash.get(i));
                pair.setNum_2(complement);
                break;  //dont need to check anymore values
            }
        }

        //went through entire hashmap and didn't find a match, then pair == (0, 0)
        if(pair.getNum_1() == -1){
            pair.setNum_1(0);
            pair.setNum_2(0);
        }

        //[DEBUG]
        System.out.print("hash debug: ");
        for(int i = 0; i < A.length; i++){
            System.out.print(A_hash.get(i));
        }
        System.out.println();
        
        return pair;
    }
}

class Pair{
    //variable initializations
    private int num_1;
    private int num_2;

    //getters and setters
    public int getNum_1() {
        return num_1;
    }

    public void setNum_1(int num_1) {
        this.num_1 = num_1;
    }

    public int getNum_2() {
        return num_2;
    }

    public void setNum_2(int num_2) {
        this.num_2 = num_2;
    }

    //constructors
    public Pair(){
        num_1 = -1;
        num_2 = -1;
    }

    public Pair(int num_1, int num_2){
        this.num_1 = num_1;
        this.num_2 = num_2;
    }
}
