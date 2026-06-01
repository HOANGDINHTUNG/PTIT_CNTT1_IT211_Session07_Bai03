package com.re.bai03;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target(ElementType.METHOD) // Chỉ được gắn lên phương thức (Method)
@Retention(RetentionPolicy.RUNTIME) // Tồn tại trong lúc chương trình đang chạy để AOP có thể quét được
public @interface RequiresOTP {
}
