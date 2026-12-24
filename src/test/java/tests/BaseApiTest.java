package tests;

import fixtures.TestDataFixture;
import io.restassured.RestAssured;
import org.junit.After;
import org.junit.Before;

public abstract class BaseApiTest {

    protected static final String BASE_URL = "https://stellarburgers.education-services.ru";

    protected TestDataFixture data;

    @Before
    public void setUpBase() {
        RestAssured.baseURI = BASE_URL;
        data = new TestDataFixture();
    }

    @After
    public void tearDownBase() throws Exception {
        data.cleanUp();
    }
}