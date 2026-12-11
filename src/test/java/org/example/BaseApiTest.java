package org.example;

import core.RequestSpecFactory;
import io.restassured.RestAssured;
import io.restassured.specification.RequestSpecification;
import org.junit.jupiter.api.BeforeEach;

public class BaseApiTest {

    protected RequestSpecification requestSpec;

    @BeforeEach
    public void setup() {
        // Установка базового URI из конфигурации
        RestAssured.baseURI = "https://reqres.in/";
        RestAssured.basePath = "/api";

        // Инициализация общих спецификаций (пример)
        requestSpec = RequestSpecFactory.defaultSpec();
    }
}