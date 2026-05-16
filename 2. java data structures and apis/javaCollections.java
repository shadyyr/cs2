import java.util.Collection;
import java.util.Arrays;

public class javaCollections {
    public static void main(String[] args){

        int[] a = {6, 5, 8, 3, 20, 15, 7, 14};

        System.out.println("a array: " + Arrays.toString(a));

        int b[];
        b = new int[10];
        
        Arrays.fill(b, -1); //fills up whole array with -1
        System.out.println("b array: " + Arrays.toString(b));

    }
}
