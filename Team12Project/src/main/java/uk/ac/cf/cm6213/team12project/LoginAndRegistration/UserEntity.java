package uk.ac.cf.cm6213.team12project.LoginAndRegistration;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
@Entity
public class UserEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String username;
    private String password;
    private String email;

    public UserEntity(){}

    public UserEntity(String username, String password, String email){
        this.username = username;
        this.password = password;
        this.email = email;
    }
}
