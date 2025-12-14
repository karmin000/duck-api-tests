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

public class DuckFlyTest extends DuckActionsClient {
    @Test(description = "Проверка того, что уточка полетела с крыльями ACTIVE")
    @CitrusTest
    public void flyWithActiveWings(@Optional @CitrusResource TestCaseRunner runner) {
        BodyCreateDuck duckProperties = new BodyCreateDuck();
        duckProperties.setColor("red");
        duckProperties.setHeight(0.20);
        duckProperties.setMaterial("rubber");
        duckProperties.setSound("quack");
        duckProperties.setWingsState(BodyCreateDuck.WingsState.ACTIVE);

        duckCreate(runner, duckProperties);
        duckFly(runner, getId(runner));

        ResponseMessageDuck expectedResponse = new ResponseMessageDuck();
        expectedResponse.setMessage("I am flying :)");
        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
    }

    @Test(description = "Проверка того, что уточка полетела с крыльями FIXED")
    @CitrusTest
    public void flyWithFixedWings(@Optional @CitrusResource TestCaseRunner runner) {
        BodyCreateDuck duckProperties = new BodyCreateDuck();
        duckProperties.setColor("yellow");
        duckProperties.setHeight(0.10);
        duckProperties.setMaterial("wood");
        duckProperties.setSound("quack");
        duckProperties.setWingsState(BodyCreateDuck.WingsState.FIXED);

        duckCreate(runner, duckProperties);
        duckFly(runner, getId(runner));

        ResponseMessageDuck expectedResponse = new ResponseMessageDuck();
        expectedResponse.setMessage("I can not fly :C");
        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
    }

    @Test(description = "Проверка того, что уточка с крыльями UNDEFINED")
    @CitrusTest
    public void flyWithUndefinedWings(@Optional @CitrusResource TestCaseRunner runner) {
        BodyCreateDuck duckProperties = new BodyCreateDuck();
        duckProperties.setColor("yellow");
        duckProperties.setHeight(0.10);
        duckProperties.setMaterial("wood");
        duckProperties.setSound("quack");
        duckProperties.setWingsState(BodyCreateDuck.WingsState.UNDEFINED);

        duckCreate(runner, duckProperties);
        duckFly(runner, getId(runner));

        ResponseMessageDuck expectedResponse = new ResponseMessageDuck();
        expectedResponse.setMessage("Wings are not detected :(");
        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
    }

//    public void duckFly(TestCaseRunner runner, String id) {
//        runner.$(
//                http().client("http://localhost:2222")
//                        .send()
//                        .get("/api/duck/action/fly")
//                        .queryParam("id", id));
//    }


}
