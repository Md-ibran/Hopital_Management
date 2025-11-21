package com.talibansari0104.HospitalManagementSystem.security;

import com.talibansari0104.HospitalManagementSystem.dto.auth.LoginRequestDto;
import com.talibansari0104.HospitalManagementSystem.dto.auth.LoginResponseDto;
import com.talibansari0104.HospitalManagementSystem.dto.auth.SignupResponseDto;
import com.talibansari0104.HospitalManagementSystem.entity.User;
import com.talibansari0104.HospitalManagementSystem.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtils authUtils;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;
    private final PasswordEncoder passwordEncoder;
    public LoginResponseDto login(LoginRequestDto loginRequestDto) {
        Authentication authenticate = authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(), loginRequestDto.getPassword())
        );

        User user = (User) authenticate.getPrincipal();
        String token = authUtils.genrateAccessToken(user);
        System.out.println(user);
        System.out.println(token);
        return new LoginResponseDto(token, user.getId());

    }

    public SignupResponseDto signup(LoginRequestDto signupRequestDto) {
        User user = userRepository.save(
                User.builder()
                        .username(signupRequestDto.getUsername())
                        .password(passwordEncoder.encode(signupRequestDto.getPassword()))
                        .build()
        );
        return modelMapper.map(user, SignupResponseDto.class);
    }
}
