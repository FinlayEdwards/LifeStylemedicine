package uk.ac.cf.cm6213.team12project.riskprofile;

import org.springframework.stereotype.Service;

@Service
public class RiskProfileServiceImpl implements RiskProfileService {

    @Override
    public RiskProfile getProfile() {
        return new RiskProfile(
                "Spencer",
                "Healthy"
        );
    }
}
