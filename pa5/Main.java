        /* COP 3503C Assignment 5
This program is written by: Shade Rahman */

import java.util.*;

public class Main{
    public static final Scanner myScan = new Scanner(System.in);
    public static int C = myScan.nextInt(); //num of cities
    public static int R = myScan.nextInt(); //num of rows
    public static int S = myScan.nextInt(); //city num that represents the capital
    public static long L; //distance from capital to treasurer location
    
    public static void main(String[] args) {
        //list to store all edges (bidirectional)
        List<Edge> edges = new ArrayList<>();

        //arrays that hold road endpoints and weights
        int[] edgeSource = new int[R];
        int[] edgeDest = new int[R];
        int[] edgeWeight = new int[R];

        //read R roads
        for(int i = 0; i < R; i++){
            int source = myScan.nextInt();
            int dest = myScan.nextInt();
            int weight = myScan.nextInt();

            edgeSource[i] = source;
            edgeDest[i] = dest;
            edgeWeight[i] = weight;

            //add both directions to edge list
            edges.add(new Edge(source, dest, weight));
            edges.add(new Edge(dest, source, weight));
        }

        //read L
        L = myScan.nextLong();

        //build graph, run dijkstra from capital
        Graph graph = new Graph(edges, C);
        long[] dist = dijkstra(graph, S, C);

        //count treasures located at cities
        long cityTreasure = 0;
        for(int i = 1; i <= C; i++){
            if(dist[i] == L){
                cityTreasure++;
            }
        }

        //count treasures found along road
        long roadTreasure = 0;
        for(int i = 0; i < R; i++){
            long dist1 = dist[edgeSource[i]];
            long dist2 = dist[edgeDest[i]];
            long weight = edgeWeight[i];
            long sum = dist1 + dist2 + weight;

            //L is farther than any point edge can go to, no treasure
            if(L * 2 > sum){
                continue;
            }
            //L exactly on peak, one treasure
            else if(L * 2 == sum){
                long peak = L - dist1;
                if(peak > 0 && peak < weight){
                    roadTreasure++;
                }
            }
            //L less than peak, two potential treasure spots
            else{
                long d1 = L - dist1;
                long d2 = L - dist2;

                //treasure closer to source
                if(d1 > 0 && d1 < weight){
                    roadTreasure++;
                }
                //treasure closer to dest
                if(d2 > 0 && d2 < weight){
                    roadTreasure++;
                }
            }
        }

        //print num of treasures
        System.out.println("In city: " + cityTreasure);
        System.out.println("On the road: " + roadTreasure);
    }

    public static long[] dijkstra(Graph graph, int source, int n){
        //create min-heap, push source node having distance 0
        PriorityQueue<Node> minHeap = new PriorityQueue<>(Comparator.comparingLong(node -> node.weight));
        minHeap.add(new Node(source, 0));

        //initial dist from source to 'v' as infinity
        long[] dist = new long[n + 1];
        Arrays.fill(dist, Long.MAX_VALUE);
        
        //dist from source to itself = 0
        dist[source] = 0;

        //boolean array, track verticies where min dist is already found
        boolean[] done = new boolean[n + 1];
    
        //run til min-heap is empty
        while(!minHeap.isEmpty()){
            //remove + return best vertex
            Node node = minHeap.poll();

            //get vertex num
            int u = node.vertex;

            //skip if vertex already finalized
            if(done[u]){
                continue;
            }
            done[u] = true;

            //do for each neighbor 'v' of 'u'
            for(Edge edge : graph.adjList.get(u)){
                int v = edge.dest;
                int weight = edge.weight;

                //relaxtation step
                if(!done[v] && dist[u] + weight < dist[v]){
                    dist[v] = dist[u] + weight;
                    minHeap.add(new Node(v, dist[v]));
                }
            }
        }
        
        return dist;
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
    int vertex;
    long weight;

    //constructor
    public Node(int vertex, long weight){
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
        for(int i = 0; i <= n; i++){
            adjList.add(new ArrayList<>());
        }

        //add edges to directed graph
        for(Edge edge: edges){
            adjList.get(edge.source).add(edge);
        }
    }
}