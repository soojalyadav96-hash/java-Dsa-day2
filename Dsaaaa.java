import java.util.*;
public class Dsaaaa {
      public static void main(String[] args) 
      {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your String: ");
        String str = sc.nextLine();
        int up=0,low=0,dg=0,sp=0;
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
                else if(ch=='@' || ch=='#' || ch=='$' || ch=='%' || ch=='&' || ch=='*')
                {
                    sp++;
                }
              else if(Character.isDigit(ch))
                {
                    dg++;
                }
             
            }
    if(up<1 || low<1 || dg<1 || sp<1)
    {
        System.out.println("bad password");
    }
    else
    {
        System.out.println("good password");
    }
}
}
