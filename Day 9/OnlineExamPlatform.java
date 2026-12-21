public class OnlineExamPlatform {
    
}
abstract class Question {

    String questionText;
    final int maxMarks;

    Question(String text, int marks) {
        questionText = text;
        maxMarks = marks;
    }

    abstract int evaluate(String answer);

    void display() {
        System.out.println("Question: " + questionText);
        System.out.println("Maximum Marks: " + maxMarks);
    }
}

class MCQ extends Question {

    String correctAnswer;

    MCQ(String text, int marks, String correct) {
        super(text, marks);
        correctAnswer = correct;
    }

    int evaluate(String answer) {
        if (answer.equalsIgnoreCase(correctAnswer)) {
            return maxMarks;
        }
        return 0;
    }
}

class Descriptive extends Question {

    Descriptive(String text, int marks) {
        super(text, marks);
    }

    int evaluate(String answer) {
        if (answer.length() >= 50) {
            return maxMarks;
        }
        return 0;
    }
}

class OnlineExamPlatformApp {
    public static void main(String[] args) {

        Question q1 = new MCQ("Java is a programming language?", 5, "Yes");

        Question q2 = new Descriptive("Explain OOP concepts", 10);

        q1.display();
        System.out.println("Marks: " + q1.evaluate("Yes"));

        System.out.println();

        q2.display();
        System.out.println("Marks: " + q2.evaluate(
            "OOP includes inheritance, polymorphism, abstraction and encapsulation."
        ));
    }
}