package com.printhub.dto;
import jakarta.validation.GroupSequence;
import jakarta.validation.constraints.AssertTrue;
import com.fasterxml.jackson.annotation.JsonIgnore;
import io.swagger.v3.oas.annotations.media.Schema;
@GroupSequence({RegisterDTO.class,RegisterDTO.Username.class,RegisterDTO.Password.class})
public record RegisterDTO(@Schema(type="string",description="3 至 20 位字母、数字或下划线") Object username,
                          @Schema(type="string",description="6 至 64 位密码") Object password) {
    interface Username {}
    interface Password {}
    @JsonIgnore @AssertTrue(groups=Username.class,message="用户名需为 3-20 位字母、数字或下划线")
    public boolean isUsernameValid() { return username instanceof String s && s.matches("[A-Za-z0-9_]{3,20}"); }
    @JsonIgnore @AssertTrue(groups=Password.class,message="密码长度需为 6-64 位")
    public boolean isPasswordValid() { return password instanceof String s && s.length()>=6 && s.length()<=64; }
}
