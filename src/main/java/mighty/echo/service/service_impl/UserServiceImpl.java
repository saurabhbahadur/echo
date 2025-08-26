package mighty.echo.service.service_impl;

import mighty.echo.dto.requestDto.UserRequestDto;
import mighty.echo.dto.responseDto.UserResponseDto;
import mighty.echo.models.AppUser;
import mighty.echo.repository.UserRepository;
import mighty.echo.service.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class UserServiceImpl implements UserService {


    @Autowired
    private UserRepository userRepository;

    private UserResponseDto mapToResponse(AppUser appUser) {

        UserResponseDto userResponseDto = new UserResponseDto();

        userResponseDto.setId(appUser.getId().toString());
        userResponseDto.setUsername(appUser.getUsername());
        userResponseDto.setEmail(appUser.getEmail());
        userResponseDto.setAvatarUrl(appUser.getAvatarUrl());
        userResponseDto.setGender(appUser.getGender());
        userResponseDto.setCreatedAt(appUser.getCreatedAt().toString());
        userResponseDto.setUpdatedAt(appUser.getUpdatedAt().toString());
        return userResponseDto;
    }


    @Override
    public UserResponseDto createUser(UserRequestDto userRequestDto) {

        if (userRepository.existsByEmail(userRequestDto.getEmail())) {
            throw new RuntimeException("Email already registered");
        }

        AppUser appUser = new AppUser();

        appUser.setUsername(userRequestDto.getUsername());
        appUser.setDisplayName(userRequestDto.getDisplayName());
        appUser.setEmail(userRequestDto.getEmail());
        appUser.setPassword(userRequestDto.getPassword());
        appUser.setAvatarUrl(userRequestDto.getAvatarUrl());
        appUser.setGender(userRequestDto.getGender());


        AppUser savedUser = userRepository.save(appUser);
        return mapToResponse(savedUser);
    }

    @Override
    public UserResponseDto getUserById(UUID id) {
        AppUser appUser = userRepository.findById(id).orElseThrow(() -> new RuntimeException("User Not Found"));
        return mapToResponse(appUser);
    }
}
