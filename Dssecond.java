import java.util.*;
public class Dssecond {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your String: ");
        String str = sc.nextLine();
        String str1="";
        int n=1;
        int k=0;
        for(int i=0;i<str.length()-1;i++)
        {
             char ch = str.charAt(i);
             char ch1 = str.charAt(i+1);
                 if(ch==ch1)
                 {
                     n++;
                 }
                 else
                {   
                    str1=str1+ch+n;
                    n=1;
                 }
             }
            str1=str1+str.charAt(str.length()-1)+n;
          if(str1.length()<str.length())
          {
              System.out.print(str1);
          }
          else{
              System.out.print(str);
          }
       
    }
    
}
