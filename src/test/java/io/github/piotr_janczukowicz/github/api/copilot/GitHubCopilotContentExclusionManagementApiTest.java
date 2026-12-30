package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiSamples;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubCopilotContentExclusionManagementApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCopilotContentExclusionManagementApi api() {
        return new GitHubCopilotContentExclusionManagementApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCopilotContentExclusionManagementApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void copilotContentExclusionForOrganization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotContentExclusionManagementApi otherFlavor = new GitHubCopilotContentExclusionManagementApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotContentExclusionForOrganization("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void copilotContentExclusionForOrganization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotContentExclusionManagementApi otherFlavor = new GitHubCopilotContentExclusionManagementApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotContentExclusionForOrganization("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void copilotContentExclusionForOrganization_shouldReturnTheValuesByName_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "{\"alpha\":[\"x\"]}"));

        final Map<String, List<String>> result = api().copilotContentExclusionForOrganization("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(Map.of("alpha", List.of("x")));
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/copilot/content_exclusion");
        });
    }

    @Test
    void copilotContentExclusionForOrganization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().copilotContentExclusionForOrganization("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void copilotContentExclusionForOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotContentExclusionManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.copilotContentExclusionForOrganization(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setCopilotContentExclusionForOrganization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotContentExclusionManagementApi otherFlavor = new GitHubCopilotContentExclusionManagementApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setCopilotContentExclusionForOrganization(
                "org", Map.of("alpha", List.of(GitHubApiSamples.gitHubCopilotContentExclusionRule()))));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setCopilotContentExclusionForOrganization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCopilotContentExclusionManagementApi otherFlavor = new GitHubCopilotContentExclusionManagementApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setCopilotContentExclusionForOrganization(
                "org", Map.of("alpha", List.of(GitHubApiSamples.gitHubCopilotContentExclusionRule()))));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setCopilotContentExclusionForOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSetCopilotContentExclusionForOrganizationResponse.class,
                                "set-copilot-content-exclusion-for-organization-response.json")));

        final GitHubSetCopilotContentExclusionForOrganizationResponse result =
                api().setCopilotContentExclusionForOrganization(
                                "org", Map.of("alpha", List.of(GitHubApiSamples.gitHubCopilotContentExclusionRule())));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(CopilotCatalogFixtures.setCopilotContentExclusionForOrganizationResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /orgs/org/copilot/content_exclusion");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"alpha\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setCopilotContentExclusionForOrganization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setCopilotContentExclusionForOrganization(
                        "org", Map.of("alpha", List.of(GitHubApiSamples.gitHubCopilotContentExclusionRule()))));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setCopilotContentExclusionForOrganization_shouldRefuseNull_whenBodyIsNull() throws Exception {
        final GitHubCopilotContentExclusionManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setCopilotContentExclusionForOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setCopilotContentExclusionForOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotContentExclusionManagementApi api = api();
        final Map<String, List<GitHubCopilotContentExclusionRule>> body =
                Map.of("alpha", List.of(GitHubApiSamples.gitHubCopilotContentExclusionRule()));

        final Throwable thrown = catchThrowable(() -> api.setCopilotContentExclusionForOrganization(value, body));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void copilotContentExclusionForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotContentExclusionManagementApi otherFlavor = new GitHubCopilotContentExclusionManagementApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotContentExclusionForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void copilotContentExclusionForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotContentExclusionManagementApi otherFlavor = new GitHubCopilotContentExclusionManagementApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.copilotContentExclusionForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void copilotContentExclusionForEnterprise_shouldReturnTheValuesByName_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "{\"alpha\":[\"x\"]}"));

        final Map<String, List<String>> result = api().copilotContentExclusionForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(Map.of("alpha", List.of("x")));
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/content_exclusion");
        });
    }

    @Test
    void copilotContentExclusionForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().copilotContentExclusionForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void copilotContentExclusionForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotContentExclusionManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.copilotContentExclusionForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setCopilotContentExclusionForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotContentExclusionManagementApi otherFlavor = new GitHubCopilotContentExclusionManagementApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setCopilotContentExclusionForEnterprise(
                "enterprise",
                Map.of("alpha", List.of(GitHubApiSamples.gitHubCopilotEnterpriseContentExclusionRule()))));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setCopilotContentExclusionForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCopilotContentExclusionManagementApi otherFlavor = new GitHubCopilotContentExclusionManagementApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setCopilotContentExclusionForEnterprise(
                "enterprise",
                Map.of("alpha", List.of(GitHubApiSamples.gitHubCopilotEnterpriseContentExclusionRule()))));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setCopilotContentExclusionForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSetCopilotContentExclusionForEnterpriseResponse.class,
                                "set-copilot-content-exclusion-for-enterprise-response.json")));

        final GitHubSetCopilotContentExclusionForEnterpriseResponse result =
                api().setCopilotContentExclusionForEnterprise(
                                "enterprise",
                                Map.of(
                                        "alpha",
                                        List.of(GitHubApiSamples.gitHubCopilotEnterpriseContentExclusionRule())));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(CopilotCatalogFixtures.setCopilotContentExclusionForEnterpriseResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/copilot/content_exclusion");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"alpha\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setCopilotContentExclusionForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setCopilotContentExclusionForEnterprise(
                        "enterprise",
                        Map.of("alpha", List.of(GitHubApiSamples.gitHubCopilotEnterpriseContentExclusionRule()))));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setCopilotContentExclusionForEnterprise_shouldRefuseNull_whenBodyIsNull() throws Exception {
        final GitHubCopilotContentExclusionManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setCopilotContentExclusionForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("body");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setCopilotContentExclusionForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotContentExclusionManagementApi api = api();
        final Map<String, List<GitHubCopilotEnterpriseContentExclusionRule>> body =
                Map.of("alpha", List.of(GitHubApiSamples.gitHubCopilotEnterpriseContentExclusionRule()));

        final Throwable thrown = catchThrowable(() -> api.setCopilotContentExclusionForEnterprise(value, body));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
