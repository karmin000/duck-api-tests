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

public class DuckDeleteTest extends DuckActionsClient {
    @Test(description = "Проверка того, что уточка удаляется")
    @CitrusTest
    public void duckDeleteTest(@Optional @CitrusResource TestCaseRunner runner) {
        BodyCreateDuck duckProperties = new BodyCreateDuck();
        duckProperties.setColor("red");
        duckProperties.setHeight(0.20);
        duckProperties.setMaterial("rubber");
        duckProperties.setSound("quack");
        duckProperties.setWingsState(BodyCreateDuck.WingsState.ACTIVE);

        duckCreate(runner, duckProperties);
        duckDelete(runner, getId(runner));

        ResponseMessageDuck expectedResponse = new ResponseMessageDuck();
        expectedResponse.setMessage("Duck is deleted");
        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
    }
}
