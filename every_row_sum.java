public class every_row_sum {
    public static void main(String[] args) {
        int[][] arr={{1,2,3},{4,5,6},{7,8,9},{4,7,9}};
        int maxsum=0,row=-1;
        for (int i = 0; i < arr.length ; i++) {
            int sum=0;
            for (int j=0;j<arr[0].length;j++){
                sum=sum+arr[i][j];
            }
           if (maxsum<sum){
               maxsum=sum;
               row=i;
           }
        }
        System.out.println(maxsum+" "+ row);
    }
}
