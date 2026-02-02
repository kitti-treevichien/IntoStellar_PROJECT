/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.intostellar;

/**
 *
 * @author PC
 */
public class QuestionClass {
    private String question;
    private String answer;

    public QuestionClass(String question, String answer) {
        this.question = question;
        this.answer = answer;
    }
    
    public String getQuestion() {
            return question;
        }

    public String getAnswer() {
        return answer;
    }

    public String getLevel() {
        return this.getClass().getSimpleName();
    }
    
public static class qBasic extends QuestionClass {
    public qBasic(String question, String answer) {
        super(question, answer);
        }
    }

public static class qIntermediate extends QuestionClass {
    public qIntermediate(String question, String answer) {
        super(question, answer);
        }
    }

public static class qExpert extends QuestionClass {
    public qExpert(String question, String answer) {
        super(question, answer);
        }
    }
}
