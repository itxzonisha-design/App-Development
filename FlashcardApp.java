import java.util.ArrayList;
import java.util.Scanner;

class Flashcard {
    String question;
    String answer;
    
    public Flashcard(String question, String answer) {
        this.question = question;
}
public class FlashcardApp {
    static ArrayList<Flashcard>flashcards = new ArrayList<>();
    static Scanner scanner = new Scanner(System.in);
    static int currentCard = 0;
    
    public static void main(String[] args) {
        while (true) {
            System.out.println("1. Add Flashcard");
            System.out.println("2. View Flashcards");
            System.out.println("3. Quiz");
            System.out.println("4. Exit");
            System.out.print(" Choose an option: ");
            int option = scanner.nextInt();
            scanner.nextLine(); // Consume newline left-over
            
            switch (option) {
                case 1:
                    addFlashcard();
                    break;
                case 2:
                    viewFlashcards();
                    break;
                case 3:
                    quiz();
                    break;
                case 4:
                    System.exit(0);
                    break;
                default:
                    System.out.println("Invalid option. Please choose again.");
            }
        }
    }
    
    static void addFlashcard() {
        System.out.print("Enter question");
        String question = scanner.nextLine();
        System.out.print("Enter answer: ");
        String answer = scanner.nextLine();
        flashcards.add(new Flashcard(question, answer));
        System.out.println("Flashcard added sucessfully!");
        
    }
    
    static void viewFlashcards() {
        if (flashcards.isEmpty()) {
            System.out.println("No flashcards available.");
            return;
            
        }
        for (int i = 0; i < flashcards.size(); i++) {
            Flashcard card = flashcards.get(i);
            System.out.println("Question " + (i + 1) + ": " + card.question);
            System.out.println("Answer: " + card.answer);
            System.out.println();
        }
    }
    
    static void quiz() {
        if (flashcards. isEmpty()) {
            System.out.println("No flashcards available.");
            return;
        }
        currentCard = 0;
        while (currentCard < flashcards.size()) {
            Flashcard card =flashcards.get(currentCard);
            System.out.println("Question: " + card.question);
            System.out.print("Enter your answer (or 'show' to see the answer): ");
            String userAnswer = scanner.nextLine();
            if (userAnswer.equalsIgnoreCase("show")) {
                System.out.println("Answer: " + card.answer);
            } else if (userAnswer.equalsIgnoreCase(card.answer))
                System.out.println("Correct!");
            } else {
                    System.out.println("Incorrect. The correct anwser is: " + card.answer);
                    }
            System.out.print("Press 'n' to move to the next questionor any other key to stay on this question: ");
            String choice = scanner.nextLine();
            if (choice.equalsIgnoreCase("n")) {
                currentCard++;
            }
        }
        System.out.println("Quiz completed!");
        
    }
}

   

        
            
            
   
            
                    
        
                
                
            
                
            
        
        
        
    
        
    
            
            
            
        
            
        
        
    
    
                
                
            
            
            
        
    
    



