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
            File fQ = new File("src/sahniprogrammanagementproject/questions.txt"); //file with questions
            File fN = new File("src/sahniprogrammanagementproject/notes.txt"); //file with notes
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
            if (!choices.get(i).equals(correctQ.get(i))) {
                incorrectQ.add(questions.get(i));
            }
            */
            ArrayList<Question> questions = new ArrayList(); //for quizManage object
            QuizManage quiz = new QuizManage(questions);
            
            
            
            //Reading the questions file and load questions, choices and correctA array lists
            for (int i = 0; i < 10; i++) {
                questionString.add(sQ.nextLine());
                for (int j = 0; j < 4; j++) {
                    choices.add(sQ.nextLine());
                }
                correctA.add(sQ.nextLine());
            }//fully loaded questions, choices and correctA file :)
            
            //Instantiate questions and load into quiz objects arrayList of questions
            int counter;
            Question q; //for instantiating questions to put in quiz objects arraylist of question objects
            //10 questions to be instantiated:
            for (int i = 0; i < questionString.size(); i++) {
                ArrayList<String> questionChoices = new ArrayList();
                for (int j = 0; j < 4, j++) {
                    questionChoices.add(choices.get(counter));
                    counter++
                
            }

            q = new Question(questionString.get(i), questionChoices, correctA.get(i));
            questions.add(q);
            //------------------------------------------------------------------------------------------------------------------
            //instantiate question
            //q = new Question(questionString, choices, correctA.get(i));
            //add question to quizManage object arrayList of questions

            /*
            System.out.println(questions);
            System.out.println(choices);
            */
            
            /*
            for (int i = 0; i < 10; i++) { //reading notes and putting in array list
                notes.add(sN.nextLine());
            }*/
            
            //System actually begins
            boolean keepQuizzing = true;
            String name = JOptionPane.showInputDialog("What is your name?");
            while (keepQuizzing) {
                //NOTE: WHEN RANDOMIZING ARRAY LIST, MABYE CREATE COPY (clone) AND RANDOMIZE AND OUTPUT THAT
                //that way we can still keep track of notes to output if needed mabye
                
                //load notes and questions
                //outputQuestion(questionString);
                
                
                keepQuizzing = false; //no longer wants to quiz themselves
            }
            
        }catch (FileNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Error: " + e);
        }
        
    }
    
    public static String outputNotes(ArrayList<String> notes) {
        String msg = "";
        for (int i = 0; i < notes.size(); i++) {
            msg += notes.get(i) + "\n";
        }
        return msg;
    }
    
    
    public static void storeUserAnswers(ArrayList<String> answers) {
        
    }
    
    public static void outputQuestion(ArrayList<String> questions) {
        String msg = "";
        for (int i = 0; i < questions.size(); i++) {
            msg = questions.get(i) + "\n";
            //msg += 4 choices
            JOptionPane.showInputDialog(msg);
        }
    }
    
}
