package uk.ac.cf.cm6213.team12project.riskprofile;

public class RiskProfile {

    private String name;
    private String bio;

    public RiskProfile(String name, String bio) {
        this.name = name;
        this.bio = bio;
    }

    public String getName() { return name; }

    public String getBio() { return bio; }
}
