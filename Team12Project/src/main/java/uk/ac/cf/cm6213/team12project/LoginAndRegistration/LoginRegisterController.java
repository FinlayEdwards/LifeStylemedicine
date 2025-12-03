package uk.ac.cf.cm6213.team12project.LoginAndRegistration;

import jakarta.validation.Valid;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.ModelAndView;


@Controller
public class LoginRegisterController {

    private  UserService userService;


    public LoginRegisterController(UserService userService) {
        this.userService = userService;
    }

    @GetMapping("/register")
    public ModelAndView showRegistrationForm(){
        ModelAndView mv = new ModelAndView("auth/register");
        RegistrationDto user = new RegistrationDto();
        mv.addObject("user",user);

        return mv;
    }

    @PostMapping("/register")
    public ModelAndView registerUser(@Valid @ModelAttribute("user") RegistrationDto user
            ,BindingResult result){

        ModelAndView mv = new ModelAndView("auth/register");

        ModelAndView mv2 = new ModelAndView("redirect:/login?success");

        ModelAndView mv3 = new ModelAndView("redirect:/register?error");

        UserEntity existingUsersEmail = userService.findByEmail(user.getEmail());
        if (existingUsersEmail != null && existingUsersEmail.getEmail() != null && !existingUsersEmail.getEmail().isEmpty()) {
            return mv3;
        }
        UserEntity existingUsersUsername = userService.findByUsername(user.getUsername());
        if  (existingUsersUsername != null && existingUsersUsername.getUsername() != null && !existingUsersUsername.getUsername().isEmpty()) {
            return mv3;
        }
        if  (result.hasErrors()){
            mv.addObject(
                    "user",user);
            return mv;
        }

        userService.registerUser(user);
        return mv2;
    }

    @GetMapping("/login")
    public ModelAndView showLoginForm(){
        ModelAndView mv = new ModelAndView("auth/login");
        mv.addObject("user", new UserEntity());


        return mv;
    }

}