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

public class DuckUpdateTest extends TestNGCitrusSpringSupport {
    @Test(description = "Проверка того, что у уточки изменяются цвет и высота")
    @CitrusTest
    public void updateColorHeight(@Optional @CitrusResource TestCaseRunner runner) {
        duckFly(runner, "1", "blue", "20.0", "rubber", "quack", "ACTIVE");
        validateResponse(runner, "{\"message\":\"Duck with id = 1 is updated\"}");
    }

    @Test(description = "Проверка того, что у уточки изменяются цвет и звук")
    @CitrusTest
    public void updateColorSound(@Optional @CitrusResource TestCaseRunner runner) {
        duckFly(runner, "2", "green", "10.0", "rubber", "qua", "FIXED");
        validateResponse(runner, "{\"message\":\"Duck with id = 2 is updated\"}");
    }


    public void duckFly(TestCaseRunner runner, String id, String color, String height, String material, String sound, String wingState) {
        runner.$(
                http().client("http://localhost:2222")
                        .send()
                        .put("/api/duck/update")
                        .queryParam("id", id)
                        .queryParam("color", color)
                        .queryParam("height", height)
                        .queryParam("material", material)
                        .queryParam("sound", sound)
                        .queryParam("wingsState", wingState)
        );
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
