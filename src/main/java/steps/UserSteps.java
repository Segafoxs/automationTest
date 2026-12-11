package steps;

import api.UserApi;
import model.User;


public class UserSteps {
    private final UserApi userApi = new UserApi();


    public User getUserForId(int id) {
        return userApi.getUserForId(id).extract().jsonPath().getObject("data", User.class);
    }
}
