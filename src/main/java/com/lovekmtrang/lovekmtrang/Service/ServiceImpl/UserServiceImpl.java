package com.lovekmtrang.lovekmtrang.Service.ServiceImpl;

import com.lovekmtrang.lovekmtrang.Entity.User;
import com.lovekmtrang.lovekmtrang.Repository.UserRepository;
import com.lovekmtrang.lovekmtrang.Service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserServiceImpl implements UserService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Override
    public Optional<User> findbyUsername(String username) {
        return userRepository.findByUsername(username);
    }

    @Override
    public User getByUsernameOrThrow(String username) {
        return userRepository.findByUsername(username).orElseThrow(() -> new UsernameNotFoundException(username));
    }

    @Override
    @Transactional
    public User updateDisplayName(String username, String displayName) {
        User user = getByUsernameOrThrow(username);
        user.setDisplayName(displayName);
        return userRepository.save(user);
    }

    @Override
    @Transactional
    public void changePassword(String username, String oldPassword, String newPassword) {
        User user = getByUsernameOrThrow(username);
        if(!passwordEncoder.matches(oldPassword, user.getPassword())) {
            throw new IllegalArgumentException("Mật khẩu cũ khum đúng rùi");
        }
        user.setPassword(passwordEncoder.encode(newPassword));
        userRepository.save(user);
    }

}
