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
            File fQ = new File("src/sahniprogrammanagementproject/questions.txt"); //file with questions
            //File fN = new File("src/sahniprogrammanagementproject/"); //file with notes
            Scanner sQ = new Scanner(fQ); //scanner that reads file with questions
            //Scanner sN = new Scanner(fN); //scanner that reads file with notes
            
            ArrayList<String> correctQ = new ArrayList();
            ArrayList<String> incorrectQ = new ArrayList();
            ArrayList<String> questions = new ArrayList(); //array list with all the questions
            ArrayList<String> notes = new ArrayList(); //array list with all the notes
            
            ArrayList<String> choices = new ArrayList();
            //Reading file and putting into array lists
            for (int i = 0; i < 10; i++) { //reading questions and putting in array list
                questions.add(sQ.nextLine());
                for (int j = 0; j < 4; j++) {
                    choices.add(sQ.nextLine());
                }
                
                
            }
            /*
            System.out.println(questions);
            System.out.println(choices);
            */
            
            for (int i = 0; i < questions.size(); i++) {
                
                
            }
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
                outputQuestion(questions);
                
                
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
