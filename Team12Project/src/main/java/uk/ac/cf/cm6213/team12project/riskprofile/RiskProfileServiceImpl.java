package uk.ac.cf.cm6213.team12project.riskprofile;

import org.springframework.stereotype.Service;

@Service
public class RiskProfileServiceImpl implements RiskProfileService {

    @Override
    public RiskProfile getProfile() {
        return new RiskProfile(
                "Spencer Snowden",
                "123 Coronation Street",
                "theodorebagwell@gmail.com",
                "07123 456789",
                "2",
                "3 times a week",
                "5 days a week",
                "No",
                "7 Hours per night",
                "Yes",
                "Sometimes",
                "Yes - Breathing",
                "No",
                "3 Units",
                "Yes and No",
                "9",
                "Improve sleep to 8 hours per night"
        );
    }
}

