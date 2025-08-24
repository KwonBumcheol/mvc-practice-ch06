package org.example.annotation;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Target({ElementType.TYPE}) // 애노테이션 타입
@Retention(RetentionPolicy.RUNTIME) // 유지기간 - 런타임 기간까지
public @interface Controller {
}
