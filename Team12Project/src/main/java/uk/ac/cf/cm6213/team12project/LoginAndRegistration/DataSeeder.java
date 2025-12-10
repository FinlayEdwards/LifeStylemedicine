package uk.ac.cf.cm6213.team12project.LoginAndRegistration;

import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.ArrayList;
import java.util.Collections;

@Configuration
public class DataSeeder {

    @Bean
    CommandLineRunner init(RoleRepository roleRepository) {
        return args -> {
            if (roleRepository.findByName("ROLE_PATIENT") == null) {
                roleRepository.save(new Role(null, "ROLE_PATIENT", new ArrayList<>()));
            }
            if (roleRepository.findByName("ROLE_CLINICIAN") == null) {
                roleRepository.save(new Role(null, "ROLE_CLINICIAN", new ArrayList<>()));
            }
        };
    }

    @Bean
    CommandLineRunner seedClinician(UserRepository userRepository, RoleRepository roleRepository, PasswordEncoder encoder) {
        return args -> {
            if (userRepository.findByUsername("clinician1") == null) {
                Role clinicianRole = roleRepository.findByName("ROLE_CLINICIAN");
                UserEntity clinician = new UserEntity(
                        "clinician1",
                        encoder.encode("Clinician123"),
                        "clinician@gmail.com");

                clinician.setRoles(new ArrayList<>(Collections.singletonList(clinicianRole)));
                userRepository.save(clinician);
            }
        };
    }
}
