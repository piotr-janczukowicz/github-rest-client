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
class GitHubDeploymentsBranchPoliciesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubDeploymentsBranchPoliciesApi api() {
        return new GitHubDeploymentsBranchPoliciesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubDeploymentsBranchPoliciesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listDeploymentBranchPolicies_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubDeploymentBranchPoliciesPage.class, "deployment-branch-policies-page.json")));

        final GitHubPage<GitHubDeploymentBranchPolicy> page =
                api().listDeploymentBranchPolicies("owner", "repo", "environment_name");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(DeploymentsCatalogFixtures.deploymentBranchPoliciesPage()
                            .branchPolicies());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/environments/environment_name/deployment-branch-policies");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listDeploymentBranchPolicies_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubDeploymentBranchPoliciesPage.class, "deployment-branch-policies-page.json")));

        final GitHubPage<GitHubDeploymentBranchPolicy> page =
                api().listDeploymentBranchPolicies("owner", "repo", "environment_name", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(DeploymentsCatalogFixtures.deploymentBranchPoliciesPage()
                            .branchPolicies());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/environments/environment_name/deployment-branch-policies");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listDeploymentBranchPolicies_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubDeploymentsBranchPoliciesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listDeploymentBranchPolicies("owner", "repo", "environment_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listDeploymentBranchPolicies_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubDeploymentsBranchPoliciesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listDeploymentBranchPolicies("owner", "repo", "environment_name", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listDeploymentBranchPolicies_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDeploymentsBranchPoliciesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listDeploymentBranchPolicies(value, "repo", "environment_name"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createDeploymentBranchPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubDeploymentBranchPolicy.class, "deployment-branch-policy.json")));

        final GitHubDeploymentBranchPolicy result = api().createDeploymentBranchPolicy(
                        "owner",
                        "repo",
                        "environment_name",
                        DeploymentsCatalogFixtures.createDeploymentBranchPolicyPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DeploymentsCatalogFixtures.deploymentBranchPolicy());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/environments/environment_name/deployment-branch-policies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createDeploymentBranchPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createDeploymentBranchPolicy(
                        "owner",
                        "repo",
                        "environment_name",
                        DeploymentsCatalogFixtures.createDeploymentBranchPolicyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createDeploymentBranchPolicy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubDeploymentsBranchPoliciesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createDeploymentBranchPolicy("owner", "repo", "environment_name", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createDeploymentBranchPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDeploymentsBranchPoliciesApi api = api();
        final GitHubCreateDeploymentBranchPolicyPayload payload =
                DeploymentsCatalogFixtures.createDeploymentBranchPolicyPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createDeploymentBranchPolicy(value, "repo", "environment_name", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getDeploymentBranchPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubDeploymentBranchPolicy.class, "deployment-branch-policy.json")));

        final Optional<GitHubDeploymentBranchPolicy> result =
                api().getDeploymentBranchPolicy("owner", "repo", "environment_name", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(DeploymentsCatalogFixtures.deploymentBranchPolicy());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "GET /repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getDeploymentBranchPolicy_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubDeploymentBranchPolicy> result =
                api().getDeploymentBranchPolicy("owner", "repo", "environment_name", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getDeploymentBranchPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDeploymentsBranchPoliciesApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getDeploymentBranchPolicy(value, "repo", "environment_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateDeploymentBranchPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubDeploymentBranchPolicy.class, "deployment-branch-policy.json")));

        final GitHubDeploymentBranchPolicy result = api().updateDeploymentBranchPolicy(
                        "owner",
                        "repo",
                        "environment_name",
                        3_000_000_000L,
                        DeploymentsCatalogFixtures.updateDeploymentBranchPolicyPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DeploymentsCatalogFixtures.deploymentBranchPolicy());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "PUT /repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateDeploymentBranchPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateDeploymentBranchPolicy(
                        "owner",
                        "repo",
                        "environment_name",
                        3_000_000_000L,
                        DeploymentsCatalogFixtures.updateDeploymentBranchPolicyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateDeploymentBranchPolicy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubDeploymentsBranchPoliciesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateDeploymentBranchPolicy("owner", "repo", "environment_name", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateDeploymentBranchPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDeploymentsBranchPoliciesApi api = api();
        final GitHubUpdateDeploymentBranchPolicyPayload payload =
                DeploymentsCatalogFixtures.updateDeploymentBranchPolicyPayload();

        final Throwable thrown = catchThrowable(
                () -> api.updateDeploymentBranchPolicy(value, "repo", "environment_name", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteDeploymentBranchPolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteDeploymentBranchPolicy("owner", "repo", "environment_name", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "DELETE /repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteDeploymentBranchPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteDeploymentBranchPolicy("owner", "repo", "environment_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteDeploymentBranchPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDeploymentsBranchPoliciesApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.deleteDeploymentBranchPolicy(value, "repo", "environment_name", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
