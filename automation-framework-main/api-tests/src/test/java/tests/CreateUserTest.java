package tests;

import builder.CreateUserRequest;
import client.ProductClient;
import io.restassured.response.Response;
import org.testng.annotations.Test;
import validator.UserValidator;
import utils.ConfigReader;
import utils.TestContext;

import java.util.Map;

public class CreateUserTest {

    @Test(priority = 1)
    public void createUserTest() {

        ProductClient client = new ProductClient();

        String email = "test" + System.currentTimeMillis() + "@mail.com";
        TestContext.setEmail(email);
        TestContext.setPassword(ConfigReader.get("password"));

        Map<String, String> body = CreateUserRequest.build(email);
        
        Response response = client.createUser(body);

        System.out.println(response.asPrettyString());
        UserValidator.validateCreateUser(response);
    }
}