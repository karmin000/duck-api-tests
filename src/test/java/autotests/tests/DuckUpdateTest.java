package autotests.tests;

import autotests.clients.DuckActionsClient;
import autotests.payloads.BodyCreateDuck;
import autotests.payloads.ResponseMessageDuck;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import com.consol.citrus.testng.spring.TestNGCitrusSpringSupport;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;
import com.consol.citrus.annotations.CitrusTest;

import static com.consol.citrus.http.actions.HttpActionBuilder.http;


@Epic("Duck Controller")
@Feature("Update")
public class DuckUpdateTest extends DuckActionsClient {
    @Test(description = "Проверка того, что у уточки изменяются цвет и высота")
    @CitrusTest
    public void updateColorHeight(@Optional @CitrusResource TestCaseRunner runner) {
        BodyCreateDuck duckProperties = new BodyCreateDuck() {{
            setColor("red");
            setHeight(0.20);
            setMaterial("rubber");
            setSound("quack");
            setWingsState(BodyCreateDuck.WingsState.ACTIVE);
        }};


        String duckId = "20";
        duckCreateWithDB(runner, duckProperties, duckId);

        duckUpdate(runner, duckId, "blue", 20.0, duckProperties.getMaterial(), duckProperties.getSound(), duckProperties.getWingsState().name());

        ResponseMessageDuck expectedResponse = new ResponseMessageDuck();
        expectedResponse.setMessage("Duck with id = " + duckId + " is updated");
        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
    }

    @Test(description = "Проверка того, что у уточки изменяются цвет и звук")
    @CitrusTest
    public void updateColorSound(@Optional @CitrusResource TestCaseRunner runner) {
        BodyCreateDuck duckProperties = new BodyCreateDuck() {{
            setColor("yellow");
            setHeight(0.10);
            setMaterial("wood");
            setSound("quack");
            setWingsState(BodyCreateDuck.WingsState.ACTIVE);
        }};

        String duckId = "21";
        duckCreateWithDB(runner, duckProperties, duckId);

        duckUpdate(runner, duckId, "green", duckProperties.getHeight(), duckProperties.getMaterial(), "qua", duckProperties.getWingsState().name());

        ResponseMessageDuck expectedResponse = new ResponseMessageDuck();
        expectedResponse.setMessage("Duck with id = " + duckId + " is updated");
        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
    }


}
