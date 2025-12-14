package autotests.tests;

import autotests.clients.DuckActionsClient;
import autotests.payloads.BodyCreateDuck;
import autotests.payloads.ResponseMessageDuck;
import autotests.payloads.ResponseQuackDuck;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import org.springframework.http.HttpStatus;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;
import com.consol.citrus.annotations.CitrusTest;

public class DuckQuackTest extends DuckActionsClient {
    @Test(description = "Проверка того, что уточка с чётным id мычит")
    @CitrusTest
    public void oddQuack(@Optional @CitrusResource TestCaseRunner runner) {
        BodyCreateDuck duckProperties = new BodyCreateDuck();
        duckProperties.setColor("red");
        duckProperties.setHeight(0.20);
        duckProperties.setMaterial("rubber");
        duckProperties.setSound("quack");;
        duckProperties.setWingsState(BodyCreateDuck.WingsState.ACTIVE);

        duckCreate(runner, duckProperties);
        duckQuack(runner, getId(runner), "2", "3");

        ResponseQuackDuck expectedResponse = new ResponseQuackDuck();
        expectedResponse.setMessage("moo-moo, moo-moo, moo-moo");
        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
    }

    @Test(description = "Проверка того, что уточка с нечётным id крякает")
    @CitrusTest
    public void evenQuack(@Optional @CitrusResource TestCaseRunner runner) {

        BodyCreateDuck duckProperties = new BodyCreateDuck();
        duckProperties.setColor("yellow");
        duckProperties.setHeight(0.10);
        duckProperties.setMaterial("wood");
        duckProperties.setSound("quack");
        duckProperties.setWingsState(BodyCreateDuck.WingsState.FIXED);



        String currentDuckId = createDuckIdEvenOrOdd(runner, false, duckProperties);
        duckQuack(runner, currentDuckId, "2", "3");


        ResponseQuackDuck expectedResponse = new ResponseQuackDuck();
        expectedResponse.setMessage("quack-quack, quack-quack, quack-quack");
        validateResponsePayload(runner, HttpStatus.OK, expectedResponse);
    }

    private String createDuckIdEvenOrOdd(TestCaseRunner runner, boolean desiredReminderOfDivision, BodyCreateDuck duckProperties) {
        String idDuck;

        do {
            duckCreate(runner, duckProperties);
            idDuck = getId(runner);
        } while (checkIdEven(idDuck) != desiredReminderOfDivision);

        return idDuck;
    }


}
