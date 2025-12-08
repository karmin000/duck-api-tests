package autotests;

import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.testng.spring.TestNGCitrusSpringSupport;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;
import com.consol.citrus.annotations.CitrusTest;

import static com.consol.citrus.http.actions.HttpActionBuilder.http;

public class DuckFlyTest extends TestNGCitrusSpringSupport {
    @Test(description = "Проверка того, что уточка полетела с крыльями ACTIVE")
    @CitrusTest
    public void flyWithActiveWings(@Optional @CitrusResource TestCaseRunner runner) {
        duckFly(runner, "1");
        validateResponse(runner, "{\"message\":\"I am flying :)\"}");
    }

    @Test(description = "Проверка того, что уточка полетела с крыльями FIXED")
    @CitrusTest
    public void flyWithFixedWings(@Optional @CitrusResource TestCaseRunner runner) {
        duckFly(runner, "2");
        validateResponse(runner, "{\"message\":\"I can not fly :C\"}");
    }

    @Test(description = "Проверка того, что уточка с крыльями UNDEFINED")
    @CitrusTest
    public void flyWithUndefinedWings(@Optional @CitrusResource TestCaseRunner runner) {
        duckFly(runner, "3");
        validateResponse(runner, "{\"message\":\"Wings are not detected :(\"}");
    }

    public void duckFly(TestCaseRunner runner, String id) {
        runner.$(
                http().client("http://localhost:2222")
                        .send()
                        .get("/api/duck/action/fly")
                        .queryParam("id", id));
    }

    public void validateResponse(TestCaseRunner runner, String responseMessage) {
        runner.$(
                http()
                        .client("http://localhost:2222")
                        .receive()
                        .response(HttpStatus.OK)
                        .message()
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .body(responseMessage)
        );
    }
}
