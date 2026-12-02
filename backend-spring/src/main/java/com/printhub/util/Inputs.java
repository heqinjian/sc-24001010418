package com.printhub.util;
import java.math.BigDecimal;
import com.printhub.exception.BizException;
public class Inputs {
    public static long positive(Object value,String message) {
        try {
            long number=new BigDecimal(String.valueOf(value).trim()).longValueExact();
            if (number>0) return number;
        } catch(ArithmeticException | NumberFormatException ignored) {}
        throw BizException.invalid(message);
    }
    public static long page(String value,int fallback) {
        var prefix=java.util.regex.Pattern.compile("^[+-]?\\d+").matcher(value.trim());
        if (!prefix.find()) return fallback;
        try {
            long n=Long.parseLong(prefix.group());
            return n==0 ? fallback : Math.max(1,n);
        } catch(NumberFormatException ignored) { return value.startsWith("-") ? 1 : Integer.MAX_VALUE; }
    }
}
