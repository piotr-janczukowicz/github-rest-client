package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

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
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubActionsWorkflowsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActionsWorkflowsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActionsWorkflowsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubActionsWorkflowsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubActionsWorkflowsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listRepoWorkflows_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/workflows",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubWorkflows.class, "workflows.json"))
                        .header("Link", "<" + base + "/repos/owner/repo/actions/workflows?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubWorkflows.class, "workflows.json")));

        final List<GitHubWorkflow> items =
                call(api -> api.listRepoWorkflows("owner", "repo").all());

        final List<GitHubWorkflow> once = ActionsCatalogFixtures.workflows().workflows();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/workflows", 2);
    }

    @Test
    void getWorkflow_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/workflows/workflow_id",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubWorkflow.class, "workflow.json")));

        final Optional<GitHubWorkflow> result = call(api -> api.getWorkflow("owner", "repo", "workflow_id"));

        assertThat(result).contains(ActionsCatalogFixtures.workflow());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/workflows/workflow_id");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/workflows/workflow_id");
    }

    @Test
    void getWorkflow_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/actions/workflows/workflow_id", GitHubApiStubSupport.notFound());

        final Optional<GitHubWorkflow> result = call(api -> api.getWorkflow("owner", "repo", "workflow_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/workflows/workflow_id");
    }

    @Test
    void disableWorkflow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/actions/workflows/workflow_id/disable", GitHubApiStubSupport.noContent());

        run(api -> api.disableWorkflow("owner", "repo", "workflow_id"));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/workflows/workflow_id/disable");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/actions/workflows/workflow_id/disable");
    }

    @Test
    void disableWorkflow_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/actions/workflows/workflow_id/disable", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsWorkflowsApi> request =
                api -> api.disableWorkflow("owner", "repo", "workflow_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/workflows/workflow_id/disable");
    }

    @Test
    void createWorkflowDispatch_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/actions/workflows/workflow_id/dispatches",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubWorkflowDispatchResponse.class, "workflow-dispatch-response.json")));

        final GitHubWorkflowDispatchResponse result = call(api -> api.createWorkflowDispatch(
                "owner", "repo", "workflow_id", ActionsCatalogFixtures.createWorkflowDispatchPayload()));

        assertThat(result).isEqualTo(ActionsCatalogFixtures.workflowDispatchResponse());
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/workflows/workflow_id/dispatches");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/actions/workflows/workflow_id/dispatches",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.createWorkflowDispatchPayload()));
        HTTP.verifyHeader(
                POST, "/repos/owner/repo/actions/workflows/workflow_id/dispatches", "Content-Type", "application/json");
    }

    @Test
    void createWorkflowDispatch_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/actions/workflows/workflow_id/dispatches", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActionsWorkflowsApi, Object> request = api -> api.createWorkflowDispatch(
                "owner", "repo", "workflow_id", ActionsCatalogFixtures.createWorkflowDispatchPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/workflows/workflow_id/dispatches");
    }

    @Test
    void enableWorkflow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/repos/owner/repo/actions/workflows/workflow_id/enable", GitHubApiStubSupport.noContent());

        run(api -> api.enableWorkflow("owner", "repo", "workflow_id"));

        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/workflows/workflow_id/enable");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/actions/workflows/workflow_id/enable");
    }

    @Test
    void enableWorkflow_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/actions/workflows/workflow_id/enable", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsWorkflowsApi> request = api -> api.enableWorkflow("owner", "repo", "workflow_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/actions/workflows/workflow_id/enable");
    }

    @Test
    void getWorkflowUsage_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/workflows/workflow_id/timing",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubWorkflowUsage.class, "workflow-usage.json")));

        final Optional<GitHubWorkflowUsage> result = call(api -> api.getWorkflowUsage("owner", "repo", "workflow_id"));

        assertThat(result).contains(ActionsCatalogFixtures.workflowUsage());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/workflows/workflow_id/timing");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/workflows/workflow_id/timing");
    }

    @Test
    void getWorkflowUsage_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/actions/workflows/workflow_id/timing", GitHubApiStubSupport.notFound());

        final Optional<GitHubWorkflowUsage> result = call(api -> api.getWorkflowUsage("owner", "repo", "workflow_id"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/workflows/workflow_id/timing");
    }
}
