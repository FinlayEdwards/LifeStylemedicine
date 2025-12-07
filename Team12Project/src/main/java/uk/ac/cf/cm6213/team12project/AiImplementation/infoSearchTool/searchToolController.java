package uk.ac.cf.cm6213.team12project.AiImplementation.infoSearchTool;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.servlet.ModelAndView;
import uk.ac.cf.cm6213.team12project.LoginAndRegistration.UserEntity;
import uk.ac.cf.cm6213.team12project.LoginAndRegistration.UserRepository;
import uk.ac.cf.cm6213.team12project.LoginAndRegistration.UserService;

@Controller
public class searchToolController {

    private UserRepository userRepository;
    private UserService userService;
    public searchToolController(UserService userService, UserRepository userRepository) {
        this.userService = userService;
        this.userRepository = userRepository;
    }

    @GetMapping("/infoSearch")
    public ModelAndView searchTool() {
        Authentication auth = SecurityContextHolder.getContext().getAuthentication();
        ModelAndView mv = new ModelAndView("InfoSearch");

        String username = auth.getName();
        UserEntity user = userService.findByUsername(username);

        mv.addObject("user",user);

        return mv;
    }
}
