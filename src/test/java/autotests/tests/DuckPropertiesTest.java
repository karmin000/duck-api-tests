package autotests.tests;

import autotests.clients.DuckActionsClient;
import autotests.payloads.BodyCreateDuck;
import autotests.payloads.ResponseMessageDuck;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;
import com.consol.citrus.annotations.CitrusTest;

import static com.consol.citrus.http.actions.HttpActionBuilder.http;

public class DuckPropertiesTest extends DuckActionsClient {
    @Test(description = "Проверка того, что выводятся свойства уточки с нечётным ID")
    @CitrusTest
    public void getOddProperties(@Optional @CitrusResource TestCaseRunner runner) {
        BodyCreateDuck duckProperties = new BodyCreateDuck();
        duckProperties.setColor("red");
        duckProperties.setHeight(0.20);
        duckProperties.setMaterial("rubber");
        duckProperties.setSound("quack");
        duckProperties.setWingsState(BodyCreateDuck.WingsState.ACTIVE);

        String currentDuckId = createDuckIdEvenOrOdd(runner, false, duckProperties);
        duckGetProperties(runner, currentDuckId);
        validateResponseResourses(runner, HttpStatus.OK, "DuckActionTest/validationDuckPropertiesRubber.json");


    }

    @Test(description = "Проверка того, что выводятся свойства уточки с чётным ID")
    @CitrusTest
    public void getEvenProperties(@Optional @CitrusResource TestCaseRunner runner) {
        BodyCreateDuck duckProperties = new BodyCreateDuck();
        duckProperties.setColor("yellow");
        duckProperties.setHeight(0.10);
        duckProperties.setMaterial("wood");
        duckProperties.setSound("quack");
        duckProperties.setWingsState(BodyCreateDuck.WingsState.FIXED);

        String currentDuckId = createDuckIdEvenOrOdd(runner, true, duckProperties);
        duckGetProperties(runner, currentDuckId);
        validateResponseResourses(runner, HttpStatus.OK, "DuckActionTest/validationDuckPropertiesWood.json");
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
