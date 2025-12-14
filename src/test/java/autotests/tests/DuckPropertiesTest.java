package autotests.tests;

import autotests.clients.DuckActionsClient;
import autotests.payloads.BodyCreateDuck;
import autotests.payloads.ResponseMessageDuck;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.annotations.CitrusResource;
import io.qameta.allure.Epic;
import io.qameta.allure.Feature;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.testng.annotations.Optional;
import org.testng.annotations.Test;
import com.consol.citrus.annotations.CitrusTest;

import static com.consol.citrus.http.actions.HttpActionBuilder.http;

@Epic("Duck Action Controller")
@Feature("Properties")
public class DuckPropertiesTest extends DuckActionsClient {
    @Test(description = "Проверка того, что выводятся свойства уточки с нечётным ID")
    @CitrusTest
    public void getOddProperties(@Optional @CitrusResource TestCaseRunner runner) {
        BodyCreateDuck duckProperties = new BodyCreateDuck() {{
            setColor("red");
            setHeight(0.20);
            setMaterial("rubber");
            setSound("quack");
            setWingsState(BodyCreateDuck.WingsState.ACTIVE);
        }};

        String duckId = "21";
        duckCreateWithDB(runner, duckProperties, duckId);
        duckGetProperties(runner, duckId);

        validateResponseResourses(runner, HttpStatus.OK, "DuckActionTest/validationDuckPropertiesRubber.json");
    }

    @Test(description = "Проверка того, что выводятся свойства уточки с чётным ID")
    @CitrusTest
    public void getEvenProperties(@Optional @CitrusResource TestCaseRunner runner) {
        BodyCreateDuck duckProperties = new BodyCreateDuck() {{
            setColor("yellow");
            setHeight(0.10);
            setMaterial("wood");
            setSound("quack");
            setWingsState(BodyCreateDuck.WingsState.FIXED);
        }};

        String duckId = "30";
        duckCreateWithDB(runner, duckProperties, duckId);
        duckGetProperties(runner, duckId);

        validateResponseResourses(runner, HttpStatus.OK, "DuckActionTest/validationDuckPropertiesWood.json");
    }





}
