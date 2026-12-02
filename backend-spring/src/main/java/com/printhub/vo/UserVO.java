package com.printhub.vo;
import com.printhub.entity.User;
import java.time.LocalDateTime;
import com.fasterxml.jackson.annotation.JsonFormat;
public record UserVO(long id,String username,String role,@JsonFormat(pattern="yyyy-MM-dd HH:mm:ss") LocalDateTime createdAt) {
    public static UserVO of(User user) { return new UserVO(user.getId(),user.getUsername(),user.getRole(),user.getCreatedAt()); }
}
