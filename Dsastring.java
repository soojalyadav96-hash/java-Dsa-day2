import java.util.*;
public class Dsastring {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your String: ");
        String str = sc.nextLine();
        System.out.print("Enter your length back: ");
        int n=sc.nextInt();
        n=n%26;
        for(char ch:str.toCharArray())
            { 
                int c=(int)ch;
                if(c-n>=97){
                    c=c-n;
                    char d=(char)c;
                    System.out.print(d+"");
                }
                else{
                    c=c+26-n;
                    char d=(char)c;
                    System.out.print(d+"");            
                 }
                }
    }  
}
