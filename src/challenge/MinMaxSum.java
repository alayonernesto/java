package challenge;

import java.util.ArrayList;
      import java.util.Arrays;
import java.util.List;

public class MinMaxSum {
    public static void main(String[] args) {
//
List<Integer> data = new ArrayList<Integer>();
//        data.add(1);
//        data.add(3);
//        data.add(5);
//        data.add(7);
//        data.add(9);
        minMaxSum(data);

    }
    public static void minMaxSum(List<Integer> arr) {
        long[] sums = new long[arr.size()];
        for(int i = 0; i<arr.size();i++){
            for(int j =0 ; j<arr.size() ; j++){
                if(i!=j)
                    sums[i]+=arr.get(j);
            }

        }
        System.out.println(Arrays.stream(sums).min().getAsLong() +" " +Arrays.stream(sums).max().getAsLong());
    }
}