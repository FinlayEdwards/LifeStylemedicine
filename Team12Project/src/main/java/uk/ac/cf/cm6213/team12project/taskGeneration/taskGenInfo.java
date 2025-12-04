package uk.ac.cf.cm6213.team12project.taskGeneration;

import java.time.LocalDate;

public class taskGenInfo {
    private String name;
    private String gender;
    private Integer age;
    private Double bmi;
    private String healthCondition;
    private String targetGoal;
    private String motivation;
    private Integer confidenceLevel;
    private String goalCategory;
    private String experience;
    private LocalDate startDate;
    private Integer duration;

    public String getName() {
        return name;
    }
    public void setName(String name) {
        this.name = name;
    }
    public String getGender() {
        return gender;
    }
    public void setGender(String gender) {
        this.gender = gender;
    }
    public Integer getAge() {
        return age;
    }
    public void setAge(Integer age) {
        this.age = age;
    }
    public Double getBmi() {
        return bmi;
    }
    public void setBmi(Double bmi) {
        this.bmi = bmi;
    }
    public String getHealthCondition() {
        return healthCondition;
    }
    public void setHealthCondition(String healthCondition) {
        this.healthCondition = healthCondition;
    }
    public String getTargetGoal() {
        return targetGoal;
    }
    public void setTargetGoal(String targetGoal) {
        this.targetGoal = targetGoal;
    }
    public String getMotivation() {
        return motivation;
    }
    public void setMotivation(String motivation) {
        this.motivation = motivation;
    }
    public Integer getConfidenceLevel() {
        return confidenceLevel;
    }
    public void setConfidenceLevel(Integer confidenceLevel) {
        this.confidenceLevel = confidenceLevel;
    }
    public String getGoalCategory() {
        return goalCategory;
    }
    public void setGoalCategory(String goalCategory) {
        this.goalCategory = goalCategory;
    }
    public String getExperience() {
        return experience;
    }
    public void setExperience(String experience) {
        this.experience = experience;
    }
    public LocalDate getStartDate() {
        return startDate;
    }
    public void setStartDate(LocalDate startDate) {
        this.startDate = startDate;
    }
    public Integer getDuration() {
        return duration;
    }
    public void setDuration(Integer duration) {
        this.duration = duration;
    }
}
