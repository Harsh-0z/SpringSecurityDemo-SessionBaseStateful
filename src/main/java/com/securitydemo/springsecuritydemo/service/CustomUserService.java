package com.securitydemo.springsecuritydemo.service;


import com.securitydemo.springsecuritydemo.reposiroties.UsersRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import com.securitydemo.springsecuritydemo.entities.User;

import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class CustomUserService implements UserDetailsService {

    private final UsersRepository usersRepository;

    //converting our custom User entity to the spring based UserDetails entity.
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = usersRepository.findByEmail(email)
                .orElseThrow(() -> new UsernameNotFoundException("User not found with email: " + email));

        return new org.springframework.security.core.userdetails.User(
                    user.getEmail(),
                    user.getPassword(),
                    user.getRoles().stream() // convert enum data into standard authority object
                            .map(role -> new SimpleGrantedAuthority("ROLE_"+role.name()))
                            .collect(Collectors.toList())


                    //Collection<? extends GrantedAuthority> getAuthorities();
        );

    }


    public User saveUser(User user) {
        return usersRepository.save(user);
    }


    public List<User> getAllUsers() {
        return usersRepository.findAll();
    }

    public void deleteUser(Long id){
        usersRepository.deleteById(id);
    }

}
