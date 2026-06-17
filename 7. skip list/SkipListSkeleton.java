// Skip List Implementation Skeleton. 

import java.lang.reflect.Array;
import java.util.*;

public class SkipListSkeleton {

	final public static int NEG_INF = Integer.MIN_VALUE;
	final public static int POS_INF = Integer.MAX_VALUE;
	
	public static Random rndObj = new Random();
	
	private ArrayList<node> levels;
	private int size;
	
	// Makes an empty list.
	public SkipListSkeleton() {

		// Initially, I am just one level with min and max.
		levels = new ArrayList<node>();
		levels.add(buildLevel(0));
		size = 1;
	}

	// This builds level id to be an empty level.
	public node buildLevel(int id) {
		node first = new node(NEG_INF, id);
		node last = new node(POS_INF, id);
		first.next = last;
		last.prev = first;		
		return first;
	}
	
	// Returns a list of nodes at each level that are right before value.
	public ArrayList<node> search(int value) {
		//backlist arraylist and walker node variable initialization
		ArrayList<node> BL = new ArrayList<node>();
		node walker = levels.get(size - 1); //start at highest level (S3)

		//loop for as many levels as there are, starting from top level and going dowjn
		for(int i = size - 1; i >= 0; i--){
			while(walker.next.data < value){ //find pos that is right before value, keep going til we find it
				walker = walker.next; //update walker to new value
			}
			BL.add(walker); //add walker variable to BL list

			if(walker.down != null){
				walker = walker.down; // go to the bottom box if we can (aka as long as we're not in the bottom floor)
			}
		}

		Collections.reverse(BL);

		return BL;
		
	}
	
  //****************************
	// Inserts value into the set, returns true iff the value was inserted. (False means the
	// value was already in the set.
	public boolean insert(int value) {
		ArrayList<node> BL = search(value);

		//return false is value is already in set
		if(BL.get(0).next.data == value){
			return false;
		}
		
		node curr = null;
		int i = 0;

		while(i <= size){
			int val = i == 0 ? 1 : rndObj.nextInt(2);

			if(val == 0){
				break;
			}

			node newn = new node(value, i);

			if(i > 0){
				curr.up = newn;
				newn.down = curr;
			}

			if(i == size){
				node nextL = buildLevel(size);
				levels.add(nextL);
				connectLastLevel();
				BL.add(nextL);
			}

			node tmpLow = BL.get(i);
			node tmpNext = tmpLow.next;
			newn.prev = tmpLow;
			newn.next = tmpLow.next;
			tmpLow.next = newn;
			tmpLow.prev = newn;

			if(i == size){
				size++;
				break;
			}

			i++;
			curr = newn;

			
		}
		
		return true;
	}
	
	// Deletes value from the list. Returns true if value was in the list and was deleted.
	// Returns false if value wasn't in the list and takes no action.
	public boolean delete(int value) {
		ArrayList<node> BL = search(value);
		node walker = BL.get(0);

		//no value found, return false
		if(walker.next.data != value){
			return false;
		}

		//value found
		node toBeDeleted = walker.next;

		//go to every box from the bottom line to the top til there is no more box for that value in any of the lines
		while(toBeDeleted != null){
			node left = toBeDeleted.prev;
			node right = toBeDeleted.next;

			left.next = right;
			right.prev = left;

			toBeDeleted = toBeDeleted.up; //increment to the top line
		}

		//trim levels, if theres a top level with only infinities, get rid of it
		if(size > 1 && topLevelSize() == 2){
			levels.remove(size - 1);
			size--;
		}

		return true;
		
	}
	
	// Returns the number of items on the top level.
	private int topLevelSize() {
		node cur = levels.get(size-1);
		int sz = 0;
		while (cur != null) {
			cur = cur.next;
			sz++;
		}
		return sz;
	}
	
	// Connects the last level to the rest of the lists.
	public void connectLastLevel() {
		
		// We can obtain both of these.
		node top = levels.get(levels.size()-1);
		node below = levels.get(levels.size()-2);
		
		// Link left sides up and down.
		top.down = below;
		below.up = top;
		
		// End of top list.
		top = top.next;
		
		// Go to end of second to top list.
		while (below.data != POS_INF) below = below.next;
		
		// Link right sides up and down.
		top.down = below;
		below.up = top;
	}
	
	// For debugging.
	public void printAllLevels() {
		System.out.println(levels.get(size) + " and " + size);
		for(int i = 0; i < size; i++){
			System.out.println("level " + i);
			printLevel(i);
		}
		System.out.println("---------------------------");
	}
	
	// Prints level id. For debugging.
	public void printLevel(int id) {
		node walker = levels.get(id);

		while(walker != null){
			System.out.print(walker.data + " ");
			walker = walker.next;
		}
		System.out.println();
	}
	

	
	// Basic insert test.
	public static void basicInsertTest() {
		
		// Create the object.
		Main mine = new Main(); //this constructor creates a level as well
		
		// Do 100 inserts.
		for (int i=0; i<10; i++) {
			
			// Generate the item.
			int item = rndObj.nextInt(1000);
			System.out.println("Gen "+item);
			
			// Insert it.
			boolean flag = mine.insert(item);
			
			// Print what happened.
			if (flag)
				System.out.println("Inserted "+item);
			else
				System.out.println("Rejected "+item);
			
			// See all the lists.
			mine.printAllLevels();
		}
    //Let us delete
    Scanner sc = new Scanner(System.in);
    int item = 0;
    while(item !=-1)
    {
    
      System.out.println("Enter an item to delete: ");
      item = sc.nextInt();
      boolean flag = mine.delete(item);
			if (flag)
      {
					System.out.println("Deleted "+item);
         	mine.printAllLevels();
      }
				else
					System.out.println(item+" can not be deleted.");
    }


	}
	
	
		
	public static void main(String[] args) {
	//	largeTestRandom();
    basicInsertTest();
	}
	
}

class node {

	public int data;
  public node next, prev, up, down;
	public int level;
  
	// public node next;
	// public node prev;
	// public node up;
	// public node down;
	// public int level;

	public node(int myval, int mylev) {
		data = myval;
		level = mylev;
		next = null;
		prev = null;
		up = null;
		down = null;
	}

}