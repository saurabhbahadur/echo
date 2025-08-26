package mighty.echo.dto.responseDto;

import lombok.Data;
import mighty.echo.models.AppUser;

@Data
public class UserResponseDto {

    private String id;
    private String username;
    private String displayName;
    private String email;
    private String avatarUrl;
    private AppUser.Gender gender;
    private String createdAt;
    private String updatedAt;

}
