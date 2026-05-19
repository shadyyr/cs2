import java.util.ArrayDeque;
import java.util.Collection;

public class pitfalls {
    public static void main(String[] args) {
        //at this point, theyre the same object, therefore theyre the same
        Integer x = 5;
        Integer y = 5;

        if(x == y){
            System.out.println("same");
        }
        else{
            System.out.println("not same");
        }

        //although they have the same value, they are not the same object, therefore theyre not the same
        x = 5000;
        y = 5000;

        if(x == y){
            System.out.println("same");
        }
        else{
            System.out.println("not same");
        }

        //one solution
        if(x.equals(y)){
            System.out.println("same");
        }
        else{
            System.out.println("not same");
        }

        //another solution
        if(x.intValue() == y.intValue()){
            System.out.println("same");
        }
        else{
            System.out.println("not same");
        }

        //deque
        ArrayDeque<Integer> deque = new ArrayDeque<Integer>();
        deque.addAll(java.util.Arrays.asList(2, 3, 4, 3, 2));
        while(deque.size() > 1 && deque.peekFirst().intValue() == deque.peekLast().intValue()){
            deque.pollFirst();
            deque.pollLast();
        }

        myList.remove(7); //removes integer at index 7
        myList.remove(new Integer(7)); //removes instances of 7

        Collection.sort(myList);
        Collection.shuffle(myList);
        Collection.reverse(myList);

    }
}
