package challenge;

import java.util.Arrays;

public class Staircase {
    public static void main(String[] args) {

   // printStep(3,5);
      staircase(6,6);
    }

    public static int staircase(int n, int total){

        if(n==-1)
            return 0;
        printStep(n-1,total-n+1);

       return staircase(n-1, total);

    }

    private static void printStep(int n, int m){
        if(n==-1)
            return;
        char[] charArray = new char[n+m];
        Arrays.fill(charArray, ' ');
        for(int i =1;i<n;i++)
            charArray[i] = ' ';

        for(int i =n;i<n+m;i++)
            charArray[i] = '#';

        String repeatedString = new String(charArray);
        System.out.println(repeatedString+repeatedString.length());
    }
}
