package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubCopilotCustomAgentsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCopilotCustomAgentsApi api() {
        return new GitHubCopilotCustomAgentsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCopilotCustomAgentsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getCopilotCustomAgentsForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCustomAgentsApi otherFlavor =
                new GitHubCopilotCustomAgentsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCopilotCustomAgentsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCopilotCustomAgentsForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotCustomAgentsApi otherFlavor =
                new GitHubCopilotCustomAgentsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCopilotCustomAgentsForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCopilotCustomAgentsForEnterprise_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetCopilotCustomAgentsForEnterpriseResponse.class,
                                "get-copilot-custom-agents-for-enterprise-response.json")));

        final GitHubPage<GitHubCopilotCustomAgent> page = api().getCopilotCustomAgentsForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CopilotCatalogFixtures.getCopilotCustomAgentsForEnterpriseResponse()
                            .customAgents());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/custom-agents");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getCopilotCustomAgentsForEnterprise_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetCopilotCustomAgentsForEnterpriseResponse.class,
                                "get-copilot-custom-agents-for-enterprise-response.json")));

        final GitHubPage<GitHubCopilotCustomAgent> page =
                api().getCopilotCustomAgentsForEnterprise("enterprise", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(CopilotCatalogFixtures.getCopilotCustomAgentsForEnterpriseResponse()
                            .customAgents());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/custom-agents");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void getCopilotCustomAgentsForEnterprise_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCopilotCustomAgentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCopilotCustomAgentsForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCopilotCustomAgentsForEnterprise_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCopilotCustomAgentsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getCopilotCustomAgentsForEnterprise("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCopilotCustomAgentsForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotCustomAgentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCopilotCustomAgentsForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCopilotCustomAgentsSourceForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCustomAgentsApi otherFlavor =
                new GitHubCopilotCustomAgentsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getCopilotCustomAgentsSourceForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCopilotCustomAgentsSourceForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCopilotCustomAgentsApi otherFlavor =
                new GitHubCopilotCustomAgentsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getCopilotCustomAgentsSourceForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCopilotCustomAgentsSourceForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetCopilotCustomAgentsSourceForEnterpriseResponse.class,
                                "get-copilot-custom-agents-source-for-enterprise-response.json")));

        final GitHubGetCopilotCustomAgentsSourceForEnterpriseResponse result =
                api().getCopilotCustomAgentsSourceForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(CopilotCatalogFixtures.getCopilotCustomAgentsSourceForEnterpriseResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/custom-agents/source");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCopilotCustomAgentsSourceForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getCopilotCustomAgentsSourceForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCopilotCustomAgentsSourceForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotCustomAgentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCopilotCustomAgentsSourceForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setCopilotCustomAgentsSourceForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCustomAgentsApi otherFlavor =
                new GitHubCopilotCustomAgentsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setCopilotCustomAgentsSourceForEnterprise(
                "enterprise", CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setCopilotCustomAgentsSourceForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCopilotCustomAgentsApi otherFlavor =
                new GitHubCopilotCustomAgentsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setCopilotCustomAgentsSourceForEnterprise(
                "enterprise", CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterprisePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setCopilotCustomAgentsSourceForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSetCopilotCustomAgentsSourceForEnterpriseResponse.class,
                                "set-copilot-custom-agents-source-for-enterprise-response.json")));

        final GitHubSetCopilotCustomAgentsSourceForEnterpriseResponse result =
                api().setCopilotCustomAgentsSourceForEnterprise(
                                "enterprise",
                                CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterprisePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterpriseResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/copilot/custom-agents/source");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"organization_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setCopilotCustomAgentsSourceForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setCopilotCustomAgentsSourceForEnterprise(
                        "enterprise", CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setCopilotCustomAgentsSourceForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotCustomAgentsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setCopilotCustomAgentsSourceForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setCopilotCustomAgentsSourceForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotCustomAgentsApi api = api();
        final GitHubSetCopilotCustomAgentsSourceForEnterprisePayload payload =
                CopilotCatalogFixtures.setCopilotCustomAgentsSourceForEnterprisePayload();

        final Throwable thrown = catchThrowable(() -> api.setCopilotCustomAgentsSourceForEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteCopilotCustomAgentsSourceForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCustomAgentsApi otherFlavor =
                new GitHubCopilotCustomAgentsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteCopilotCustomAgentsSourceForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteCopilotCustomAgentsSourceForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCopilotCustomAgentsApi otherFlavor =
                new GitHubCopilotCustomAgentsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteCopilotCustomAgentsSourceForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteCopilotCustomAgentsSourceForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteCopilotCustomAgentsSourceForEnterprise("enterprise");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/copilot/custom-agents/source");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteCopilotCustomAgentsSourceForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteCopilotCustomAgentsSourceForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteCopilotCustomAgentsSourceForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotCustomAgentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteCopilotCustomAgentsSourceForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
