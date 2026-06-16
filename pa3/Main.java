/* 
                Summer 26 
        COP 3503C Assignment 3 
This program is written by: Shade Rahman*/ 

import java.util.*;

public class Main {
    public static int n; //num of computers in enemy network
    public static int m; //num of connections between pairs of computers in enemy network\
    public static int d; //num of connections that will be destroyed
    public static ArrayList[] graph; //list of computers and their connections
    public static int[] destroyList; //list of connections to destroy
    public static final Scanner myScan = new Scanner(System.in);
    public static void main(String[] args) {
        //read input
        n = myScan.nextInt();
        m = myScan.nextInt();
        d = myScan.nextInt();

        //consume newline if there is one
        if(myScan.hasNextLine()){
            myScan.nextLine();
        }

        //create an empty arraylist for each computer
        graph = new ArrayList[n];
        for(int i = 0; i < n; i++){
            graph[i] = new ArrayList<Integer>();
        }

        //read all m lines of input, add to graph list
        for(int i = 0; i < m; i++){
            int n1 = myScan.nextInt() - 1; //adjust for the first pos being 1
            int n2 = myScan.nextInt() - 1;
            graph[n1].add(n2);
            graph[n2].add(n1);
        }

        //read what connections we have to destroy, add to destroy list
        destroyList = new int[d];
        for(int i = 0; i < d; i++){
            destroyList[i] = myScan.nextInt() - 1;
        }


    }
}

class djset{
    private pair[] parents;

    //initial state of disjoint set of n elements
    public dset(int n){
        //all nodes start off as leaf nodes
        parents = new pair[n];
        for(int i = 0; i < n; i++){
            parents[i] = new pair(i, 0);
        }
    }

    //return root node of tree storing id
    public int find(int id){
        if(id == parents[id].getID()){
            return id;
        }

        int res = find(parents[id].getID());

        if(res != parents[id].getID()){
            parents[id].setID(res);
            parents[res].decHeight();
        }

        return res;
    }

    public boolean union(int id1, int id2){
        //find parents of both nodes
        int root1 = find(id1);
        int root2 = find(id2);

        //no union required
        if(root1 == root2){
            return false;
        }

        //attach tree 2 to tree 1
        if(parents[root1].getHeight() > parents[root2].getHeight()){
            parents[root2].setID(root1);
        }
        
        //attach tree 1 to tree 2
        else if(parents[root1].getHeight() < parents[root2].getHeight()){
            parents[root1].setID(root2);
        }
        
        //same height, attach tree 2 to tree 1 & adjust height
        else{
            parents[root2].setID(root1);
            parents[root1].incHeight();
        }

        //union successful
        return true;
    }
}

class pair {
	private int ID; 
	private int height;

	public pair(int myNum, int myHeight) {
		ID = myNum;
		height = myHeight;
	}

	public int getID() {
		return ID;
	}

    public void setID(int newID) {
		ID = newID;
	}

    public int getHeight() {
		return height;
	}

	public void incHeight() {
		height++;
	}

  public void decHeight() {
		height--;
	}
}