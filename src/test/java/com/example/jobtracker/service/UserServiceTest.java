package com.example.jobtracker.service;

import com.example.jobtracker.dto.RegisterRequest;
import com.example.jobtracker.exception.DuplicateEmailException;
import com.example.jobtracker.model.User;
import com.example.jobtracker.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.security.crypto.password.PasswordEncoder;

import com.example.jobtracker.dto.RegisterRequest;
import com.example.jobtracker.exception.DuplicateEmailException;
import com.example.jobtracker.model.User;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
public class UserServiceTest {

    @Mock
    private UserRepository userRepository;

    @Mock
    private PasswordEncoder passwordEncoder;

    @InjectMocks
    private UserService userService;

    @Test
    void testSaveUserWithDuplicateEmail() {

        RegisterRequest request = new RegisterRequest();
        request.setName("John Doe");
        request.setEmail("john@gmail.com");
        request.setPassword("John12345");

        when(userRepository.existsByEmail("john@gmail.com"))
                .thenReturn(true);

        assertThrows(DuplicateEmailException.class,
                () -> userService.saveUser(request));

        verify(userRepository, never()).saveAndFlush(any(User.class));
    }

    @Test
    void testSaveUserSuccessfully() {

        RegisterRequest request = new RegisterRequest();
        request.setName("John Doe");
        request.setEmail("JOHN@gmail.com");
        request.setPassword("John12345");

        when(userRepository.existsByEmail("john@gmail.com"))
                .thenReturn(false);

        when(passwordEncoder.encode("John12345"))
                .thenReturn("hashedPassword");

        when(userRepository.saveAndFlush(any(User.class)))
                .thenAnswer(invocation -> invocation.getArgument(0));

        User savedUser = userService.saveUser(request);

        assertEquals("John Doe", savedUser.getName());
        assertEquals("john@gmail.com", savedUser.getEmail());
        assertEquals("hashedPassword", savedUser.getPassword());

        verify(userRepository).saveAndFlush(any(User.class));
    }


}
