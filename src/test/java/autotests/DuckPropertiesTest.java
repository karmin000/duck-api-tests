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

public class DuckPropertiesTest extends TestNGCitrusSpringSupport {
    @Test(description = "Проверка того, что выводятся свойства уточки с нечётным ID")
    @CitrusTest
    public void getOddProperties(@Optional @CitrusResource TestCaseRunner runner) {
        duckGetProperties(runner, "1");
        validateResponse(runner, "{\"color\":\"red\",\"height\":20.0,\"material\":\"rubber\",\"sound\":\"quack\",\"wingsState\":\"ACTIVE\"}");
    }

    @Test(description = "Проверка того, что выводятся свойства уточки с чётным ID")
    @CitrusTest
    public void getEvenProperties(@Optional @CitrusResource TestCaseRunner runner) {
        duckGetProperties(runner, "2");
        validateResponse(runner, "{}");
    }


    public void duckGetProperties(TestCaseRunner runner, String id) {
        runner.$(
                http().client("http://localhost:2222")
                        .send()
                        .get("/api/duck/action/properties")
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
