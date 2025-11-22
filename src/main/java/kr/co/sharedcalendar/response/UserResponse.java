package kr.co.sharedcalendar.response;

import io.swagger.v3.oas.annotations.media.Schema;
import kr.co.sharedcalendar.entity.UserEntity;

public record UserResponse(
        @Schema(example = "200") int code,
        User user
) {
    public record User(
            Long id,
            @Schema(example = "lupin") String loginId
    ) {
        public static User create(UserEntity entity) {
            return new User(entity.getId(), entity.getLoginId());
        }
    }
}
