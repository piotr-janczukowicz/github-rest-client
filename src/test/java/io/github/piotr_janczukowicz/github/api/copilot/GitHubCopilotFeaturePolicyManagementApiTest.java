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
class GitHubCopilotFeaturePolicyManagementApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCopilotFeaturePolicyManagementApi api() {
        return new GitHubCopilotFeaturePolicyManagementApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCopilotFeaturePolicyManagementApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getOrganizationFeaturePolicies_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotFeaturePolicyManagementApi otherFlavor =
                new GitHubCopilotFeaturePolicyManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrganizationFeaturePolicies("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getOrganizationFeaturePolicies_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotFeaturePolicyManagementApi otherFlavor =
                new GitHubCopilotFeaturePolicyManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrganizationFeaturePolicies("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getOrganizationFeaturePolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetOrganizationFeaturePoliciesResponse.class,
                                "get-organization-feature-policies-response.json")));

        final GitHubGetOrganizationFeaturePoliciesResponse result = api().getOrganizationFeaturePolicies("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.getOrganizationFeaturePoliciesResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/copilot/feature-policies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOrganizationFeaturePolicies_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getOrganizationFeaturePolicies("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrganizationFeaturePolicies_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotFeaturePolicyManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrganizationFeaturePolicies(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateOrganizationFeaturePolicies_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotFeaturePolicyManagementApi otherFlavor =
                new GitHubCopilotFeaturePolicyManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateOrganizationFeaturePolicies(
                "org", CopilotCatalogFixtures.updateOrganizationFeaturePoliciesPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateOrganizationFeaturePolicies_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotFeaturePolicyManagementApi otherFlavor =
                new GitHubCopilotFeaturePolicyManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateOrganizationFeaturePolicies(
                "org", CopilotCatalogFixtures.updateOrganizationFeaturePoliciesPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateOrganizationFeaturePolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubUpdateOrganizationFeaturePoliciesResponse.class,
                                "update-organization-feature-policies-response.json")));

        final GitHubUpdateOrganizationFeaturePoliciesResponse result = api().updateOrganizationFeaturePolicies(
                        "org", CopilotCatalogFixtures.updateOrganizationFeaturePoliciesPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.updateOrganizationFeaturePoliciesResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /orgs/org/copilot/feature-policies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"default_availability\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateOrganizationFeaturePolicies_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateOrganizationFeaturePolicies(
                        "org", CopilotCatalogFixtures.updateOrganizationFeaturePoliciesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateOrganizationFeaturePolicies_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotFeaturePolicyManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateOrganizationFeaturePolicies("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateOrganizationFeaturePolicies_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotFeaturePolicyManagementApi api = api();
        final GitHubUpdateOrganizationFeaturePoliciesPayload payload =
                CopilotCatalogFixtures.updateOrganizationFeaturePoliciesPayload();

        final Throwable thrown = catchThrowable(() -> api.updateOrganizationFeaturePolicies(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
