package uk.ac.cf.cm6213.team12project.riskprofile;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import static org.mockito.BDDMockito.given;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(RiskProfileController.class)
@AutoConfigureMockMvc(addFilters = false)
class RiskProfileControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RiskProfileService riskProfileService;

    @Test
    void shouldShowProfilePageWithProfileInModel() throws Exception {

        RiskProfile fakeProfile = new RiskProfile(
                "Test User",
                "123 Test Street",
                "test@example.com",
                "01234567890",
                "5-a-day",
                "Sometimes",
                "Walking",
                "Limited exercise",
                "7–8 hours",
                "Rested",
                "Sometimes",
                "Often",
                "Non-smoker",
                "10",
                "Supported",
                "Not lonely",
                "High",
                "Improve sleep"
        );

        given(riskProfileService.getProfile()).willReturn(fakeProfile);

        mockMvc.perform(get("/profile"))
                .andExpect(status().isOk())
                .andExpect(view().name("riskprofile/profile"))
                .andExpect(model().attributeExists("profile"))
                .andExpect(content().string(
                        org.hamcrest.Matchers.containsString("Test User")
                ));
    }
}
