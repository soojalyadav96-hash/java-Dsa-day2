import java.util.*;
public class ds {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String str = sc.nextLine();
        for(char ch:str.toCharArray())
            {
             int c=(int)ch;
             if(c>=97 && c<=122){
             System.out.print((c-97+1)+" ");
            }
            else if(c>=65 && c<=90){
                System.out.print((c-65+1)+" ");
            }

     
          }
}
}
