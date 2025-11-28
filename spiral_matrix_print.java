import java.util.ArrayList;

public class spiral_matrix_print {
    public static void main(String[] args) {
        int[][] arr={{1,2,3},{4,5,6},{7,8,9}};
        System.out.println(print(arr));
    }
    public static ArrayList<Integer> print(int[][] arr){
        ArrayList<Integer> ans=new ArrayList<>();
        int m=arr.length,n=arr[0].length;
        int fr=0,lr=m-1,fc=0,lc=n-1;
        while(fr<=lr && fc<=lc){
            for(int i=fc;i<=lc;i++){
                ans.add(arr[fr][i]);
            }
            fr++;
            for(int j=fr;j<=lr;j++){
                ans.add(arr[j][lc]);
            }
            lc--;
            if(fr<=lr){
                for(int k=lc;k>=fc;k--){
                    ans.add(arr[lr][k]);
                }
                lr--;
            }
            if(fc<=lc){
                for(int l=lr;l>=fr;l--){
                    ans.add(arr[l][fc]);
                }
                fc++;
            }
        }

        return ans;
    }
}
