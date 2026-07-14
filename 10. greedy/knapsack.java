// Java program to solve fractional Knapsack Problem //partly written in the class
import java.util.Arrays;
import java.util.*;
  
// Greedy approach
public class knapsack {
    // function to get maximum value
    private static double getMaxValue(int[] wt, int[] val, int capacity)
    {
        ItemValue[] iVal = new ItemValue[wt.length];
  
        for (int i = 0; i < wt.length; i++) {
            iVal[i] = new ItemValue(wt[i], val[i], i);
        }
  
        // sorting items by value;
        Arrays.sort(iVal); //it uses our compareTo function and sort them by cost per unit descending order
       // Collections.sort(iVal, Collections.reverseOrder());

      for(int i = 0; i<wt.length; i++)
        System.out.println("Just checking the sort: " + iVal[i].toString());
  
        double totalValue = 0;
  
        for (ItemValue i : iVal) {
  
            int curWt = (int)i.wt;
            int curVal = (int)i.val;
  
            if (capacity - curWt >= 0) {
                // this weight can be picked while
                capacity = capacity - curWt;
                totalValue += curVal;
            }
            else {
                // item cant be picked whole
                double fraction = ((double)capacity / (double)curWt);
                totalValue += (curVal * fraction);
                capacity = (int)(capacity - (curWt * fraction));
                break; //should we break??
            }
        }
  
        return totalValue;
    }
  
    // item value class
    static class ItemValue implements Comparable<ItemValue>{
        Double cost;
        double wt, val, ind; //we have not used ind in this code, so you can remove it
  
        // item value function
        public ItemValue(int wt, int val, int ind)
        {
            this.wt = wt;
            this.val = val;
            this.ind = ind;
            cost = Double.valueOf((double)val / (double)wt);
            //depricated new Double((double)val / (double)wt);
        }

        public int compareTo(ItemValue rhs) //we want descending order
        {
           return Double.compare(rhs.cost, cost);
      //for your information, compare function returns negative if first number is smaller, returns positive if first number is bigger, and returns 0 if both are same
        }

      

       public String toString()
       {
         return "cost= " + this.cost + " wt = " + this.wt + "\n";
       }    
      

    }
  
    // Driver code
    public static void main(String[] args)
    {
        int[] wt = { 10, 40, 20, 30 };
        int[] val = { 60, 40, 100, 120 };
        int capacity = 50;
  
        double maxValue = getMaxValue(wt, val, capacity);
  
        // Function call
        System.out.println("Maximum value we can obtain = "
                           + maxValue);
    }
}