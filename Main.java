import java.util.Vector;

// Class 1: Question
class Question {
    private int id;
    private String text;
    private String correctAnswer;

    public Question(int id, String text, String correctAnswer) {
        this.id = id;
        this.text = text;
        this.correctAnswer = correctAnswer;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getText() {
        return text;
    }

    public void setText(String text) {
        this.text = text;
    }

    public String getCorrectAnswer() {
        return correctAnswer;
    }

    public void setCorrectAnswer(String correctAnswer) {
        this.correctAnswer = correctAnswer;
    }

    public boolean checkAnswer(String answer) {
        return correctAnswer.equalsIgnoreCase(answer);
    }

    public void displayQuestion() {
        System.out.println(id + ". " + text);
    }
}

// Class 2: Candidate
class Candidate {
    private int id;
    private String name;
    private int score;

    public Candidate(int id, String name) {
        this.id = id;
        this.name = name;
        this.score = 0;
    }

    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getScore() {
        return score;
    }

    public void setScore(int score) {
        this.score = score;
    }

    public void addScore(int points) {
        score = score + points;
    }

    public void displayCandidate() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Score: " + score);
    }
}

// Class 3: Exam
class Exam {
    private String title;
    private Vector<Question> questions;

    public Exam(String title) {
        this.title = title;
        this.questions = new Vector<>();
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public Vector<Question> getQuestions() {
        return questions;
    }

    public void addQuestion(Question question) {
        questions.add(question);
    }

    public void displayExam() {
        System.out.println("Exam: " + title);

        for (Question question : questions) {
            question.displayQuestion();
        }
    }

    public void checkExam(Candidate candidate, String[] answers) {
        for (int i = 0; i < questions.size(); i++) {
            if (questions.get(i).checkAnswer(answers[i])) {
                candidate.addScore(1);
            }
        }
    }
}

// Main class
public class Main {
    public static void main(String[] args) {

        // Create exam
        Exam exam = new Exam("Java Basics Exam");

        // Create questions
        Question q1 = new Question(
                1, "What is Java?", "Programming language"
        );

        Question q2 = new Question(
                2, "Which type stores integers?", "int"
        );

        Question q3 = new Question(
                3, "Which keyword creates an object?", "new"
        );

        // Add questions to exam
        exam.addQuestion(q1);
        exam.addQuestion(q2);
        exam.addQuestion(q3);

        // Create candidates
        Candidate candidate1 = new Candidate(1, "Tamerlan");
        Candidate candidate2 = new Candidate(2, "Temirlan");

        // Candidate answers
        String[] answers1 = {
                "Programming language", "int", "new"
        };

        String[] answers2 = {
                "Programming language", "double", "new"
        };

        // Display exam
        System.out.println("=== ONLINE EXAMINATION SYSTEM ===");
        exam.displayExam();

        // Check answers
        exam.checkExam(candidate1, answers1);
        exam.checkExam(candidate2, answers2);

        // Display results
        System.out.println("\n=== EXAM RESULTS ===");

        candidate1.displayCandidate();

        System.out.println();

        candidate2.displayCandidate();

        // Compare candidates
        System.out.println("\n=== CANDIDATE COMPARISON ===");

        if (candidate1.getScore() > candidate2.getScore()) {
            System.out.println(candidate1.getName()
                    + " has a higher score.");
        } else if (candidate2.getScore() > candidate1.getScore()) {
            System.out.println(candidate2.getName()
                    + " has a higher score.");
        } else {
            System.out.println("Both candidates have equal scores.");
        }
    }
}
