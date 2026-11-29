package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubEnterpriseAdminSecurityAdvisoriesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminSecurityAdvisoriesApi api() {
        return new GitHubEnterpriseAdminSecurityAdvisoriesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminSecurityAdvisoriesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void syncEnterpriseInnersourceVulnerabilities_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminSecurityAdvisoriesApi otherFlavor = new GitHubEnterpriseAdminSecurityAdvisoriesApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.syncEnterpriseInnersourceVulnerabilities(
                "enterprise", EnterpriseAdminCatalogFixtures.syncEnterpriseInnersourceVulnerabilitiesPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void syncEnterpriseInnersourceVulnerabilities_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminSecurityAdvisoriesApi otherFlavor = new GitHubEnterpriseAdminSecurityAdvisoriesApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.syncEnterpriseInnersourceVulnerabilities(
                "enterprise", EnterpriseAdminCatalogFixtures.syncEnterpriseInnersourceVulnerabilitiesPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void syncEnterpriseInnersourceVulnerabilities_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubExternalVulnerabilitySyncAccepted.class,
                                "external-vulnerability-sync-accepted.json")));

        final GitHubExternalVulnerabilitySyncAccepted result = api().syncEnterpriseInnersourceVulnerabilities(
                        "enterprise", EnterpriseAdminCatalogFixtures.syncEnterpriseInnersourceVulnerabilitiesPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.externalVulnerabilitySyncAccepted());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/innersource-vulnerabilities/sync");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"vulnerabilities\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void syncEnterpriseInnersourceVulnerabilities_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().syncEnterpriseInnersourceVulnerabilities(
                        "enterprise",
                        EnterpriseAdminCatalogFixtures.syncEnterpriseInnersourceVulnerabilitiesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void syncEnterpriseInnersourceVulnerabilities_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminSecurityAdvisoriesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.syncEnterpriseInnersourceVulnerabilities("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void syncEnterpriseInnersourceVulnerabilities_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminSecurityAdvisoriesApi api = api();
        final GitHubSyncEnterpriseInnersourceVulnerabilitiesPayload payload =
                EnterpriseAdminCatalogFixtures.syncEnterpriseInnersourceVulnerabilitiesPayload();

        final Throwable thrown = catchThrowable(() -> api.syncEnterpriseInnersourceVulnerabilities(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getEnterpriseInnersourceVulnerabilitySyncStatus_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminSecurityAdvisoriesApi otherFlavor = new GitHubEnterpriseAdminSecurityAdvisoriesApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getEnterpriseInnersourceVulnerabilitySyncStatus("enterprise", "job_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getEnterpriseInnersourceVulnerabilitySyncStatus_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminSecurityAdvisoriesApi otherFlavor = new GitHubEnterpriseAdminSecurityAdvisoriesApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getEnterpriseInnersourceVulnerabilitySyncStatus("enterprise", "job_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getEnterpriseInnersourceVulnerabilitySyncStatus_shouldReturnOk_whenTheStatusIs200() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResponse.class,
                                "get-enterprise-innersource-vulnerability-sync-status-response-error.json")));

        final Optional<GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResult> result =
                api().getEnterpriseInnersourceVulnerabilitySyncStatus("enterprise", "job_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .contains(new GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResult.Ok(
                            EnterpriseAdminCatalogFixtures
                                    .getEnterpriseInnersourceVulnerabilitySyncStatusResponseError()));
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/innersource-vulnerabilities/sync/status/job_id");
        });
    }

    @Test
    void getEnterpriseInnersourceVulnerabilitySyncStatus_shouldReturnAccepted_whenTheStatusIs202() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        202,
                        FileUtils.readString(
                                GitHubExternalVulnerabilitySyncStatus.class,
                                "external-vulnerability-sync-status.json")));

        final Optional<GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResult> result =
                api().getEnterpriseInnersourceVulnerabilitySyncStatus("enterprise", "job_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .contains(new GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResult.Accepted(
                            EnterpriseAdminCatalogFixtures.externalVulnerabilitySyncStatus()));
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/innersource-vulnerabilities/sync/status/job_id");
        });
    }

    @Test
    void getEnterpriseInnersourceVulnerabilitySyncStatus_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGetEnterpriseInnersourceVulnerabilitySyncStatusResult> result =
                api().getEnterpriseInnersourceVulnerabilitySyncStatus("enterprise", "job_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEnterpriseInnersourceVulnerabilitySyncStatus_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminSecurityAdvisoriesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getEnterpriseInnersourceVulnerabilitySyncStatus(value, "job_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
