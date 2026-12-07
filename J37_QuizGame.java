import java.util.Scanner;

public class J37_QuizGame {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] questions={"What is the main func of a router?",
                            "Which  part of the computer is considered the brain?",
                            "What year was facebook launched?",
                            "Who is known as the father of computer?",
                            "What was the first programming language?"};

        String[][] options = {{"1. Storing files", "2.Encrypting data", "3. Directing internet traffic","4. Managing passwords"},
                              {"1. CPU", "2. Harddrive","3. RAM","4. ROM"},
                              {"1. 2000","2. 2004","3. 2006","4. 2008"},
                              {"1. Steve jobs","2. Pappu","3. tappu","4. Charles babbage"},
                              {"1. C","2. c++","3. Fortan","4. py"}};
     
        int[] answers={3,1,2,4,3};
        int score=0;
        int guess;

        System.out.println("*******************************");
        System.out.println("Welcome to the java Quiz game!");
        System.out.println("*******************************");

        for(int i=0;i<questions.length;i++){
            System.out.println(questions[i]);

            for(String option:options[i]){
                System.out.println(option);

            }

            System.out.print("Enter your guess: ");
            guess=sc.nextInt();

            if(guess==answers[i]){
                System.out.println("CORRECT!");
                score++;
            }
            else{
                System.out.println("WRONG!!!!!!!");
            }
        }
        System.out.println("Your final score is: " + score + " out of "+questions.length);
        sc.close();
    }
}
