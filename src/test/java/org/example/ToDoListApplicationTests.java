package org.example;

import lombok.extern.slf4j.Slf4j;
import org.assertj.core.api.Assertions;
import org.example.entity.User;
import org.example.repository.UserRepository;
import org.example.service.UserService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.annotation.DirtiesContext;
import org.springframework.test.context.bean.override.mockito.MockitoBean;

import java.util.Optional;

//Позволяет создать свой кэш на каждый класс теста
//@SpringBootTest(classes = {UserService.class,Класс кэша})
//Позволяет создавать новый контекст после каждого метода
@DirtiesContext(classMode = DirtiesContext.ClassMode.AFTER_EACH_TEST_METHOD)
@Slf4j
@SpringBootTest(classes = UserService.class)
class ToDoListApplicationTests {

    @Autowired
    private UserService userService;

    @MockitoBean
    private UserRepository userRepository;

    @BeforeEach
    void setUp() {
        var user = new User();
        user.setId(2);
        user.setName("test");
        userService.save(user);
    }
    // Проверка работы сервиса, но этот сервис не все проверяет надо указывать
    // @DataJpaTest что бы отлавливать ошибки транзакций, и сами транзакции отключать
    @Test
    void userFindById() {
        var user = new User();
        user.setId(2);
        user.setName("test");
        Optional<User> userOpt = Optional
                .of(user);

        Mockito.when(userRepository.findById(2)).thenReturn(userOpt);


        var userRepository = userService.findById(2)
                .orElseThrow(IllegalArgumentException::new);

        log.info(userRepository.toString());

        Assertions.assertThat(userRepository)
                .usingRecursiveComparison()
                .isEqualTo(userOpt.get());
    }
}
