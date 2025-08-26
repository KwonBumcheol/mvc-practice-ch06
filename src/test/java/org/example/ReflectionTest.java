package org.example;

/*
• @Controller 애노테이션이 설정돼 있는 모든 클래스를 찾아서 출력한다.
*/

import org.example.annotation.Controller;
import org.example.annotation.Service;
import org.example.model.User;
import org.junit.jupiter.api.Test;
import org.reflections.Reflections;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

import java.lang.annotation.Annotation;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

import static org.assertj.core.api.Assertions.assertThat;

public class ReflectionTest {
    private static final Logger logger = LoggerFactory.getLogger(ReflectionTest.class);

    @Test
    void controllerScan() {
        Set<Class<?>> beans = getTypesAnnotatedWith(List.of(Controller.class, Service.class));

        logger.debug("beans: [{}]", beans);
    }

    @Test
    void showClass() {
        Class<User> clazz = User.class;
        logger.debug(clazz.getName());

        logger.debug("User all declared fields: [{}]", Arrays.stream(clazz.getDeclaredFields()).collect(Collectors.toList())); // User에 선언된 모든 클래스 출력
        logger.debug("User all declared constructors: [{}]", Arrays.stream(clazz.getDeclaredConstructors()).collect(Collectors.toList())); // Users에 선언되어 있는 모든 constructors
        logger.debug("User all declared methods: [{}]", Arrays.stream(clazz.getDeclaredMethods()).collect(Collectors.toList())); // Users에 모든 메소드가 제대로 출력되는지 확인
    }

    @Test
    void load() throws ClassNotFoundException { // 힙 영역에 있는 클래스타입에 있는 객체 가져오는 방법 3가지
        // 1
        Class<User> clazz = User.class;

        // 2
        User user = new User("serverwizard", "권범철");
        Class<? extends User> clazz2 = user.getClass();

        // 3
        Class<?> clazz3 = Class.forName("org.example.model.User");

        logger.debug("clazz: [{}]", clazz);
        logger.debug("clazz2: [{}]", clazz2);
        logger.debug("clazz3: [{}]", clazz3);

        // result: 3가지 모두 동일 객체
        assertThat(clazz == clazz2).isTrue();
        assertThat(clazz2 == clazz3).isTrue();
        assertThat(clazz3 == clazz).isTrue();
    }

    private static Set<Class<?>> getTypesAnnotatedWith(List<Class<? extends Annotation>> annotations) {
        Reflections reflections = new Reflections("org.example"); // 1) Reflections API - org.example 경로 패키지를 루트로 그 하위 패키지 모두 스캔

        Set<Class<?>> beans = new HashSet<>();
        annotations.forEach(annotation -> beans.addAll(reflections.getTypesAnnotatedWith(annotation))); // 3) 리팩토링
//        beans.addAll(reflections.getTypesAnnotatedWith(Controller.class)); // 2) 패키지 밑에 Controller라는 애노테이션이 붙어져 있는 대상을 전부 HashSet에 저장
//        beans.addAll(reflections.getTypesAnnotatedWith(Service.class));
        return beans;
    }
}
