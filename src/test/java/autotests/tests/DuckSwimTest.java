package autotests.tests;

import autotests.clients.DuckActionsClient;
import autotests.payloads.BodyCreateDuck;
import autotests.payloads.ResponseMessageDuck;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;
import com.consol.citrus.annotations.CitrusTest;

public class DuckSwimTest extends DuckActionsClient {
    @Test(description = "Проверка уточки с существующим id")
    @CitrusTest
    public void swimSuccess(@Optional @CitrusResource TestCaseRunner runner) {
        BodyCreateDuck duckProperties = new BodyCreateDuck();
        duckProperties.setColor("red");
        duckProperties.setHeight(0.20);
        duckProperties.setMaterial("rubber");
        duckProperties.setSound("quack");
        duckProperties.setWingsState(BodyCreateDuck.WingsState.ACTIVE);

        duckCreate(runner, duckProperties);
        duckSwim(runner, getId(runner));

        ResponseMessageDuck expectedResponse = new ResponseMessageDuck();
        expectedResponse.setMessage("Paws are not found ((((");
        validateResponsePayload(runner, HttpStatus.NOT_FOUND, expectedResponse);
    }

    @Test(description = "Проверка уточки с несуществующим id")
    @CitrusTest
    public void swimInvalid(@Optional @CitrusResource TestCaseRunner runner) {
        duckSwim(runner, "10000");
        ResponseMessageDuck expectedResponse = new ResponseMessageDuck();
        expectedResponse.setMessage("Paws are not found ((((");
        validateResponsePayload(runner, HttpStatus.NOT_FOUND, expectedResponse);
    }


}
