public class find_mimimum_of_all_maximum_each_row {
    public static void main(String[] args) {
        int[][] arr={{1,2,8},{4,5,6},{7,8,9},{4,1,5}};
        int min=Integer.MAX_VALUE;
        for (int i=0;i<arr.length;i++){
            int max=Integer.MIN_VALUE;
            for (int j=0;j<arr[0].length;j++){
                if(max<arr[i][j]) max=arr[i][j];
            }
            if(min>max) min=max;
        }
        System.out.println(min);
    }
}
