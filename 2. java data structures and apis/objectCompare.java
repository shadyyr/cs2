import java.util.*;

class Point implements Comparable<Point>{
    int x, y;

    //constructor
    Point(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int compareTo(Point rhs){
        if(this.x == rhs.x){
            return Integer.compare(this.y, rhs.y);
        }
        return Integer.compare(this.x, rhs.x);
    }
}

public class objectCompare {
    public static void Main(String[] args){
        
    }
}
