package org.example.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.webmvc.test.autoconfigure.AutoConfigureMockMvc;
import org.springframework.http.MediaType;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.web.servlet.MockMvc;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;

// хз наверное поднимает Spring контекст
@ExtendWith(SpringExtension.class)
@SpringBootTest
// конфигурирует MockMvc, но можно использовать специальную аннотацию
//@WebMvcTest("имяКонтроллера") и больше аннотаций не нужно
@AutoConfigureMockMvc
public class ControllerTest {
    @Autowired
    // позволяет нам протестить наши контроллеры и их эндпоинты
    private MockMvc mockMvc;

    @Test
    void test() throws Exception {
        var responce = mockMvc.perform(
                post("передается url метода post")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("передается json")
        ).andReturn();

//        assertEquals("сравниваем 2 json образно");
    }
}
