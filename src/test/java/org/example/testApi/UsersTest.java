package org.example.testApi;

import model.User;
import org.example.BaseApiTest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import steps.UserSteps;



public class UsersTest extends BaseApiTest {
    private final UserSteps userSteps = new UserSteps();


    @Test
    public void testGetUser() {
        User userApi = userSteps.getUserForId(2);
        Assertions.assertEquals(2, userApi.getId());
    }
}
