import java.util.Scanner;
import java.util.Random;

public class J38_RockPaperScissor {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);

        String[] choices={"rock","paper","scissors"};
        String playerChoice;
        String computerChoice;
        String playAgain="yes";
        
        do{
        System.out.print("Enter your move (rock,paper,scissors): ");
        playerChoice=sc.nextLine().toLowerCase();

        if(!playerChoice.equals("rock") && 
        !playerChoice.equals("paper") && 
        !playerChoice.equals("scissors")){
            System.out.println("Invalid choice");
            continue;
        }

        Random random=new Random();
        computerChoice=choices[random.nextInt(3)];
        System.out.println("computer choice: "+computerChoice);

        if(playerChoice.equals(computerChoice)){
            System.out.println("It's a tie!!");
        }
        //we can also use ||
        else if(playerChoice.equals("rock") && computerChoice.equals("scissors")){
            System.out.println("You win!!!!");
        }
        else if(playerChoice.equals("paper") && computerChoice.equals("rock")){
            System.out.println("You win!!!!");
        }
        else if(playerChoice.equals("scissors") && computerChoice.equals("paper")){
            System.out.println("You win!!!!");
        }else{
            System.out.println("You lose!");
        }
        System.out.print("Play again(yes/no): ");
        playAgain=sc.nextLine().toLowerCase();

        }while(playAgain.equals("yes"));

        System.out.println("Thanks for playing!!");


        sc.close();
    }
}
