package mighty.echo.service;

import mighty.echo.dto.requestDto.UserRequestDto;
import mighty.echo.dto.responseDto.UserResponseDto;

import java.util.UUID;


public interface UserService {

    UserResponseDto createUser(UserRequestDto userRequestDto);
    UserResponseDto getUserById(UUID id);

}
