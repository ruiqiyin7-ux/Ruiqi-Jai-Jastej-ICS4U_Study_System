/**
 * Ruiqi Y. Jai C., Jastej S.
 * 12/08/26
 * Creates a new class called Question. The attributes for this class are:
 * -Question
 * -List of choices
 * -User's answer
 * -Correct answer
 */
package ruiqijaijastejics4ustudysystem;

import java.util.ArrayList;

public class Question {
    //Attributes of a Question: 
    private String question; //Stores the question
    private ArrayList<String> choices; //4-5 multiple choice answers.
    private String userAnswer; //Store the user's answer
    private String correctAnswer; //Store the correct answer
    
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
     * Accessor method to get the question.
     *
     * @return the question
     */
    public String getQuestion() {
        return question;
    }

    /**
     * Accessor method to get the choices, formatted as: A) B) C) D) E)
     *
     * @return the choices
     */
    public ArrayList<String> getChoices() {
        
        //Format the list of choices.
        String formattedChoices = "";
        
        //For each choice, assign it with a capital letter starting from A.
        /*
        for (int i = 0; i < choices.size(); i++) {
            formattedChoices += (char)('A' + i) + ") " + choices.get(i) + "\n";
        }
        */
        return choices;
    }
        

    /**
     * Accessor method to get the user's answer.
     *
     * @return the user's answer
     */
    public String getUserAnswer() {
        return userAnswer;
    }

    /**
     * Accessor method to get the correct answer.
     *
     * @return the correct answer
     */
    public String getCorrectAnswer() {
        return correctAnswer;
    }

    /**
     * Mutator method to set the user's choices.
     * 
     * @param answer - the user's answer.
     */
    public void setUserAnswer(String answer) {
        this.userAnswer = answer;
    }
}
