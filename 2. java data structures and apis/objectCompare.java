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

    public String toString(){
        return "x = " + this.x + " y = " + this.y;
    }
}

public class objectCompare {
    public static void main(String[] args){
        Random rand = new Random();
        Point[] points = new Point[5];

        //fill each point object in array with random values
        for(int i = 0; i < 5; i++){
            points[i] = new Point(rand.nextInt(100), rand.nextInt(100));
        }

        //print unsorted array
        for(int i = 0; i < 5; i++){
            System.out.println(points[i]);
        }

        //sort objects in array
        Arrays.sort(points);

        //divider
        System.out.println("==============");

        //print sorted array
        for(int i = 0; i < 5; i++){
            System.out.println(points[i]);
        }

        //divider
        System.out.println("==============");

        //compareTo function example
        Point p1 = new Point(5, 20);
        Point p2 = new Point(5, 29);
        System.out.println(p1.compareTo(p2));
    }
}
