package uk.ac.cf.cm6213.team12project.LoginAndRegistration;

public interface UserService {
    UserEntity registerUser(String user, String password);
    UserEntity loginUser(String username, String password);
}
