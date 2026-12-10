/*
Jastej Sahni, Ruiqi Yin, Jai Chowdhury
Mr. Cutten

 */
package ruiqijaijastejics4ustudysystem;

import javax.swing.JOptionPane;
import java.util.ArrayList;
import java.util.Scanner;
import java.io.File;
import java.io.FileNotFoundException;

public class RuiqiJaiJastejICS4UStudySystem {

    public static void main(String[] args) {
        try {
            //create files and scanners
            File fQ = new File("src/ruiqijaijastejics4ustudysystem/questions.txt"); //file with questions
            File fN = new File("src/ruiqijaijastejics4ustudysystem/notes.txt"); //file with notes
            Scanner sQ = new Scanner(fQ); //scanner that reads file with questions
            Scanner sN = new Scanner(fN); //scanner that reads file with notes

            //create array lists for questions, choices for questions, correct choices/answers to question, notes, questions that were incorrect
            ArrayList<String> questionString = new ArrayList();
            String correctAnswer;
            ArrayList<String> choices = new ArrayList(); //choices for the questions (a, b, c, d)
            ArrayList<String> correctA = new ArrayList(); //correct answers of questions (a, b, c, d)
            ArrayList<String> notes = new ArrayList(); //array list with all the notes for each question
            ArrayList<String> incorrectQ = new ArrayList(); //which questions were answered incorrectly
            /*
            if (!choices.get(i).equals(correctQ.get(i))) {+
                incorrectQ.add(questions.get(i));
            }
             */
            ArrayList<Question> questions = new ArrayList(); //for quizManage object
            quizManage quiz = new quizManage(questions);

            //Reading the questions file and load questions, choices and correctA array lists
            for (int i = 0; i < 10; i++) {
                questionString.add(sQ.nextLine());
                for (int j = 0; j < 4; j++) {
                    choices.add(sQ.nextLine());
                }
                correctA.add(sQ.nextLine());
            }//fully loaded questions, choices and correctA file :)

            //Instantiate questions and load into quiz objects arrayList of questions
            int counter = 0;
            Question q; //for instantiating questions to put in quiz objects arraylist of question objects
            //10 questions to be instantiated:
            for (int i = 0; i < questionString.size(); i++) {
                //instantiates new array list as to change reference to memory so that a seperate array for choices for each question remains
                ArrayList<String> questionChoices = new ArrayList();
                for (int j = 0; j < 4; j++) {
                    questionChoices.add(choices.get(counter));
                    counter++;
                }
                q = new Question(questionString.get(i), questionChoices, correctA.get(i));
                questions.add(q);
            } //questions array list is fully loaded :) (index 0-9 for the ten questions so question 1 is at index 0)
            //------------------------------------------------------------------------------------------------------------------

            //Reading notes file and loading into array list
            for (int i = 0; i < 10; i++) {
                notes.add(sN.nextLine());
            }

            //System actually begins
            boolean keepQuizzing = true;
            String userAnswer;
            //ASK FOR STUDENT NAME:
            String name = JOptionPane.showInputDialog("What is your name?");

            while (keepQuizzing) {
                //Output notes
                JOptionPane.showMessageDialog(null, outputNotes(notes));
                //Output questions and get user to answer them
                outputQuestion(questions); //outputs questions and user answers them
                int finalScore = quiz.calculateScore(1); //calculates the score in type 1

                if (finalScore == 10) { // if the user gets perfect
                    JOptionPane.showMessageDialog(null, "Congratulations " + name + "! You got a perfect score!"); // display a congratulations message
                    String[] options = {"Exit", "Notes", "Retake"}; // 3 Options split into an array for an after menu
                    int choice = JOptionPane.showOptionDialog(null, "Would you like to review further?", "Quiz Completed", JOptionPane.DEFAULT_OPTION, JOptionPane.QUESTION_MESSAGE, null, options, options[0]);

                    if (choice == 0 || choice == -1) { // if choice is exit then quit program
                        keepQuizzing = false;
                    } else if (choice == 1) { // if choice is review notes, review notes, then end program
                        JOptionPane.showMessageDialog(null, outputNotes(notes));
                        keepQuizzing = false;
                    } else if (choice == 2) { // if choice is to retake, allow a retake
                        for (int i = 0; i < questions.size(); i++) {
                            questions.get(i).setUserAnswer(null);
                        }
                    }

                } else {
                    JOptionPane.showMessageDialog(null, "Your score is: " + finalScore + "...");
                    JOptionPane.showMessageDialog(null, outputTargetedNotes(notes, questions, quiz));
                    for (int i = 0; i < questions.size(); i++) {
                        questions.get(i).setUserAnswer(null);
                    }
                    keepQuizzing = true;
                }

                //CHECK SCORE
                /* PSEUDOCODE
                IF (SCORE != 10) {
                    SHOW TARGETED NOTES
                    WHILE LOOP WILL RESTART AFTER THAT
                }ELSE {  //THE SCORE IS 10
                    CONGRATULATIONS MESSAGE
                    FINAL MENU (with 3 buttons, exit, show all notes and retake)
                    3 buttons in form of if, else if, else
                    if (exit button clicked) {
                        keepQuizzing = false;
                    }else if (show notes button clicked){
                        show all notes before asking this again
                        mabye have to have another while loop?
                    }else { //wants to retake
                        nothing in here. while loop will restart
                    }
                }
                 */
                //CHECK SCORE
                /* PSEUDOCODE
                IF (SCORE != 10) {
                    SHOW TARGETED NOTES
                    WHILE LOOP WILL RESTART AFTER THAT
                }ELSE {  //THE SCORE IS 10
                    CONGRATULATIONS MESSAGE
                    FINAL MENU (with 3 buttons, exit, show all notes and retake)
                    3 buttons in form of if, else if, else
                    if (exit button clicked) {
                        keepQuizzing = false;
                    }else if (show notes button clicked){
                        show all notes before asking this again
                        mabye have to have another while loop?
                    }else { //wants to retake
                        nothing in here. while loop will restart
                    }
                }
                 */
                keepQuizzing = false; //no longer wants to quiz themselves
            }

        } catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e);
        }

    }

    public static String outputChoices(ArrayList<String> choices) {
        String msg = "";
        for (int i = 0; i < choices.size(); i++) {
            msg += "\n" + (char) ('A' + i) + ") " + choices.get(i);
        }
        return msg;
    }

    /**
     * Output the targeted notes from wrong answers given
     *
     * @param notes
     * @param questions
     * @param quiz
     * @return
     */
    public static String outputTargetedNotes(ArrayList<String> notes, ArrayList<Question> questions, quizManage quiz) {
        String msg = ""; // declares message var
        ArrayList<Question> incorrectQ = quiz.getIncorrectQuestions(); // creates an arraylist to store incorrect questions
        for (int i = 0; i < questions.size(); i++) { // for each question
            for (int j = 0; j < incorrectQ.size(); j++) { // for each option
                if (incorrectQ.get(j) == questions.get(i)) { // if the incorrect answer matches up with a question, get the corresponding note and add it to the message.
                    msg += notes.get(i) + "\n\n"; // add to message
                }
            }
        }
        return msg; // return the output to the main method

    }

    public static String outputNotes(ArrayList<String> notes) {
        String msg = "";
        for (int i = 0; i < notes.size(); i++) {
            msg += notes.get(i) + "\n\n";
        }
        return msg;
    }

    public static void outputQuestion(ArrayList<Question> questions) {
        String msg;
        for (int i = 0; i < questions.size(); i++) {
            msg = questions.get(i).getQuestion() + "\n";
            msg += outputChoices(questions.get(i).getChoices());
            //gets and stores the users answer to the question
            questions.get(i).setUserAnswer(JOptionPane.showInputDialog(msg));
        }
    }

}
