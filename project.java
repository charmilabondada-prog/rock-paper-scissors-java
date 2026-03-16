import java.util.*;
import java.util.Random.*;

public class project {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Random r= new Random();

        System.out.println("Enter 1 for rock:");
        System.out.println("Enter 2 for paper");
        System.out.println("Enter 3 for scissior");
        int user=sc.nextInt();
        int computer=r.nextInt(3)+1;
        System.out.println("Computer choice:"+computer);
        if(user==computer){
            System.out.println("its a draw");
        }
        else if(user==1 && computer==3 || user==3 && computer==2 || user==2 && computer==1){
            System.out.println("you win");
        }
        else{
            System.out.println("computer wins");
        }



        }
    
        
    }
    

