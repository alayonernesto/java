package challenge;

import java.util.*;

public class Candles {
    public static void main(String[] args) {
        List<Integer> data = new ArrayList<Integer>();
        data.add(1);
        data.add(3);
        data.add(5);
        data.add(7);
        data.add(9);
        birthdayCakeCandles(data);
    }
    public static int birthdayCakeCandles(List<Integer> candles) {

        Optional<Integer> max = Collections.max(candles).describeConstable();//candles.stream().max();
        System.out.println(max.get());

        return 0;
    }
}
