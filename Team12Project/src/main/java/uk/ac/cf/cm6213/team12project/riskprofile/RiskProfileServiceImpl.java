package uk.ac.cf.cm6213.team12project.riskprofile;

import org.springframework.stereotype.Service;

@Service
public class RiskProfileServiceImpl implements RiskProfileService {

    @Override
    public RiskProfile getProfile() {
        return new RiskProfile(
                "Spencer Snowden",
                "Healthy",
                "2",
                "3 times a week",
                "5 days a week",
                "No",
                "7 hours",
                "Yes",
                "Sometimes",
                "Yes – meditation",
                "No",
                "3",
                "Yes and No",
                "9",
                "Improve sleep to 8 hours per night"
        );
    }
}

