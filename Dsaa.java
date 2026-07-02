import java.util.*;
public class Dsaa {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your String: ");
        String str = sc.nextLine();
        for(char ch:str.toCharArray())
            {
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o' || ch=='u' || ch=='A' || ch=='E' || ch=='I' || ch=='O' || ch=='U')
                {
                System.out.print(ch+"");
            }
        }
        
       
    }
}
