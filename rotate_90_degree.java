public class rotate_90_degree {
    public static void main(String[] args) {
        int[][] arr={{1,2,3},{4,5,6},{7,8,9}};
        print(arr);
        for (int i=0;i<arr.length;i++){
            for (int j=0;j<i;j++){
                int temp=arr[i][j];
                arr[i][j]=arr[j][i];
                arr[j][i]=temp;
            }
        }
        System.out.println();
        print(arr);
        System.out.println();
        for (int i = 0; i <arr.length ; i++) {
            int st=0,end=arr[0].length-1;
            while(st<end){
                int temp2=arr[i][st];
                arr[i][st]=arr[i][end];
                arr[i][end]=temp2;
                st++;
                end--;
            }
        }
        print(arr);
    }
    public static void print(int[][] arr){
        for (int[] a:arr){
            for(int ele:a){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
}
