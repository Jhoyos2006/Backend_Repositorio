package com.eam.JJO.JJH.y.DAA;

import org.junit.jupiter.api.Test;
import org.springframework.boot.test.context.SpringBootTest;
import org.testcontainers.containers.MariaDBContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.utility.DockerImageName;

@SpringBootTest
@Testcontainers
class DatabaseIntegrationTest {

    @Container
    static MariaDBContainer<?> mariaDB = new MariaDBContainer<>(DockerImageName.parse("mariadb:10.6"))
            .withDatabaseName("testdb")
            .withUsername("test")
            .withPassword("test");

    @Test
    void contextLoads() {
        assert mariaDB.isRunning();
    }
}
