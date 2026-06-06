import java.util.*;

public class Main {

    //variable initializations
    public static int n;
    public static int e;
    public static ArrayList[] graph;
    public static final Scanner myScan = new Scanner(System.in);

    public static void main(String[] args) {
        //read input
        n = myScan.nextInt();
        e = myScan.nextInt();
        graph = new ArrayList[n];
        for(int i = 0; i < n; i++){
            graph[i] = new ArrayList<Integer>();
        }

        //read edges
        for(int i = 0; i < e; i++){
            int v1 = myScan.nextInt() - 1;
            int v2 = myScan.nextInt() - 1;
            graph[v1].add(v2);
            graph[v2].add(v1);
        }

        //store items to be rempved
        int[] removeList = new int[n];
        for(int i = 0; i < n; i++){
            removeList[i] = myScan.nextInt() - 1;
        }

        //producing answers backwards, store them
        boolean[] res = new boolean[n];
        dset dj = new dset(n);
        res[n-1] = true;
        boolean[] inGraph = new boolean[n];
        inGraph[removeList[n-1]] = true;

        //go backwards through list of deletions
        for(int i = n-2; i >= 0; i--){
            int item = removeList[i];
            for(int j = 0; j < graph[item].size(); j++){
                int next = (Integer)(graph[item].get(j));
                if(inGraph[next]){
                    dj.union(item, next);
                }
            }

            res[i] = (dj.numTrees == i+1);
            inGraph[item] = true;
        }

        //print output
        for(int i = 0; i < n; i++){
            if(res[i]){
                System.out.println("YES");
            }
            else{
                System.out.println("NO");
            }
        }
    }
}

class dset{
    private pair[] parents;
    public int numTrees;

    //initial state of disjoint set of n elements
    public dset(int n){
        //all nodes start off as leaf nodes
        parents = new pair[n];
        for(int i = 0; i < n; i++){
            parents[i] = new pair(i, 0);
        }
        numTrees = n;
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

        numTrees--;

        //union successful
        return true;
    }
}

class pair{
    private int ID;
    private int height;

    public pair(int myNum, int myHeight){
        ID = myNum;
        height = myHeight;
    }

    public int getID() {
        return ID;
    }

    public void setID(int iD) {
        ID = iD;
    }

    public int getHeight() {
        return height;
    }

    public void incHeight(){
        height++;
    }

    public void decHeight(){
        height--;
    }
}