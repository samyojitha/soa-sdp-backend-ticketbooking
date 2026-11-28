package com.klef.ms.sdp;

import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.context.ApplicationContext;

@SpringBootTest(properties = {
        "eureka.client.enabled=false",
        "spring.cloud.discovery.enabled=false",
        "spring.jpa.hibernate.ddl-auto=validate"
})
class UserServiceApplicationTests {

    @Autowired
    private ApplicationContext context;

    @Test
    void contextLoads() {

        assertNotNull(context);

        System.out.println(
            "UserService Application Loaded Successfully"
        );
    }
}