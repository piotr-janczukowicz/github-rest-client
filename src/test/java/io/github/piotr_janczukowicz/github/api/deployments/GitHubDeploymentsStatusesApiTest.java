package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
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
class GitHubDeploymentsStatusesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubDeploymentsStatusesApi api() {
        return new GitHubDeploymentsStatusesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubDeploymentsStatusesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listDeploymentStatuses_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubDeploymentStatus.class, "deployment-status.json") + "]"));

        final GitHubPage<GitHubDeploymentStatus> page = api().listDeploymentStatuses("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DeploymentsCatalogFixtures.deploymentStatus());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/deployments/3000000000/statuses");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listDeploymentStatuses_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubDeploymentStatus.class, "deployment-status.json") + "]"));

        final GitHubPage<GitHubDeploymentStatus> page =
                api().listDeploymentStatuses("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(DeploymentsCatalogFixtures.deploymentStatus());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/deployments/3000000000/statuses");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listDeploymentStatuses_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubDeploymentsStatusesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listDeploymentStatuses("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDeploymentStatuses_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubDeploymentsStatusesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listDeploymentStatuses("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDeploymentStatuses_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDeploymentsStatusesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listDeploymentStatuses(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createDeploymentStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubDeploymentStatus.class, "deployment-status.json")));

        final GitHubDeploymentStatus result = api().createDeploymentStatus(
                        "owner", "repo", 3_000_000_000L, DeploymentsCatalogFixtures.createDeploymentStatusPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DeploymentsCatalogFixtures.deploymentStatus());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/deployments/3000000000/statuses");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"state\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createDeploymentStatus_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createDeploymentStatus(
                        "owner", "repo", 3_000_000_000L, DeploymentsCatalogFixtures.createDeploymentStatusPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createDeploymentStatus_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubDeploymentsStatusesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createDeploymentStatus("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createDeploymentStatus_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDeploymentsStatusesApi api = api();
        final GitHubCreateDeploymentStatusPayload payload = DeploymentsCatalogFixtures.createDeploymentStatusPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createDeploymentStatus(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getDeploymentStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubDeploymentStatus.class, "deployment-status.json")));

        final Optional<GitHubDeploymentStatus> result =
                api().getDeploymentStatus("owner", "repo", 3_000_000_000L, 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DeploymentsCatalogFixtures.deploymentStatus());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/deployments/3000000000/statuses/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getDeploymentStatus_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubDeploymentStatus> result =
                api().getDeploymentStatus("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getDeploymentStatus_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDeploymentsStatusesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getDeploymentStatus(value, "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
