import java.util.Scanner;

public class search_in_row_column_rotated_in_2d {
    public static void main(String[] args) {
        int[][] arr={{1,2,3},{4,5,6},{7,8,9}};
        Scanner input=new Scanner(System.in);
        System.out.println("enter the target ");
        int tar=input.nextInt();
        System.out.println(searchMatrix(arr,tar));
    }
    public static boolean searchMatrix(int[][] arr, int tar) {
        int i=0,n=arr[0].length,m=arr.length;
        int j=n-1;
        while(j>=0 && i<m ){
            if(arr[i][j]>tar) j--;
            else if(arr[i][j]<tar) i++;
            else return true;
        }
        return false;
    }
}
