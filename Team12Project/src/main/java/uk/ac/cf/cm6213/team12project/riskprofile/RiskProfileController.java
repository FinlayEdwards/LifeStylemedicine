package uk.ac.cf.cm6213.team12project.riskprofile;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class RiskProfileController {

    private final RiskProfileService riskProfileService;

    public RiskProfileController(RiskProfileService riskProfileService) {
        this.riskProfileService = riskProfileService;
    }

    @GetMapping("/profile")
    public String ShowProfile(Model model) {
        RiskProfile profile = riskProfileService.getProfile();
        model.addAttribute("profile", profile);
        return "riskprofile/profile";
    }
}
