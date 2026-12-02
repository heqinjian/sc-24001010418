package com.printhub.context;
import com.printhub.exception.BizException;
public record UserContext(long id,String role) {
    private static final ThreadLocal<UserContext> CURRENT=new ThreadLocal<>();
    public static void set(UserContext user) { CURRENT.set(user); }
    public static UserContext current() { return CURRENT.get(); }
    public static void clear() { CURRENT.remove(); }
    public void requireAdmin() {
        if (!"admin".equals(role)) throw new BizException(403,"FORBIDDEN","权限不足");
    }
}
