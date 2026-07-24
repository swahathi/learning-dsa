
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String s = sc.next();
        StringBuilder sb = new StringBuilder(s);
        boolean isValid=true;
       
        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == '{') {
                for (int j = i + 1; j < sb.length(); j++) {
                    if (sb.charAt(j) == '}') {
                     
                        sb.deleteCharAt(j);
                        sb.deleteCharAt(i);
                        
                        i--;
                        break;
                    }
                }
            }
        }
        for (int i = 0; i < sb.length(); i++) {
            if (sb.charAt(i) == '{'||s.charAt(i)=='}'){
                isValid=false;
            }
    
    }
    if(isValid){
        System.out.println("String is valid");
    }
    else{
        System.out.println("String is not valid");
    }
}}