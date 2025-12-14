package autotests.tests;

import autotests.clients.DuckActionsClient;
import autotests.payloads.BodyCreateDuck;
import autotests.payloads.ResponseMessageDuck;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;
import com.consol.citrus.annotations.CitrusTest;

@Epic("Duck Controller")
@Feature("Delete")
public class DuckDeleteTest extends DuckActionsClient {
    @Test(description = "Проверка того, что уточка удаляется")
    @CitrusTest
    public void duckDeleteTest(@Optional @CitrusResource TestCaseRunner runner) {
        BodyCreateDuck duckProperties = new BodyCreateDuck() {{
            setColor("red");
            setHeight(0.20);
            setMaterial("rubber");
            setSound("quack");
            setWingsState(BodyCreateDuck.WingsState.ACTIVE);
        }};

        String duckId = "120";
        duckCreateWithDB(runner, duckProperties, duckId);
        duckDelete(runner, duckId);

        ResponseMessageDuck expectedResponse = new ResponseMessageDuck();
        expectedResponse.setMessage("Duck is deleted");
        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
    }
}
