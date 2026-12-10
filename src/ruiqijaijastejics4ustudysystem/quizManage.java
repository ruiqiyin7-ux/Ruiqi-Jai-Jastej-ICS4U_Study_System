/*
Jastej Sahni, Ruiqi Yin, Jai Chowdhury
Mr. Cutten
Tuesday, December 12, 2026
Handles logic like random questions, running quizzes, getting incorrect answers, calculating scores
 */
package ruiqijaijastejics4ustudysystem;

import java.util.ArrayList; //import for array list
import java.util.Random; //import for random index

public class quizManage {

    private ArrayList<Question> questions;
    //used to figure out what notes to dispaly to help them before attempting the quiz another time
    private ArrayList<Question> incorrectQuestions;
    //used to store the incorrect questions the user inputs
    private int score;
    // holds the users score

    /**
     * //constructor chain
     *
     * @param questions
     */
    public quizManage(ArrayList<Question> questions) { //constructor needs questions to manage
        this.questions = questions; // declares questions
        this.incorrectQuestions = new ArrayList<Question>(); // declares incorrect questions as array list
        this.score = questions.size(); // sets score to question size

    }

    /**
     * puts questions in a random order
     */
    public void randomizeQuestions() {
        for (int i = 0; i < questions.size(); i++) {
            int index1 = (int) (Math.random() * questions.size()); //sets index 1 to a random number out of the size (10)
            int index2 = (int) (Math.random() * questions.size()); //sets a second index to a random number out of size 10

            Question temp = questions.get(index1); // sets and declares a temp variable to swap the second random index with
            questions.set(index1, questions.get(index2)); // sets the swaps the current random indexes
            questions.set(index2, temp); // replaces index 2 with the temp var
        }
    }

    /**
     * get incorrect questions from input
     *
     * @return - list of incorrect questions
     */
    /**
     * Gets all questions that the user answered incorrectly creates a new
     * ArrayList to store incorrect questions each time the method is called
     * preventing duplicates
     *
     * @return
     */
    public ArrayList<Question> getIncorrectQuestions() {
        incorrectQuestions = new ArrayList<Question>(); // creates a new empty ArrayList to prevent duplicate entries
        for (int i = 0; i < questions.size(); i++) { // loops through every question in the ArrayList
            Question q = questions.get(i); // gets the current question object
            if (q.getUserAnswer() == null || !q.getUserAnswer().equalsIgnoreCase(q.getCorrectAnswer())) {
                incorrectQuestions.add(q); // adds incorrectly answered question to the ArrayList
            }
        }

        return incorrectQuestions; // returns the ArrayList containing all incorrectly answered questions
    }

    //- JASTEJ
    public ArrayList<Question> getQuestions() {
        for (int i = 0; i < questions.size(); i++) { // scans through question rry
            Question q = questions.get(i); // create question object that gets the current question
            if (!q.getUserAnswer().equals(q.getCorrectAnswer())) {
                incorrectQuestions.add(q); // wrong question put in list of correct ones

            }

        }
        return incorrectQuestions; //return to list for usability
    }

    /**
     * calculate score for out of 10
     *
     * @param type
     * @return
     */
    public int calculateScore(int type) {
        getIncorrectQuestions(); // makes sure list is current
        int correct = questions.size() - incorrectQuestions.size();
        if (type == 1) { // type represents which type of calculation is done
            return correct; //score out of 10
        } else {
            return (int) ((correct / (double) score) * 100); // get percentage

        }

    }
}
