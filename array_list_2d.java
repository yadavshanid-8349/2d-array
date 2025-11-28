import java.util.ArrayList;

public class array_list_2d {
    public static void main(String[] args) {
        ArrayList<Integer> a=new ArrayList<>();
        a.add(10); a.add(20); a.add(30);
        ArrayList<Integer> b=new ArrayList<>();
        b.add(11); b.add(205); b.add(390);
        ArrayList<Integer> c=new ArrayList<>();
        c.add(16); c.add(28); c.add(38);
        ArrayList<ArrayList<Integer>> arr=new ArrayList<>();
        arr.add(a); arr.add(b); arr.add(c);
        System.out.println(arr);
        for (int i = 0; i < arr.size(); i++) {
            for (int j=0;j<arr.get(i).size();j++){
                System.out.print(arr.get(i).get(j)+" ");
            }
            System.out.println();
        }
        for (ArrayList<Integer> list:arr){
            for (int ele:list){
                System.out.print(ele+" ");
            }
            System.out.println();
        }
    }
}
