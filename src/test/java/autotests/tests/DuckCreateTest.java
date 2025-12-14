package autotests.tests;

import autotests.clients.DuckActionsClient;
import autotests.payloads.BodyCreateDuck;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.annotations.CitrusTest;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;

import static com.consol.citrus.dsl.JsonPathSupport.jsonPath;
import static com.consol.citrus.http.actions.HttpActionBuilder.http;

@Epic("Duck Controller")
@Feature("Create")
public class DuckCreateTest extends DuckActionsClient {
    @Test(description = "Проверка создания уточки с material rubber")
    @CitrusTest
    public void createRubberDuck(@Optional @CitrusResource TestCaseRunner runner) {
        BodyCreateDuck duckProperties = new BodyCreateDuck() {{
            setColor("red");
            setHeight(0.20);
            setMaterial("rubber");
            setSound("quack");
            setWingsState(BodyCreateDuck.WingsState.ACTIVE);
        }};

        String duckId = "10";
        duckCreate(runner, duckProperties);

        validateResponse(runner, "red", 0.20, "rubber", "quack", "ACTIVE");
    }

    @Test(description = "Проверка создания уточки с material wood")
    @CitrusTest
    public void createWoodDuck(@Optional @CitrusResource TestCaseRunner runner) {
        BodyCreateDuck duckProperties = new BodyCreateDuck() {{
            setColor("yellow");
            setHeight(0.10);
            setMaterial("wood");
            setSound("quack");
            setWingsState(BodyCreateDuck.WingsState.FIXED);
        }};

        String duckId = "11";
        duckCreate(runner, duckProperties);

        validateResponse(runner, "yellow", 0.10, "wood", "quack", "FIXED");
    }

    private void validateResponse(TestCaseRunner runner, String expectedColor, double expectedHeight, String expectedMaterial, String expectedSound, String expectedWingsState) {
        runner.$(
                http()
                        .client(duckService)
                        .receive()
                        .response(HttpStatus.OK)
                        .message()
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .validate(jsonPath()
                                .expression("$.id", "@isNumber()@")
                                .expression("$.color", expectedColor)
                                .expression("$.height", String.valueOf(expectedHeight))
                                .expression("$.material", expectedMaterial)
                                .expression("$.sound", expectedSound)
                                .expression("$.wingsState", expectedWingsState)));
    }

}
