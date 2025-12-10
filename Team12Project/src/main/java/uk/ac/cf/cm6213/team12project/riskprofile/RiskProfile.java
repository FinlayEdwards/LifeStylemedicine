package uk.ac.cf.cm6213.team12project.riskprofile;

public class RiskProfile {

    private String name;
    private String address;
    private String email;
    private String phone;

    private String fruitVegServings;
    private String processedFoodsFrequency;
    private String exerciseFrequency;
    private String limitedInExercise;
    private String sleepHours;
    private String restedOnWaking;
    private String stressFrequency;
    private String relaxationPractised;
    private String smokingStatus;
    private String alcoholUnitsPerWeek;
    private String feelSupported;
    private String feelLonely;
    private String lifestyleConfidence;

    private String todaysTask;

    public RiskProfile(String name,
                       String address,
                       String email,
                       String phone,
                       String fruitVegServings,
                       String processedFoodsFrequency,
                       String exerciseFrequency,
                       String limitedInExercise,
                       String sleepHours,
                       String restedOnWaking,
                       String stressFrequency,
                       String relaxationPracticed,
                       String smokingStatus,
                       String alcoholUnitsPerWeek,
                       String feelSupported,
                       String feelLonely,
                       String lifestyleConfidence,
                       String todaysTask) {
        this.name = name;
        this.address = address;
        this.email = email;
        this.phone = phone;

        this.fruitVegServings = fruitVegServings;
        this.processedFoodsFrequency = processedFoodsFrequency;
        this.exerciseFrequency = exerciseFrequency;
        this.limitedInExercise = limitedInExercise;
        this.sleepHours = sleepHours;
        this.restedOnWaking = restedOnWaking;
        this.stressFrequency = stressFrequency;
        this.relaxationPractised = relaxationPracticed;
        this.smokingStatus = smokingStatus;
        this.alcoholUnitsPerWeek = alcoholUnitsPerWeek;
        this.feelSupported = feelSupported;
        this.feelLonely = feelLonely;
        this.lifestyleConfidence = lifestyleConfidence;
        this.todaysTask = todaysTask;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    public String getEmail() {
        return email;
    }

    public String getPhone() {
        return phone;
    }

    public String getFruitVegServings() {
        return fruitVegServings;
    }

    public String getProcessedFoodsFrequency() {
        return processedFoodsFrequency;
    }

    public String getExerciseFrequency() {
        return exerciseFrequency;
    }

    public String getLimitedInExercise() {
        return limitedInExercise;
    }

    public String getSleepHours() {
        return sleepHours;
    }

    public String getRestedOnWaking() {
        return restedOnWaking;
    }

    public String getStressFrequency() {
        return stressFrequency;
    }

    public String getRelaxationPracticed() {
        return relaxationPractised;
    }

    public String getSmokingStatus() {
        return smokingStatus;
    }

    public String getAlcoholUnitsPerWeek() {
        return alcoholUnitsPerWeek;
    }

    public String getFeelSupported() {
        return feelSupported;
    }

    public String getFeelLonely() {
        return feelLonely;
    }

    public String getLifestyleConfidence() {
        return lifestyleConfidence;
    }

    public String getTodaysTask() { return todaysTask; }


}
