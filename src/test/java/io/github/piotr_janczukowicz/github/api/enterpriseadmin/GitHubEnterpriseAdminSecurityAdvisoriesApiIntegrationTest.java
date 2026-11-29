package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubEnterpriseAdminSecurityAdvisoriesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminSecurityAdvisoriesApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminSecurityAdvisoriesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void syncEnterpriseInnersourceVulnerabilities_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/innersource-vulnerabilities/sync",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubExternalVulnerabilitySyncAccepted.class, "external-vulnerability-sync-accepted.json")));

        final GitHubExternalVulnerabilitySyncAccepted result = call(api -> api.syncEnterpriseInnersourceVulnerabilities(
                "enterprise", EnterpriseAdminCatalogFixtures.syncEnterpriseInnersourceVulnerabilitiesPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.externalVulnerabilitySyncAccepted());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/innersource-vulnerabilities/sync");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/innersource-vulnerabilities/sync",
                GitHubApiStubSupport.json(
                        EnterpriseAdminCatalogFixtures.syncEnterpriseInnersourceVulnerabilitiesPayload()));
        HTTP.verifyHeader(
                POST, "/enterprises/enterprise/innersource-vulnerabilities/sync", "Content-Type", "application/json");
    }

    @Test
    void syncEnterpriseInnersourceVulnerabilities_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/enterprises/enterprise/innersource-vulnerabilities/sync", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminSecurityAdvisoriesApi, Object> request =
                api -> api.syncEnterpriseInnersourceVulnerabilities(
                        "enterprise", EnterpriseAdminCatalogFixtures.syncEnterpriseInnersourceVulnerabilitiesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/innersource-vulnerabilities/sync");
    }

    @Test
    void getEnterpriseInnersourceVulnerabilitySyncStatus_shouldReturnOk_whenTheStatusIs200() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/innersource-vulnerabilities/sync/status/job_id",
                StubHttpServer.status(200)
                        .header("Content-Type", "application/json")
                        .body((FileUtils.readString(
                                        GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResponse.class,
                                        "get-enterprise-innersource-vulnerability-sync-status-response-error.json"))
                                .getBytes(StandardCharsets.UTF_8)));

        final Optional<GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResult> result =
                call(api -> api.getEnterpriseInnersourceVulnerabilitySyncStatus("enterprise", "job_id"));

        assertThat(result)
                .contains(new GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResult.Ok(
                        EnterpriseAdminCatalogFixtures.getEnterpriseInnersourceVulnerabilitySyncStatusResponseError()));
        HTTP.verifyRequested(GET, "/enterprises/enterprise/innersource-vulnerabilities/sync/status/job_id");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/innersource-vulnerabilities/sync/status/job_id");
    }

    @Test
    void getEnterpriseInnersourceVulnerabilitySyncStatus_shouldReturnAccepted_whenTheStatusIs202() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/innersource-vulnerabilities/sync/status/job_id",
                StubHttpServer.status(202)
                        .header("Content-Type", "application/json")
                        .body((FileUtils.readString(
                                        GitHubExternalVulnerabilitySyncStatus.class,
                                        "external-vulnerability-sync-status.json"))
                                .getBytes(StandardCharsets.UTF_8)));

        final Optional<GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResult> result =
                call(api -> api.getEnterpriseInnersourceVulnerabilitySyncStatus("enterprise", "job_id"));

        assertThat(result)
                .contains(new GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResult.Accepted(
                        EnterpriseAdminCatalogFixtures.externalVulnerabilitySyncStatus()));
        HTTP.verifyRequested(GET, "/enterprises/enterprise/innersource-vulnerabilities/sync/status/job_id");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/innersource-vulnerabilities/sync/status/job_id");
    }

    @Test
    void getEnterpriseInnersourceVulnerabilitySyncStatus_shouldAnswerNotFound_whenResponseIsNotFound()
            throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/innersource-vulnerabilities/sync/status/job_id",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResult> result =
                call(api -> api.getEnterpriseInnersourceVulnerabilitySyncStatus("enterprise", "job_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/innersource-vulnerabilities/sync/status/job_id");
    }
}
