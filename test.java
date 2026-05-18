import java.util.HashMap;

public class test {
    public static void main(String[] args) {

        int A[] = {1, 2, 3, 4, 5};

        HashMap<Integer, Integer> A_hash = new HashMap<>();

        for(int i: A){
            A_hash.put(i, A[i]);
        }

        A_hash.get(1);
    }
}
