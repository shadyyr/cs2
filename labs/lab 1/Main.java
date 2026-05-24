import java.util.*;

public class Main {
    private static final Scanner myScan = new Scanner(System.in);
    public static void main(String[] args) {

        //minheap and maxheap initialization
        PriorityQueue<Integer> lower = new PriorityQueue<>(Collections.reverseOrder()); //maxheap
        PriorityQueue<Integer> upper = new PriorityQueue<>(); //minheap

        int num_of_inputs = myScan.nextInt();
        
        for(int i = 0; i < num_of_inputs; i++){
            int input = myScan.nextInt();
            double median;

            //put input into correct heap, defaults to lower
            if(lower.isEmpty() || input <= lower.peek()){
                lower.add(input);
            }
            else{
                upper.add(input);
            }

            //rebalance heaps, max difference of 1
            if(lower.size() > upper.size() + 1){
                upper.add(lower.poll());
            }
            else if(upper.size() > lower.size() + 1){
                lower.add(upper.poll());
            }

            //find median and print
            if(lower.size() == upper.size()){
                median = (lower.peek() + upper.peek()) / 2.0;
            }
            else if (lower.size() > upper.size()){
                median = lower.peek();
            }
            else{
                median = upper.peek();
            }

            System.out.println(median);
        }
            
    }
}

