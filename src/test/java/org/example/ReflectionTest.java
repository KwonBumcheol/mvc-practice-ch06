package org.example;

/*
• @Controller 애노테이션이 설정돼 있는 모든 클래스를 찾아서 출력한다.
*/

import org.example.annotation.Controller;
import org.junit.jupiter.api.Test;
import org.reflections.Reflections;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.util.HashSet;
import java.util.Set;

public class ReflectionTest {
    private static final Logger logger = LoggerFactory.getLogger(ReflectionTest.class);

    @Test
    void controllerScan() {
        Reflections reflections = new Reflections("org.example"); // 1) Reflections API - org.example 경로 패키지를 루트로 그 하캔 패키지 모두 스캔

        Set<Class<?>> beans = new HashSet<>();
        beans.addAll(reflections.getTypesAnnotatedWith(Controller.class)); // 2) 패키지 밑에 Controller라는 애노테이션이 붙어져 있는 대상을 전부 HashSet에 저장

        logger.debug("beans: [{}]", beans);
    }
}
