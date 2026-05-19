import java.util.ArrayList;
import java.util.Iterator;

public class arrayList {
    public static void main(String[] args) {
        ArrayList<Integer> myList = new ArrayList<Integer>();

        //add general values to arraylist sequentially
        myList.add(10);
        myList.add(5);
        myList.add(16);
        myList.add(25);
        System.out.println(myList);

        //add element '25' to index 2, shifts other values
        myList.add(2,35);
        System.out.println(myList);

        Integer val = myList.get(3);
        System.out.println(val);

        for(int v : myList){
            System.out.print(v + " ");
        }
        System.out.println("");

        //iterators
        Iterator<Integer> it = myList.iterator();

        //remove all even nums
        while(it.hasNext()){
            int curval = it.next();
            if(curval % 2 == 0){
                it.remove();
            }
        }
        System.out.println(myList);

        System.out.println(myList.indexOf(35));
        System.out.println(myList.indexOf(350));

    }
}
