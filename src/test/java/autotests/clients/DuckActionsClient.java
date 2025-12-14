package autotests.clients;

import autotests.payloads.BodyCreateDuck;
import autotests.tests.BaseTest;
import autotests.tests.EndpointConfig;
import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.actions.AbstractTestAction;
import com.consol.citrus.context.TestContext;
import com.consol.citrus.http.client.HttpClient;
import com.consol.citrus.message.builder.ObjectMappingPayloadBuilder;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.qameta.allure.Step;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.test.context.ContextConfiguration;

import static com.consol.citrus.http.actions.HttpActionBuilder.http;
import static com.consol.citrus.validation.DelegatingPayloadVariableExtractor.Builder.fromBody;

@ContextConfiguration(classes = {EndpointConfig.class})
public class DuckActionsClient extends BaseTest {

    @Autowired
    protected HttpClient duckService;

    @Step("Создание утки")
    public void duckCreate(TestCaseRunner runner, Object duckProperties) {
        postRequest(runner,
                duckService,
                "/api/duck/create",
                MediaType.APPLICATION_JSON_VALUE,
                duckProperties);
    }

    @Step("Плавание уточки")
    public void duckSwim(TestCaseRunner runner, String id) {
        getRequest(runner,
                duckService,
                "/api/duck/action/swim",
                "id", id);
    }

    @Step("Свойства уточки")
    public void duckGetProperties(TestCaseRunner runner, String id) {
        getRequest(runner,
                duckService,
                "/api/duck/action/properties",
                "id", id);
    }

    @Step("Полёт уточки")
    public void duckFly(TestCaseRunner runner, String id) {
        getRequest(runner,
                duckService,
                "/api/duck/action/fly",
                "id", id);
    }

    @Step("Кряканье уточки")
    public void duckQuack(TestCaseRunner runner, String id, String repetitionCount, String soundCount) {
        getRequest(runner,
                duckService,
                "/api/duck/action/quack",
                "id", id,
                "repetitionCount", repetitionCount,
                "soundCount", soundCount);
    }

    @Step("Изменение уточки")
    public void duckUpdate(TestCaseRunner runner, String duckId, String changeableColor, double changeableHeight, String changeableMaterial, String changeableSound, String changeableWingsState) {
        putRequest(runner,
                duckService,
                "/api/duck/update",
                "id", duckId,
                "color", changeableColor,
                "height", String.valueOf(changeableHeight),
                "material", changeableMaterial,
                "sound", changeableSound,
                "wingsState", changeableWingsState);
    }

    @Step("Удаление уточки")
    public void duckDelete(TestCaseRunner runner, String id) {
        deleteRequest(runner,
                duckService,
                "/api/duck/delete",
                "id", id);
    }


    public void validateResponseString(TestCaseRunner runner, HttpStatus expectedStatus, String responseMessage) {
        responseRequest(runner,
                duckService,
                expectedStatus,
                MediaType.APPLICATION_JSON_VALUE,
                responseMessage);
    }

    public void validateResponseResourses(TestCaseRunner runner, HttpStatus expectedStatus, String resourcePath) {
        responseRequest(runner,
                duckService,
                expectedStatus,
                MediaType.APPLICATION_JSON_VALUE,
                new ClassPathResource(resourcePath));
    }

    public void validateResponsePayload(TestCaseRunner runner, HttpStatus expectedStatus, Object expectedResponse) {
        responseRequest(runner,
                duckService,
                expectedStatus,
                MediaType.APPLICATION_JSON_VALUE,
                expectedResponse);
    }

    public void duckCreateWithDB(TestCaseRunner runner, BodyCreateDuck duck, String duckId) {
        deleteFromTable(runner, "DUCK", "ID = " + duckId);
        String values = String.format(
                "%s, '%s', %s, '%s', '%s', '%s'",
                duckId,
                duck.getColor(),
                duck.getHeight(),
                duck.getMaterial(),
                duck.getSound(),
                duck.getWingsState().name()
        );
        insertIntoTable(
                runner,
                "DUCK",
                "id, color, height, material, sound, wings_state",
                values
        );
    }



    public String getId(TestCaseRunner runner) {
        final String[] idValue = new String[1];

        runner.$(
                http()
                        .client(duckService)
                        .receive()
                        .response()
                        .message()
                        .contentType(MediaType.APPLICATION_JSON_VALUE)
                        .extract(fromBody().expression("$.id", "valueId")));

        runner.run(new AbstractTestAction() {
            @Override
            public void doExecute(TestContext context) {
                idValue[0] = context.getVariable("valueId");
            }
        });

        return idValue[0];
    }

    public boolean checkIdEven(String idValue) {
        return Integer.parseInt(idValue) % 2 == 0;
    }

}
