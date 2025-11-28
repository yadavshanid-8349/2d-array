import java.util.ArrayList;

public class matrix_multiplication_arraylist {
    public static void main(String[] args) {

    }
    class Solution {
        public ArrayList<ArrayList<Integer>> multiply(int[][] mat1, int[][] mat2) {
            int n= mat1.length;
            ArrayList<ArrayList<Integer>> c = new ArrayList<>();

            for(int i=0;i<n;i++){
                c.add( new ArrayList<>());
                for(int j=0;j<n;j++){
                    int sum=0;
                    for(int k=0;k<n;k++){
                        sum+=mat1[i][k]*mat2[k][j];
                    }
                    c.get(i).add(sum);
                }
            }
            return c;

        }
    }
}
