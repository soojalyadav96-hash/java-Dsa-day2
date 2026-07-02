import java.util.*;
public class Dsaaaaa {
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
                  up=1;
               }
               else if(Character.isLowerCase(ch))
                {
                    low=1;
                }
                else if(ch=='@' || ch=='#' || ch=='$' || ch=='%' || ch=='&' || ch=='*')
                {
                    sp=1;
                }
              else if(Character.isDigit(ch))
                {
                    dg=1;
                }
             
            }
            int miss=4-(up+low+dg+sp);
            System.out.println(Math.max(miss,8-str.length()));
    if(up==1 && low==1 && dg==1 && sp==1 && str.length()>8)
    {
        System.out.println("0");
    }
}
}

