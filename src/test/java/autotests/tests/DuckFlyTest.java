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

@Epic("Duck Action Controller")
@Feature("Fly")
public class DuckFlyTest extends DuckActionsClient {
    @Test(description = "Проверка того, что уточка полетела с крыльями ACTIVE")
    @CitrusTest
    public void flyWithActiveWings(@Optional @CitrusResource TestCaseRunner runner) {
        BodyCreateDuck duckProperties = new BodyCreateDuck() {{
            setColor("red");
            setHeight(0.20);
            setMaterial("rubber");
            setSound("quack");
            setWingsState(BodyCreateDuck.WingsState.ACTIVE);
        }};


        String duckId = "20";
        duckCreateWithDB(runner, duckProperties, duckId);
        duckFly(runner, duckId);

        ResponseMessageDuck expectedResponse = new ResponseMessageDuck();
        expectedResponse.setMessage("I am flying :)");
        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);


    }

    @Test(description = "Проверка того, что уточка полетела с крыльями FIXED")
    @CitrusTest
    public void flyWithFixedWings(@Optional @CitrusResource TestCaseRunner runner) {

        BodyCreateDuck duckProperties = new BodyCreateDuck() {{
            setColor("yellow");
            setHeight(0.10);
            setMaterial("wood");
            setSound("quack");
            setWingsState(BodyCreateDuck.WingsState.FIXED);
        }};

        String duckId = "30";
        duckCreateWithDB(runner, duckProperties, duckId);
        duckFly(runner, duckId);

        ResponseMessageDuck expectedResponse = new ResponseMessageDuck();
        expectedResponse.setMessage("I can not fly :C");
        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
    }

    @Test(description = "Проверка того, что уточка с крыльями UNDEFINED")
    @CitrusTest
    public void flyWithUndefinedWings(@Optional @CitrusResource TestCaseRunner runner) {
        BodyCreateDuck duckProperties = new BodyCreateDuck() {{
            setColor("green");
            setHeight(0.120);
            setMaterial("wood");
            setSound("quack");
            setWingsState(BodyCreateDuck.WingsState.UNDEFINED);
        }};

        String duckId = "40";
        duckCreateWithDB(runner, duckProperties, duckId);
        duckFly(runner, duckId);

        ResponseMessageDuck expectedResponse = new ResponseMessageDuck();
        expectedResponse.setMessage("Wings are not detected :(");
        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
    }




}
