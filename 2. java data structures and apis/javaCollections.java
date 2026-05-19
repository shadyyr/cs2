import java.util.Collection;
import java.util.Collections;
import java.util.Arrays;

public class javaCollections {
    public static void main(String[] args){

        int[] a = {6, 5, 8, 3, 20, 15, 7, 14};

        System.out.println("a array: " + Arrays.toString(a));

        int b[];
        b = new int[10];
        
        Arrays.fill(b, -1); //fills up whole array with -1
        System.out.println("b array: " + Arrays.toString(b));

        Arrays.fill(b, 2, 6, 0); //from index 2 to (6-1), so index 2 to 5, fill with 0
        System.out.println("b array: " + Arrays.toString(b));

        int c[] = Arrays.copyOf(b, 6); //create a copy of array b, but only of the first 6 index from b
        System.out.println("c array: " + Arrays.toString(c));

        int d[] = Arrays.copyOfRange(b, 3, 7); //from index 3 to (7-1), so index 3 to 6, create a new array with those values
        System.out.println("d array: " + Arrays.toString(d));

        //timsort if it is object type sorting
        //Arrays.sort(array); //sorts in ascending order for primitive data types
        //run-time = O(n log n) aka quick-sort

        Arrays.sort(a);
        System.out.println("a array [SORTED]: " + Arrays.toString(a));

        int e[] = {60, 5 ,8, 30, 20, 15, 7, 14};
        System.out.println("e array: " + Arrays.toString(e));
        Arrays.sort(e, 3, 7); //Arrays.sort(array, fromInclusive, toExclusive), so from index 3 to (7-1), so 3 to 6
        System.out.println("e array [SORTED]: " + Arrays.toString(e));

        //object type sorting, using collections
        Integer f[] = {60, 5 ,8, 30, 20, 15, 7, 14};
        Arrays.sort(f, Collections.reverseOrder()); //sorted in descending order
        System.out.println("f array: " + Arrays.toString(f));

    }
}
