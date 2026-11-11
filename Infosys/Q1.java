import java.io.*;
import java.util.StringTokenizer;
import java.nio.charset.*;

public class Q1{
    public static void main(String[]args) throws IOException{
        String text = new String (System.in.readAllBytes(),StandardCharsets.US_ASCII);
        StringTokenizer tokens = new StringTokenizer(text);
        char[] digits = tokens.nextToken().toCharArray();

        int n = digits.length;

        int i = n-2;

        while(i > 0 && digits[i] >= digits[i+1]){
            i--;
        }

        if (i < 0){
            System.out.println(-1);
            return;
        }

        int j = n-1;
        while (digits[i]>= digits[j]){
            j--;
        }

        char temp = digits[j];
            digits[j]=digits[i];
            digits[i]=temp;
        
            int left = i+1;
            int right = n-1;
        while (left < right){
            temp = digits[left];
            digits[left] = digits [right];
            digits [right] = temp;
            left ++;
            right --;
        }
        System.out.println(new String(digits));
    }

}