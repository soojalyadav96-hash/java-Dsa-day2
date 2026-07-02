import java.util.*;
public class Dsaaa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your String: ");
        String str = sc.nextLine();
        int up=0,low=0,dg=0;
        for(char ch:str.toCharArray())
            {
                if(Character.isUpperCase(ch))
                {
                     up++;
                } 
                else if(Character.isLowerCase(ch)) 
                {
                    low++;
                } 
                else if(Character.isDigit(ch))
                {
                    dg++;
                }
        }
        System.out.println("Uppercase: "+up + " Lowercase: "+low+" Digit: "+dg);     
    }
}
