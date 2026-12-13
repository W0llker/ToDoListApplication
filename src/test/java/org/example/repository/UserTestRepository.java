package org.example.repository;

import com.github.dockerjava.api.exception.NotFoundException;
import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;
import org.example.entity.Record;
import org.example.entity.User;
import org.example.entity.UserRole;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.data.jpa.test.autoconfigure.DataJpaTest;
import org.springframework.boot.jdbc.test.autoconfigure.AutoConfigureTestDatabase;
import org.springframework.boot.jpa.test.autoconfigure.TestEntityManager;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.ext.ScriptUtils;
import org.testcontainers.jdbc.JdbcDatabaseDelegate;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Slf4j
// по умолчанию подключает embedded bd
@DataJpaTest
// запрещает подключение embedded bd - H2
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
// подклчаем тест контейнер
@Testcontainers
public class UserTestRepository {
    @Autowired
    private UserRepository userRepository;

    @Autowired
    TestEntityManager em;

//Если старая версия контейнера
//    @BeforeAll
//    static void beforeAll() {
//        var postgreSQLContainer = new PostgreSQLContainer();
//        postgreSQLContainer.start();
//    }


//Если старая версия контейнера
//    @AfterAll
//    static void afterAll() {
//        var postgreSQLContainer = new PostgreSQLContainer();
//        postgreSQLContainer.stop();
//    }

    // Создаем контейнер и добавляем образ Docker какой нам нужен
    @Container
    @ServiceConnection // заменяет аннотацию @DynamicPropertySource делает все автоматом
    static PostgreSQLContainer<?> postgreSQLContainer = new PostgreSQLContainer<>(
            "postgres:15.3"
    );

//    @DynamicPropertySource
//    static void configureDynamicProperty(DynamicPropertyRegistry registry) {
//        registry.add("spring.datasource.url", postgreSQLContainer::getJdbcUrl);
//        registry.add("spring.datasource.password", postgreSQLContainer::getPassword);
//        registry.add("spring.datasource.username", postgreSQLContainer::getUsername);
//    }

    // Проверка репозиториев
    @DisplayName("Поиск по id")
    @Test
    void findById() {
        User user = new User();
        user.setId(1);
        user.setEmail("ivan.petrov@learn.dev");
        user.setName("Иван Петров");
        user.setPassword("pass123");
        user.setRole(UserRole.USER);

        List<Record> records = new ArrayList<>();
        var newRecors = new Record("Сделать лабораторную по БД", user);
        newRecors.setId(1);
        records.add(newRecors);
        user.setRecords(records);

        var userBd = userRepository.findById(1).get();

        log.info(userBd.toString());

        Assertions.assertThat(userBd)
                .usingRecursiveComparison() //будет сравнивать каждое поле с полем
                .isEqualTo(user);

    }
}
