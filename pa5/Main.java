        /* COP 3503C Assignment 5
This program is written by: Shade Rahman */

import java.util.*;

public class Main{
    public static final Scanner myScan = new Scanner(System.in);
    public static int C = myScan.nextInt(); //num of cities
    public static int R = myScan.nextInt(); //num of rows
    public static int S = myScan.nextInt(); //city num that represents the capital
    public static int L; //distance from capital to treasurer location
    
    public static void main(String[] args) {
        
    }
}

//stores graph edges
class Edge{
    int source, dest, weight;

    //constructor
    public Edge(int source, int dest, int weight){
        this.source = source;
        this.dest = dest;
        this.weight = weight;
    }
}

//stores heap node
class Node{
    int vertex, weight;

    //constructor
    public Node(int vertex, int weight){
        this.vertex = vertex;
        this.weight = weight;
    }
}

//represent graph object
class Graph{
    //list of lists to represent adjacency list
    List<List<Edge>> adjList = null;

    //constructor
    Graph(List<Edge> edges, int n){
        adjList = new ArrayList<>();
        for(int i = 0; i < n; i++){
            adjList.add(new ArrayList<>());
        }

        //add edges to directed graph
        for(Edge edge: edges){
            adjList.get(edge.source).add(edge);
        }
    }
}