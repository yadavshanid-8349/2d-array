

import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class pascal_triangle {
    public static void main(String[] args) {
        Scanner input=new Scanner(System.in);
        System.out.println("enter the number of row ");
        int n=input.nextInt();
        ArrayList<List<Integer>> result = generate(n);

        for (List<Integer> row : result) {
            System.out.print(row+" ");
        }
    }
    public static ArrayList<List<Integer>> generate(int numRows) {
        ArrayList<ArrayList<Integer>> ans=new ArrayList<>();
        for(int i=0;i<numRows;i++){
            ans.add(new ArrayList<Integer>());
            for(int j=0;j<=i;j++){
                if(j==0 || j==i) ans.get(i).add(1);
                else ans.get(i).add(ans.get(i-1).get(j)+ans.get(i-1).get(j-1));
            }
        }
        return new ArrayList<List<Integer>>(ans);
    }
}
