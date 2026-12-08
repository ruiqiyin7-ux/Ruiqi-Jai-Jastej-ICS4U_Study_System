/**
 * Ruiqi Y. Jai C., Jastej S.
 * 12/08/26
 * Creates a new class called Question. The attributes for this class are: 
   -Question
   -List of choices
   -User's answer
   -Correct answer
 */

package ruiqijaijastejics4ustudysystem;

import java.util.ArrayList;

public class Question {

    //Attributes of a Question: 
    private String question;
    private ArrayList<String> choices;
    private String userAnswer;
    private String correctAnswer;
    
    /**
     * Constructor to create a question.
     * 
     * @param question - the question
     * @param choices - the list of choices
     * @param correctAnswer - the correct answer
     */
    public Question(String question, ArrayList<String> choices, String correctAnswer) {
        this.question = question;
        this.choices = choices;
        this.correctAnswer = correctAnswer;
    }
    
    /**
     * 
     * @return the question
     */
    public String getQuestion() {
        return question;
    }
    
    /**
     * 
     * @return the choices
     */
    public ArrayList<String> getChoices() {
        return choices;
    }
    
    /**
     * 
     * @return the user's answer
     */
    public String getUserAnswer() {
        return userAnswer;
    }
    
    /**
     * 
     * @return the correct answer
     */
    public String getCorrectAnswer() {
        return correctAnswer;
    }
    
    /**
     * 
     * 
     */
    public void setUserAnswer() {
        
    }
}
