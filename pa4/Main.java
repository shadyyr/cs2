/*
                Summer 26
        COP 3503C Assignment 4
This program is written by: Shade Rahman */

import java.util.*;

public class Main{
    public static final Scanner myScan = new Scanner(System.in);
    public static int r = myScan.nextInt(); //collect num of rows in grid
    public static int c = myScan.nextInt(); //collect num of columns in grid
    public static char[][] board; //create 2d board
    public static HashMap<Character, ArrayList<Integer>> letters = new HashMap<Character, ArrayList<Integer>>(); //stores all letters found in board and num of instances

    //all 4 possible move offets (up, down, left, right)
    public static final int[] DX = {-1, 1, 0, 0};
    public static final int[] DY = {0, 0, -1, 1};

    //'*' == gustavo's starting position
    //'$' == desired ending position
    //'!' == forbidden square, cannot go there
    //'capital letter' == teleportation square, can be multiple like A, B, etc.
    
    public static void main(String[] args) {
        //initialize board dimentions, fill board, check for letters
        board = new char[r][c];
        for(int i = 0; i < r; i++){
            board[i] = myScan.next().toCharArray();

            //check for any letters, add to our hashmap
            for(int j = 0; j < c; j++){
                char ch = board[i][j];
                if(Character.isUpperCase(ch)){
                    letters.putIfAbsent(ch, new ArrayList<Integer>());
                    letters.get(ch).add(i * c + j);
                }
            }
        }

        int s = find('*'); //find starting position
        int e = find('$'); //find end position
        int res = bfs(s, e); //find best path using bfs

        //handle -1 case (not finding a path)
        if(res == -1){
            System.out.println("Call 911");
        }
        else{
            System.out.println(res);
        }
    }

    public static int bfs(int s, int e){
        //create queue, add starting cell s
        LinkedList<Integer> q = new LinkedList<Integer>();
        q.offer(s);

        //create tracker variable for letters
        HashSet<Character> teleport = new HashSet<Character>();

        //create dist[] array, fill with -1 (unvisited)
        int[] dist = new int[r * c];
        Arrays.fill(dist, -1);
        dist[s] = 0;

        //loop while queue isnt empty
        while(q.size() > 0){
            //dequeue front cell
            int cur = q.poll();

            //is cur == e? then return dist[e]
            if(cur == e){
                return dist[e];
            }

            //check for any teleportation squares
            //compute row and column
            int x = cur / c;
            int y = cur % c;
            char ch = board[x][y];

            //ch is uppercase letter and not expanded? then iterate that set and act like each idx is a neighbor
            if(Character.isUpperCase(ch) && !teleport.contains(ch)){
                for(int j : letters.get(ch)){
                    if(dist[j] == -1){
                        dist[j] = dist[cur] + 1;
                        q.offer(j);
                    }
                }
                teleport.add(ch);
            }

            //try to move
            for(int i = 0; i < DX.length; i++){
                //compute new row and column
                int nX = x + DX[i];
                int nY = y + DY[i];

                //skip if out of bounds
                if(!inbounds(nX, nY)){
                    continue;
                }

                //skip if board[nX][nY] == '!'
                if(board[nX][nY] == '!'){
                    continue;
                }

                //skip if already visited
                if(dist[nX * c + nY] != -1){
                    continue;
                }

                //adjust dist[] and enqueue
                dist[nX * c + nY] = dist[cur] + 1;
                q.offer(nX * c + nY);
            }
        }

        //no path found, return -1
        return -1;
    }

    //function to easily check if we're still in bounds of board
    public static boolean inbounds(int x, int y){
        return x >= 0 && x < r && y >=0 && y < c;
    }

    //function to find a specific letter, in our case, used to find '*' and '$'
    public static int find(char ch){
        for(int i = 0; i < r; i++){
            for(int j = 0; j < c; j++){
                if(board[i][j] == ch){
                    return i * c + j; //formula to find idx
                }
            }
        }
        return -1;
    }
}