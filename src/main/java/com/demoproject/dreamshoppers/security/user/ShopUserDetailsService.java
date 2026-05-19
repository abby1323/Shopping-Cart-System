package com.demoproject.dreamshoppers.security.user;

import com.demoproject.dreamshoppers.model.User;
import com.demoproject.dreamshoppers.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import java.util.Optional;


@RequiredArgsConstructor
@Service
public class ShopUserDetailsService implements UserDetailsService {

    private final UserRepository userRepository;
    @Override
    public UserDetails loadUserByUsername(String email) throws UsernameNotFoundException {
        User user = Optional.of(userRepository.findByEmail(email)).orElseThrow(
                () -> new UsernameNotFoundException("User Not Found")
        );
        return ShopUserDetails.buildUserDetails(user);
    }
}
