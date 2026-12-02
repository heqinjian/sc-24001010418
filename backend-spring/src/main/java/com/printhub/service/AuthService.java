package com.printhub.service;
import com.baomidou.mybatisplus.core.toolkit.Wrappers;
import com.printhub.context.UserContext;
import com.printhub.entity.User;
import com.printhub.mapper.UserMapper;
import com.printhub.exception.BizException;
import com.printhub.vo.UserVO;
import com.printhub.util.JwtUtil;
import java.util.Map;
import java.nio.charset.StandardCharsets;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;
@Service @RequiredArgsConstructor
public class AuthService {
    private final UserMapper users;
    private final JwtUtil jwt;
    private final BCryptPasswordEncoder passwords=new BCryptPasswordEncoder();
    private User find(String username) {
        return users.selectOne(Wrappers.<User>lambdaQuery().eq(User::getUsername,username));
    }
    // BCrypt limits its input to 72 bytes. Preserve the original 64-character password contract.
    private String input(String password) {
        if(password.getBytes(StandardCharsets.UTF_8).length<=72) return password;
        try {
            return java.util.Base64.getEncoder().encodeToString(java.security.MessageDigest.getInstance("SHA-384").digest(password.getBytes(StandardCharsets.UTF_8)));
        } catch(java.security.NoSuchAlgorithmException e) { throw new IllegalStateException(e); }
    }
    private Map<String,Object> session(User u) { return Map.of("token",jwt.sign(u),"user",UserVO.of(u)); }
    private User create(String username,String password,String role) {
        var user=new User();
        user.setUsername(username);
        String hash=passwords.encode(input(password));
        user.setPasswordHash(password.getBytes(StandardCharsets.UTF_8).length>72 ? "sha384:"+hash : hash);
        user.setRole(role);
        users.insert(user);
        return users.selectById(user.getId());
    }
    @Transactional public Object register(Map<String,Object> body) {
        if (!(body.get("username") instanceof String name) || !name.matches("[A-Za-z0-9_]{3,20}")) throw BizException.invalid("用户名需为 3-20 位字母、数字或下划线");
        if (!(body.get("password") instanceof String password) || password.length()<6 || password.length()>64) throw BizException.invalid("密码长度需为 6-64 位");
        try { return session(create(name,password,"user")); }
        catch(DuplicateKeyException e) { throw new BizException(409,"CONFLICT","用户名已被注册"); }
    }
    public Object login(Map<String,Object> body) {
        if (!(body.get("username") instanceof String name) || !(body.get("password") instanceof String password)) throw BizException.invalid("请输入用户名和密码");
        User user=find(name);
        if(user!=null) {
            String hash=user.getPasswordHash();
            boolean longInput=password.getBytes(StandardCharsets.UTF_8).length>72;
            if(longInput==hash.startsWith("sha384:") && passwords.matches(input(password),longInput?hash.substring(7):hash)) return session(user);
        }
        throw new BizException(401,"UNAUTHORIZED","用户名或密码错误");
    }
    public Object me() {
        User u=users.selectById(UserContext.current().id());
        if(u==null) throw new BizException(401,"UNAUTHORIZED","用户不存在");
        return Map.of("user",UserVO.of(u));
    }
    public void initializeAdmin(String username,String password) {
        if(username==null || password==null || username.isBlank() || password.isBlank()) return;
        if(find(username)==null) create(username,password,"admin");
    }
}
