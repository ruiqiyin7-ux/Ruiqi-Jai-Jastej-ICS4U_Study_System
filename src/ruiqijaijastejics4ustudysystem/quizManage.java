/*
Jastej Sahni, Ruiqi Yin, Jai Chowdhury
Mr. Cutten
Tuesday, December 12, 2026
Handles logic like random questions, running quizzes, getting incorrect answers, calculating scores
 */
package ruiqijaijastejics4ustudysystem;

import java.util.ArrayList;


public class quizManage {
    private ArrayList<Question> questions;
    //used to figure out what notes to dispaly to help them before attempting the quiz another time
    private ArrayList<Question> incorrectQuestions;
    private int score;

    public quizManage(ArrayList<Question> questions) {
        this.questions = questions;
        
    }

    public void randomizeQuestions() {
    
    }
    
    public ArrayList<Question> getIncorrectQuestions() {
        
        
    }
    
    public int calculateScore() {
        
    }
    
}
