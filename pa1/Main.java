/* COP 3503C Assignment 1
This program is written by: Shade Rahman */

//package imports
import java.util.*;

public class Main {
    private static final Scanner myScan = new Scanner(System.in);
    public static void main(String args[]){
        //variable initializations
        int k = -1; //num of test cases
        int sorted_status = -1;
        int n = -1; //size of array
        int T = -1; //num of points in game card

        //find number of test cases
        k = myScan.nextInt();
        myScan.nextLine(); //grabs '\n'

        Pair test_cases[] = new Pair[k];    //this array holds the output that each test case gets
        //find the pair for each test case we have
        for(int i = 0; i < k; i++){
            test_cases[i] = findPair(sorted_status, n, T);
        }

        //print output
        int test_case_counter = 1;
        for(Pair i : test_cases){
            System.out.print("Test case#" + test_case_counter + ": ");

            //pair (0, 0)
            if((i.getNum_1() == 0) && (i.getNum_2() == 0)){
                System.out.println("No way you can spend exactly " + i.getT() + " points.");
            }
            //any other valid pair
            else{
                System.out.println("Spend " + i.getT() + " points by playing the games with " + i.getNum_1() + " points and " + i.getNum_2() + " points.");
            }
            test_case_counter++;
        }

        /*
        //output message
        int test_case_counter = 1;
        System.out.print("Test case#" + test_case_counter + ": ");
        //no valid pairs
        if((output.getNum_1() == 0) && (output.getNum_2() == 0)){
            System.out.println("No way you can spend exactly " + T + "points.");
        }
        //valid pair found
        else{
            System.out.println("Spend " + T + " points by playing games with " + output.getNum_1() + " points and " + output.getNum_2() + " points.");
        }

        /*
        //[DEBUG]
        System.out.println("pair debug: (" + output.getNum_1() + ", " + output.getNum_2() + ")");
        System.out.println("variables debug: " + k + " " + sorted_status + " " + n + " " + T);
        System.out.print("array debug: ");
        for (int g: A){
            System.out.print(g);
        }
        */
    }
    
    public static Pair findPair(int sorted_status, int n, int T){
        //parse through first two integers from test case line 1
        sorted_status = myScan.nextInt();
        n = myScan.nextInt();

        //create an array of size n
        int A[] = new int[n];

        //fill up the array with the rest of the integers from case line 1
        for(int j = -n; j != 0; j++){
            A[j+n] = myScan.nextInt();
        }
        myScan.nextLine();  //end of case line 1, so grab '\n'

        //parse through test case line 2
        T = myScan.nextInt();
        myScan.nextLine();  //end of case line 2, so grab '\n'

        //Pair object, will hold the output of the getCandidatePair methods
        Pair output = new Pair();

        //start finding pair
        //determine whether to use sorted or unsorted method, store in output variable
        if(sorted_status == 1){         //sorted method
            output = getCandidatePair(A, T);
        }
        else if(sorted_status == 0){    //unsorted method
            output = getCandidatePairUnsorted(A, T);
        }

        //make sure num_1 < num_2
        if(output.getNum_1() > output.getNum_2()){
            output = swapNums(output);
        }

        output.setSorted_status(sorted_status);
        output.setN(n);
        output.setT(T);

        return output;
    }

    //swap num_1 and num_2 in a pair
    public static Pair swapNums(Pair i){
        int temp = i.getNum_1();
        i.setNum_1(i.getNum_2());
        i.setNum_2(temp);
        return i;
    }

    //find pair in sorted array
    public static Pair getCandidatePair(int A[], int target){
        //pair object, will return at the end
        Pair pair = new Pair();

        //initialize two trackers
        int i = 0, j = (A.length - 1); //i is at the start of the list, j is at the end of the list

        //go through entire array
        while(i < j){
            //skip if theyre at the same index
            if(i == j){
                i++;
                continue;
            }
            //no pair match found, decide which tracker to move
            if(A[i] + A[j] != target){
                //increase sum to get closer to target
                if(A[i] + A[j] < target){
                    i++;
                }
                //decrease sum to get closer to target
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

        /*
        //[DEBUG]
        System.out.print("hash debug: ");
        for(int i = 0; i < A.length; i++){
            System.out.print(A_hash.get(i));
        }
        System.out.println();
        */
        
        return pair;
    }
}

class Pair{
    //variable initializations
    private int num_1;
    private int num_2;
    private int sorted_status;
    private int n;
    private int T;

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
    
    public int getSorted_status() {
        return sorted_status;
    }

    public void setSorted_status(int sorted_status) {
        this.sorted_status = sorted_status;
    }

    public int getN() {
        return n;
    }

    public void setN(int n) {
        this.n = n;
    }

    public int getT() {
        return T;
    }

    public void setT(int t) {
        this.T = t;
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
