package autotests.tests;

import com.consol.citrus.TestCaseRunner;
import com.consol.citrus.http.client.HttpClient;
import com.consol.citrus.message.MessageType;
import com.consol.citrus.message.builder.ObjectMappingPayloadBuilder;
import com.consol.citrus.testng.spring.TestNGCitrusSpringSupport;
import com.consol.citrus.validation.DelegatingPayloadVariableExtractor;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ClassPathResource;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.jdbc.datasource.SingleConnectionDataSource;
import org.springframework.test.context.ContextConfiguration;
import org.testng.annotations.Optional;

import static com.consol.citrus.actions.ExecuteSQLAction.Builder.sql;
import static com.consol.citrus.actions.ExecuteSQLQueryAction.Builder.query;
import static com.consol.citrus.container.FinallySequence.Builder.doFinally;
import static com.consol.citrus.http.actions.HttpActionBuilder.http;
import static com.consol.citrus.validation.DelegatingPayloadVariableExtractor.Builder.fromBody;

@ContextConfiguration(classes = {EndpointConfig.class})
public class BaseTest extends TestNGCitrusSpringSupport {
    @Autowired
    protected HttpClient duckService;

    @Autowired
    protected SingleConnectionDataSource testDb;

    protected final ObjectMapper objectMapper = new ObjectMapper();

    protected void getRequest(TestCaseRunner runner, HttpClient client, String path, Object... queryParams) {
        var request = http()
                .client(client)
                .send()
                .get(path);

        for (int i = 0; i < queryParams.length; i += 2) {
            request.queryParam(
                    String.valueOf(queryParams[i]),
                    String.valueOf(queryParams[i + 1])
            );
        }

        runner.$(request);
    }

    protected void postRequest(TestCaseRunner runner, HttpClient url, String path, String contentType, Object body) {
        runner.$(http()
                .client(duckService)
                .send()
                .post(path)
                .message()
                .type(MessageType.JSON)
                .contentType("application/json")
                .body(new ObjectMappingPayloadBuilder(body, objectMapper)));
    }

    protected void putRequest(TestCaseRunner runner, HttpClient client, String path, Object... queryParams) {
        var request = http()
                .client(client)
                .send()
                .put(path);
        for (int i = 0; i < queryParams.length; i += 2) {
            request.queryParam(
                    String.valueOf(queryParams[i]),
                    String.valueOf(queryParams[i + 1])
            );
        }
        runner.$(request);
    }


    protected void deleteRequest(TestCaseRunner runner, HttpClient client, String path, Object... queryParams) {
        var request = http()
                .client(client)
                .send()
                .delete(path);

        for (int i = 0; i < queryParams.length; i += 2) {
            request.queryParam(
                    String.valueOf(queryParams[i]),
                    String.valueOf(queryParams[i + 1])
            );
        }

        runner.$(request);
    }



    protected void validateWithString(TestCaseRunner runner, String body) {
        runner.$(http()
                .client(duckService)
                .receive()
                .response(HttpStatus.OK)
                .message()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(body));
    }

    protected void validateWithResource(TestCaseRunner runner, String resourcePath) {
        runner.$(http()
                .client(duckService)
                .receive()
                .response(HttpStatus.OK)
                .message()
                .contentType(MediaType.APPLICATION_JSON_VALUE)
                .body(new ClassPathResource(resourcePath)));
    }

    protected void responseRequest(TestCaseRunner runner, HttpClient client, HttpStatus status, String contentType, Object body) {
        var receive = http()
                .client(client)
                .receive()
                .response(status)
                .message()
                .contentType(contentType);

        if (body instanceof String) {
            receive.body((String) body);
        } else if (body instanceof ClassPathResource) {
            receive.body((ClassPathResource) body);
        } else {
            receive.body(new ObjectMappingPayloadBuilder(body, objectMapper));
        }

        runner.$(receive);
    }



    protected void validateResponseStatusOk(TestCaseRunner runner) {
        runner.$(http()
                .client(duckService)
                .receive()
                .response(HttpStatus.OK));
    }

    protected void validateResponseStatusNotFound(TestCaseRunner runner) {
        runner.$(http()
                .client(duckService)
                .receive()
                .response(HttpStatus.INTERNAL_SERVER_ERROR));
    }

    public void databaseUpdate(TestCaseRunner runner, String sql) {
        runner.$(sql(testDb)
                .statement(sql));
    }

    protected void insertIntoTable(TestCaseRunner runner, String nameTable, String paramethers, String values) {
        databaseUpdate(runner, "insert into " + nameTable + " (" + paramethers + ")\n" +
                "values (" +
                values + ")");
    }

    protected String selectFromTable(TestCaseRunner runner, String columnsName, String tableName, String conditions) {
        return "select " + columnsName +
                " from " + tableName +
                " where " + conditions;
    }

    protected void deleteFromTable(TestCaseRunner runner, String tableName, String condition) {
        runner.$(doFinally().actions(context ->
                databaseUpdate(runner, "delete from " + tableName + " where " + condition)));
    }


}