package mighty.echo.dto.requestDto;

import lombok.Data;
import mighty.echo.models.AppUser;

@Data
public class UserRequestDto {
    private String username;
    private String displayName;
    private String email;
    private String password;
    private String avatarUrl;
    private AppUser.Gender gender;
}
