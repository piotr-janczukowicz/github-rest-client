package io.github.piotr_janczukowicz.github.api.actions;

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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubActionsWorkflowsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubActionsWorkflowsApi api() {
        return new GitHubActionsWorkflowsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubActionsWorkflowsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listRepoWorkflows_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWorkflows.class, "workflows.json")));

        final GitHubPage<GitHubWorkflow> page = api().listRepoWorkflows("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.workflows().workflows());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/workflows");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listRepoWorkflows_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWorkflows.class, "workflows.json")));

        final GitHubPage<GitHubWorkflow> page = api().listRepoWorkflows("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            ActionsCatalogFixtures.workflows().workflows());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/actions/workflows");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listRepoWorkflows_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubActionsWorkflowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoWorkflows("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoWorkflows_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubActionsWorkflowsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listRepoWorkflows("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepoWorkflows_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoWorkflows(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkflow_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWorkflow.class, "workflow.json")));

        final Optional<GitHubWorkflow> result = api().getWorkflow("owner", "repo", "workflow_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.workflow());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/workflows/workflow_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWorkflow_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubWorkflow> result = api().getWorkflow("owner", "repo", "workflow_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWorkflow_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWorkflow(value, "repo", "workflow_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void disableWorkflow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().disableWorkflow("owner", "repo", "workflow_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/actions/workflows/workflow_id/disable");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void disableWorkflow_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().disableWorkflow("owner", "repo", "workflow_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void disableWorkflow_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.disableWorkflow(value, "repo", "workflow_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createWorkflowDispatch_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubWorkflowDispatchResponse.class, "workflow-dispatch-response.json")));

        final GitHubWorkflowDispatchResponse result = api().createWorkflowDispatch(
                        "owner", "repo", "workflow_id", ActionsCatalogFixtures.createWorkflowDispatchPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ActionsCatalogFixtures.workflowDispatchResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/actions/workflows/workflow_id/dispatches");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"ref\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createWorkflowDispatch_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createWorkflowDispatch(
                        "owner", "repo", "workflow_id", ActionsCatalogFixtures.createWorkflowDispatchPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createWorkflowDispatch_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubActionsWorkflowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createWorkflowDispatch("owner", "repo", "workflow_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createWorkflowDispatch_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowsApi api = api();
        final GitHubCreateWorkflowDispatchPayload payload = ActionsCatalogFixtures.createWorkflowDispatchPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createWorkflowDispatch(value, "repo", "workflow_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void enableWorkflow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().enableWorkflow("owner", "repo", "workflow_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/actions/workflows/workflow_id/enable");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void enableWorkflow_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().enableWorkflow("owner", "repo", "workflow_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void enableWorkflow_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.enableWorkflow(value, "repo", "workflow_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getWorkflowUsage_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubActionsWorkflowsApi otherFlavor =
                new GitHubActionsWorkflowsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getWorkflowUsage("owner", "repo", "workflow_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getWorkflowUsage_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubActionsWorkflowsApi otherFlavor =
                new GitHubActionsWorkflowsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getWorkflowUsage("owner", "repo", "workflow_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getWorkflowUsage_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubWorkflowUsage.class, "workflow-usage.json")));

        final Optional<GitHubWorkflowUsage> result = api().getWorkflowUsage("owner", "repo", "workflow_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(ActionsCatalogFixtures.workflowUsage());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/actions/workflows/workflow_id/timing");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getWorkflowUsage_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubWorkflowUsage> result = api().getWorkflowUsage("owner", "repo", "workflow_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getWorkflowUsage_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubActionsWorkflowsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getWorkflowUsage(value, "repo", "workflow_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
