/* 
                Summer 26 
        COP 3503C Assignment 3 
This program is written by: Shade Rahman*/ 

import java.util.*;

public class Main {
    public static int n; //num of computers in enemy network
    public static int m; //num of connections between pairs of computers in enemy network
    public static int d; //num of connections that will be destroyed
    public static edge[] edges; //list of edges per computer
    public static int[] destroyList; //list of connections to destroy
    public static final Scanner myScan = new Scanner(System.in);
    public static void main(String[] args) {
        //read input
        n = myScan.nextInt();
        m = myScan.nextInt();
        d = myScan.nextInt();

        //read all m lines of input, add to edges list
        edges = new edge[m];
        for(int i = 0; i < m; i++){
            int u = myScan.nextInt() - 1;
            int v = myScan.nextInt() - 1;
            edges[i] = new edge(u, v);
        }

        //read what connections we have to destroy, add to destroy list and mark as destroyed
        destroyList = new int[d];
        for(int i = 0; i < d; i++){
            destroyList[i] = myScan.nextInt() - 1;
            edges[destroyList[i]].destroyed = true;
        }

        //start creating set from the bottom up, union the connections that never get destroyed
        djset set = new djset(n);
        for(int i = 0; i < m; i++){
            if(edges[i].destroyed == false){
                set.union(edges[i].u, edges[i].v);
            }
        }

        //store our list of connectivites as we destroy, and add destroyed connections back from the bottom up
        long[] connectivityScores = new long[d + 1];
        connectivityScores[d] = set.getConnectivity(); //pos 'd' holds the connectivity after all the destructions
        for(int i = d - 1; i >= 0; i--){
            int j = destroyList[i];
            set.union(edges[j].u, edges[j].v);
            connectivityScores[i] = set.getConnectivity();
        }

        //print result
        for(int i = 0; i <= d; i++){
            System.out.println(connectivityScores[i]);
        }
    }
}

class djset{
    private pair[] parents;
    private long connectivity;

    //initial state of disjoint set of n elements
    public djset(int n){
        //all nodes start off as leaf nodes, default size value of 1
        parents = new pair[n];
        for(int i = 0; i < n; i++){
            parents[i] = new pair(i, 0, 1);
        }
        connectivity = n;
    }

    public long getConnectivity(){
        return connectivity;
    }

    //return root node of tree storing id
    public int find(int id){
        if(id == parents[id].getID()){
            return id;
        }

        int res = find(parents[id].getID());

        if(res != parents[id].getID()){
            parents[id].setID(res);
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

        //update connectivity, change in connectivity = (size1 + size2)^2 - size1^2 - size2^2 = 2*size1*size2
        connectivity += 2 * parents[root1].getSize() * parents[root2].getSize();

        //attach tree 2 to tree 1
        if(parents[root1].getHeight() > parents[root2].getHeight()){
            parents[root2].setID(root1);
            parents[root1].addSize(parents[root2].getSize());
        }
        
        //attach tree 1 to tree 2
        else if(parents[root1].getHeight() < parents[root2].getHeight()){
            parents[root1].setID(root2);
            parents[root2].addSize(parents[root1].getSize());
        }
        
        //same height, attach tree 2 to tree 1 & adjust height
        else{
            parents[root2].setID(root1);
            parents[root1].addSize(parents[root2].getSize());
            parents[root1].incHeight();
        }

        //union successful
        return true;
    }
}

class pair {
	private int ID; 
	private int height;
    private long size;

	public pair(int myNum, int myHeight, int mySize) {
		ID = myNum;
		height = myHeight;
        size = mySize;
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

    public long getSize() {
        return size;
    }

    public void addSize(long amt){
        size += amt;
    }
}

class edge {
    int u, v; //the two computers that are linked to this connection
    boolean destroyed;

    public edge(int u, int v){
        this.u = u;
        this.v = v;
        this.destroyed = false;
    }
}