package autotests.tests;

import autotests.clients.DuckActionsClient;
import autotests.payloads.BodyCreateDuck;
import autotests.payloads.ResponseMessageDuck;
import autotests.payloads.ResponseQuackDuck;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;
import com.consol.citrus.annotations.CitrusTest;

@Epic("Duck Action Controller")
@Feature("Quack")
public class DuckQuackTest extends DuckActionsClient {
    @Test(description = "Проверка того, что уточка с чётным id мычит")
    @CitrusTest
    public void oddQuack(@Optional @CitrusResource TestCaseRunner runner) {

        BodyCreateDuck duckProperties = new BodyCreateDuck() {{
            setColor("red");
            setHeight(0.20);
            setMaterial("rubber");
            setSound("quack");
            setWingsState(BodyCreateDuck.WingsState.ACTIVE);
        }};

        String duckId = "40";
        duckCreateWithDB(runner, duckProperties, duckId);
        duckQuack(runner, duckId, "2", "3");

        ResponseQuackDuck expectedResponse = new ResponseQuackDuck();
        expectedResponse.setMessage("moo-moo, moo-moo, moo-moo");
        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
    }

    @Test(description = "Проверка того, что уточка с нечётным id крякает")
    @CitrusTest
    public void evenQuack(@Optional @CitrusResource TestCaseRunner runner) {

        BodyCreateDuck duckProperties = new BodyCreateDuck() {{
            setColor("yellow");
            setHeight(0.10);
            setMaterial("wood");
            setSound("quack");
            setWingsState(BodyCreateDuck.WingsState.FIXED);
        }};


        String duckId = "41";
        duckCreateWithDB(runner, duckProperties, duckId);
        duckQuack(runner, duckId, "2", "3");

        ResponseQuackDuck expectedResponse = new ResponseQuackDuck();
        expectedResponse.setMessage("quack-quack, quack-quack, quack-quack");
        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
    }



}
