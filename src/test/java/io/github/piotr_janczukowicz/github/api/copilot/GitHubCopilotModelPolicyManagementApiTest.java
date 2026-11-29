package io.github.piotr_janczukowicz.github.api.copilot;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubCopilotModelPolicyManagementApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCopilotModelPolicyManagementApi api() {
        return new GitHubCopilotModelPolicyManagementApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCopilotModelPolicyManagementApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getOrganizationModelPolicies_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotModelPolicyManagementApi otherFlavor =
                new GitHubCopilotModelPolicyManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrganizationModelPolicies("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getOrganizationModelPolicies_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotModelPolicyManagementApi otherFlavor =
                new GitHubCopilotModelPolicyManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrganizationModelPolicies("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getOrganizationModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetOrganizationModelPoliciesResponse.class,
                                "get-organization-model-policies-response.json")));

        final GitHubGetOrganizationModelPoliciesResponse result = api().getOrganizationModelPolicies("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.getOrganizationModelPoliciesResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/copilot/model-policies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOrganizationModelPolicies_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getOrganizationModelPolicies("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrganizationModelPolicies_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotModelPolicyManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrganizationModelPolicies(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateOrganizationModelPolicies_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotModelPolicyManagementApi otherFlavor =
                new GitHubCopilotModelPolicyManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateOrganizationModelPolicies(
                "org", CopilotCatalogFixtures.updateOrganizationModelPoliciesPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateOrganizationModelPolicies_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotModelPolicyManagementApi otherFlavor =
                new GitHubCopilotModelPolicyManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateOrganizationModelPolicies(
                "org", CopilotCatalogFixtures.updateOrganizationModelPoliciesPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateOrganizationModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubUpdateOrganizationModelPoliciesResponse.class,
                                "update-organization-model-policies-response.json")));

        final GitHubUpdateOrganizationModelPoliciesResponse result = api().updateOrganizationModelPolicies(
                        "org", CopilotCatalogFixtures.updateOrganizationModelPoliciesPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.updateOrganizationModelPoliciesResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /orgs/org/copilot/model-policies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"default_availability\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateOrganizationModelPolicies_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateOrganizationModelPolicies(
                        "org", CopilotCatalogFixtures.updateOrganizationModelPoliciesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateOrganizationModelPolicies_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotModelPolicyManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateOrganizationModelPolicies("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateOrganizationModelPolicies_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotModelPolicyManagementApi api = api();
        final GitHubUpdateOrganizationModelPoliciesPayload payload =
                CopilotCatalogFixtures.updateOrganizationModelPoliciesPayload();

        final Throwable thrown = catchThrowable(() -> api.updateOrganizationModelPolicies(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
