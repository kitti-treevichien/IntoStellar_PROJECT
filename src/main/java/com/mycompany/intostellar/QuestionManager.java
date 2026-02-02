/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.intostellar;

/**
 *
 * @author PC
 */
import java.util.List;
import java.util.ArrayList;
import java.util.HashMap;

public class QuestionManager {
    private HashMap<String, List<QuestionClass>> questionMap;

    public QuestionManager() {
        questionMap = new HashMap<>();
        loadQuestions();
    }

    private void loadQuestions() {
        List<QuestionClass> basicQuestions = new ArrayList<>();
        basicQuestions.add(new QuestionClass.qBasic("What are stars primarily made of?", "Hydrogen and helium"));
        basicQuestions.add(new QuestionClass.qBasic("How do stars generate light and heat?", "Through nuclear fusion"));
        basicQuestions.add(new QuestionClass.qBasic("Where are stars born from?", "Gas and dust clouds (nebulae)"));
        basicQuestions.add(new QuestionClass.qBasic("What happens to stars after they reach the end of their life cycle?", "They turn into white dwarfs, neutron stars, or black holes"));
        basicQuestions.add(new QuestionClass.qBasic("What is the Sun, and why is it important for life on Earth?", "A medium-sized star that provides energy for life"));
        questionMap.put("qBasic", basicQuestions);

        List<QuestionClass> intermediateQuestions = new ArrayList<>();
        intermediateQuestions.add(new QuestionClass.qIntermediate("How are stars classified?", "Based on their temperature and luminosity"));
        intermediateQuestions.add(new QuestionClass.qIntermediate("What is the main sequence phase of a star's lifecycle?", "The longest phase, where stars fuse hydrogen into helium"));
        intermediateQuestions.add(new QuestionClass.qIntermediate("What happens to a star when it runs out of hydrogen?", "It expands into a red giant"));
        intermediateQuestions.add(new QuestionClass.qIntermediate("What will happen to smaller stars like the Sun after they become red giants?", "They will shed their outer layers and become white dwarfs"));
        intermediateQuestions.add(new QuestionClass.qIntermediate("Which of the following is true about the Sun?", "It is currently a main sequence star"));
        questionMap.put("qIntermediate", intermediateQuestions);

        List<QuestionClass> expertQuestions = new ArrayList<>();
        expertQuestions.add(new QuestionClass.qExpert("What determines the end of a star's life?", "Its mass"));
        expertQuestions.add(new QuestionClass.qExpert("What happens to the most massive stars at the end of their lives?", "They explode in supernovae, creating neutron stars or black holes"));
        expertQuestions.add(new QuestionClass.qExpert("What is the process of element fusion in a massive star's core called?", "Stellar nucleosynthesis"));
        expertQuestions.add(new QuestionClass.qExpert("What elements are formed in a massive star's core near the end of its life?", "Carbon, oxygen, and iron"));
        expertQuestions.add(new QuestionClass.qExpert("What is a key characteristic of a black hole?", "Its gravity is so strong that not even light can escape"));
        questionMap.put("qExpert", expertQuestions);
    }

    public List<QuestionClass> getQuestionsByLevel(String level) {
        return questionMap.get(level);
    }
}


