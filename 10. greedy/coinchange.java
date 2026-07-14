// Java program to find minimum //partly written in the class
// number of denominations
import java.util.*;
  
class coinchange
{  
    // All denominations of US currency, converting $note to scent
  // /1¢, 5¢, 10¢, 25¢, 50¢, and $1 = 100, $2 = 200, $5 = 500, $10 = 1000, $20 = 2000, $50 = 5000, and $100 = 10000. 
    static int deno[] = {1, 5, 10, 25, 50, 100, 200, 500, 1000, 2000, 5000, 10000};
    static int n = deno.length;

  static void findMin(int r)
  {
    //array list to store the results
    ArrayList <Integer> results = new ArrayList<>();

    for(int i = n-1; i>=0; i--)
    {
      while( r >= deno[i] )
      {
        results.add(deno[i]);
        r = r - deno[i];       
          
      }     
        
    }
    //print the result

    for(int i=0; i<results.size(); i++)
    {
      int cur = results.get(i);
      if(cur >= 100)
        System.out.println(cur/100 + "$ ");
      else
        System.out.println(cur + "cents, ");      
      
        
    }  
    
    
  }
  
    
  
    // Driver code 
    public static void main(String[] args) 
    {
        double n1 = 6.39;
        int n = (int)(n1 * 100); //assuming the fraction cannot go beyond 2 decimal places
      
        System.out.print(
            "Following is minimal number "
            +"of change for $" + n1 + ": \n");
        findMin(n);
    }
}