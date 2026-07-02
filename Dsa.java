import java.util.*;
public class Dsa{
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your String: ");
        String str = sc.nextLine();
        int c=0;
        for(char ch:str.toCharArray())
            {
            if(ch==' ')
                {
                c++;
            }
        }
        System.out.println(c);
       
    }
}