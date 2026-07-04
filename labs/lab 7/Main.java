// Skeleton code for Knight Tour (Lab 8)
// Problem: Find the minimum number of knight moves to reach cell (0,0),
// avoiding '#' cells. Print -1 if unreachable.

import java.util.*;

public class Main {

    // All 8 possible knight move offsets (row, col)
    final public static int[] DX = {-2, -2, -1, -1, 1, 1, 2, 2};
    final public static int[] DY = {-1,  1, -2,  2, -2, 2, -1, 1};

    public static int n;
    public static char[][] board;

    public static void main(String[] args) {

        // TODO: Read n (board size) from stdin
        Scanner stdin = new Scanner(System.in);
        n = stdin.nextInt();
        board = new char[n][];


        // TODO: Read the n rows of the board into the 2D char array
        for(int i = 0; i < n; i++){
            board[i] = stdin.next().toCharArray();
        }

        // TODO: Find the starting position of 'K' using the find() method
        //       and run BFS from it to position 0 (top-left corner).
        //       Print the result.

        int s = find('K');
        System.out.println(bfs(s, 0));

    }

    // Runs BFS from cell index s to cell index e.
    // Cells are encoded as: index = row * n + col
    // Returns the minimum number of moves, or -1 if e is unreachable.
    public static int bfs(int s, int e) {

        // TODO: Create a queue and add the starting cell s
        LinkedList<Integer> q = new LinkedList<Integer>();
        q.offer(s);

        // TODO: Create a dist[] array of size n*n, fill with -1 (unvisited),
        //       and set dist[s] = 0
        int[] dist = new int[n * n];
        Arrays.fill(dist, -1);
        dist[s] = 0;

        // TODO: Loop while the queue is not empty:
        //   1. Dequeue the front cell (cur)
        //   2. If cur == e, return dist[e]
        //   3. Try all 8 knight moves using DX/DY:
        //      - Compute new row: nX = cur/n + DX[i]
        //      - Compute new col: nY = cur%n + DY[i]
        //      - Skip if out of bounds (use inbounds())
        //      - Skip if board[nX][nY] == '#'
        //      - Skip if already visited (dist[nX*n+nY] != -1)
        //      - Otherwise set dist[nX*n+nY] = dist[cur] + 1 and enqueue
        while(q.size() > 0){
            int curr = q.poll();

            if(curr == e){
                return dist[e];
            }

            for(int i = 0; i < DX.length; i++){
                int nX = curr / n + DX[i];
                int nY = curr % n + DY[i];

                if(!inbounds(nX, nY)){
                    continue;
                }

                if(board[nX][nY] == '#'){
                    continue;
                }

                if(dist[nX * n + nY] != -1){
                    continue;
                }

                dist[nX * n + nY] = dist[curr] + 1;
                q.offer(nX * n + nY);
            }
        }

        // TODO: If the loop ends without reaching e, return -1
        return -1;
    }

    // Returns true if (x, y) is within the board boundaries.
    public static boolean inbounds(int x, int y) {
        // TODO: Return true iff 0 <= x < n and 0 <= y < n
        return x >= 0 && x < n && y >= 0 && y < n;
    }

    // Returns the encoded index (row*n + col) of the first occurrence of
    // character c in the board, or -1 if not found.
    public static int find(char c) {
        // TODO: Search board[][] for character c and return its index
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                if(board[i][j] == c){
                    return i * n + j;
                }
            }
        }
        return -1;
    }
}
