import java.util.*;
public class stringpolindrome {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter your String: ");
        String str = sc.nextLine();
        int n=str.length();
        Boolean b=true;
        for(int i=0;i<n;i++){
            if(str.charAt(i)==str.charAt(n-i-1)){
               b=true;
            }
            else {
                b=false;
            }
            }
        if(b==true){
            System.out.print("Polindrome");
        }
        else{
            System.out.print("not Polindrome");
        }
    }
    
}
