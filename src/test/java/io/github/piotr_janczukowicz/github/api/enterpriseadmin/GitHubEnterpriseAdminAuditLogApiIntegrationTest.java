package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuditLogEvent;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubEnterpriseAdminAuditLogApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminAuditLogApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminAuditLogApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseAdminAuditLogApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseAdminAuditLogApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getAuditLog_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/audit-log",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubAuditLogEvent.class, "audit-log-event.json") + "]")
                        .header("Link", "<" + base + "/enterprises/enterprise/audit-log?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubAuditLogEvent.class, "audit-log-event.json") + "]"));

        final List<GitHubAuditLogEvent> items =
                call(api -> api.getAuditLog("enterprise").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.auditLogEvent(), CommonCatalogFixtures.auditLogEvent());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/audit-log", 2);
    }

    @Test
    void getAuditLogStreamKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/audit-log/stream-key",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubAuditLogStreamKey.class, "audit-log-stream-key.json")));

        final GitHubAuditLogStreamKey result = call(api -> api.getAuditLogStreamKey("enterprise"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.auditLogStreamKey());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/audit-log/stream-key");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/audit-log/stream-key");
    }

    @Test
    void getAuditLogStreamKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/audit-log/stream-key", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAuditLogApi, Object> request =
                api -> api.getAuditLogStreamKey("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/audit-log/stream-key");
    }

    @Test
    void getAuditLogStreams_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/audit-log/streams",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubGetAuditLogStreamConfigsItem.class, "get-audit-log-stream-configs-item.json")
                        + "]"));

        final List<GitHubGetAuditLogStreamConfigsItem> result = call(api -> api.getAuditLogStreams("enterprise"));

        assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.getAuditLogStreamConfigsItem());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/audit-log/streams");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/audit-log/streams");
    }

    @Test
    void createAuditLogStream_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/audit-log/streams",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubGetAuditLogStreamConfig.class, "get-audit-log-stream-config.json")));

        final GitHubGetAuditLogStreamConfig result = call(api ->
                api.createAuditLogStream("enterprise", EnterpriseAdminCatalogFixtures.createAuditLogStreamPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.getAuditLogStreamConfig());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/audit-log/streams");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/audit-log/streams",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.createAuditLogStreamPayload()));
        HTTP.verifyHeader(POST, "/enterprises/enterprise/audit-log/streams", "Content-Type", "application/json");
    }

    @Test
    void createAuditLogStream_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/audit-log/streams", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAuditLogApi, Object> request = api ->
                api.createAuditLogStream("enterprise", EnterpriseAdminCatalogFixtures.createAuditLogStreamPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/audit-log/streams");
    }

    @Test
    void getOneAuditLogStream_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/audit-log/streams/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubGetAuditLogStreamConfig.class, "get-audit-log-stream-config.json")));

        final Optional<GitHubGetAuditLogStreamConfig> result =
                call(api -> api.getOneAuditLogStream("enterprise", 3_000_000_000L));

        assertThat(result).contains(EnterpriseAdminCatalogFixtures.getAuditLogStreamConfig());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/audit-log/streams/3000000000");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/audit-log/streams/3000000000");
    }

    @Test
    void getOneAuditLogStream_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/enterprises/enterprise/audit-log/streams/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubGetAuditLogStreamConfig> result =
                call(api -> api.getOneAuditLogStream("enterprise", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/audit-log/streams/3000000000");
    }

    @Test
    void updateAuditLogStream_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/audit-log/streams/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubGetAuditLogStreamConfig.class, "get-audit-log-stream-config.json")));

        final GitHubGetAuditLogStreamConfig result = call(api -> api.updateAuditLogStream(
                "enterprise", 3_000_000_000L, EnterpriseAdminCatalogFixtures.updateAuditLogStreamPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.getAuditLogStreamConfig());
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/audit-log/streams/3000000000");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/audit-log/streams/3000000000",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.updateAuditLogStreamPayload()));
        HTTP.verifyHeader(
                PUT, "/enterprises/enterprise/audit-log/streams/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateAuditLogStream_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/enterprises/enterprise/audit-log/streams/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminAuditLogApi, Object> request = api -> api.updateAuditLogStream(
                "enterprise", 3_000_000_000L, EnterpriseAdminCatalogFixtures.updateAuditLogStreamPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/audit-log/streams/3000000000");
    }

    @Test
    void deleteAuditLogStream_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/enterprises/enterprise/audit-log/streams/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteAuditLogStream("enterprise", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/audit-log/streams/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/audit-log/streams/3000000000");
    }

    @Test
    void deleteAuditLogStream_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/enterprises/enterprise/audit-log/streams/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminAuditLogApi> request =
                api -> api.deleteAuditLogStream("enterprise", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/audit-log/streams/3000000000");
    }
}
