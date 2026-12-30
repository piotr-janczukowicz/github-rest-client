package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubDeployment;
import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.net.URI;
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubActionsWorkflowRunsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActionsWorkflowRunsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActionsWorkflowRunsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubActionsWorkflowRunsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubActionsWorkflowRunsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void reRunJobForWorkflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/actions/jobs/3000000000/rerun", GitHubApiStubSupport.noContent());

        run(api -> api.reRunJobForWorkflowRun(
                "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.reRunJobForWorkflowRunPayload()));

        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/jobs/3000000000/rerun");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/actions/jobs/3000000000/rerun",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.reRunJobForWorkflowRunPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/actions/jobs/3000000000/rerun", "Content-Type", "application/json");
    }

    @Test
    void reRunJobForWorkflowRun_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/actions/jobs/3000000000/rerun", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsWorkflowRunsApi> request = api -> api.reRunJobForWorkflowRun(
                "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.reRunJobForWorkflowRunPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/jobs/3000000000/rerun");
    }

    @Test
    void reRunJobForWorkflowRunWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/actions/jobs/3000000000/rerun", GitHubApiStubSupport.noContent());

        run(api -> api.reRunJobForWorkflowRun("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/jobs/3000000000/rerun");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/actions/jobs/3000000000/rerun");
    }

    @Test
    void reRunJobForWorkflowRunWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/actions/jobs/3000000000/rerun", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsWorkflowRunsApi> request =
                api -> api.reRunJobForWorkflowRun("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/jobs/3000000000/rerun");
    }

    @Test
    void listWorkflowRunsForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/runs",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubWorkflowRuns.class, "workflow-runs.json"))
                        .header("Link", "<" + base + "/repos/owner/repo/actions/runs?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubWorkflowRuns.class, "workflow-runs.json")));

        final List<GitHubWorkflowRun> items =
                call(api -> api.listWorkflowRunsForRepo("owner", "repo").all());

        final List<GitHubWorkflowRun> once =
                ActionsCatalogFixtures.workflowRuns().workflowRuns();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runs", 2);
    }

    @Test
    void getWorkflowRun_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/runs/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubWorkflowRun.class, "workflow-run.json")));

        final Optional<GitHubWorkflowRun> result = call(api -> api.getWorkflowRun("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.workflowRun());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runs/3000000000");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/actions/runs/3000000000", "exclude_pull_requests");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/runs/3000000000");
    }

    @Test
    void getWorkflowRun_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/actions/runs/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubWorkflowRun> result = call(api -> api.getWorkflowRun("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runs/3000000000");
    }

    @Test
    void deleteWorkflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/runs/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteWorkflowRun("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/runs/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/actions/runs/3000000000");
    }

    @Test
    void deleteWorkflowRun_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/runs/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsWorkflowRunsApi> request =
                api -> api.deleteWorkflowRun("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/runs/3000000000");
    }

    @Test
    void getReviewsForRun_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/runs/3000000000/approvals",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubEnvironmentApprovals.class, "environment-approvals.json") + "]"));

        final List<GitHubEnvironmentApprovals> result =
                call(api -> api.getReviewsForRun("owner", "repo", 3_000_000_000L));

        assertThat(result).containsExactly(ActionsCatalogFixtures.environmentApprovals());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runs/3000000000/approvals");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/runs/3000000000/approvals");
    }

    @Test
    void approveWorkflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/actions/runs/3000000000/approve", GitHubApiStubSupport.noContent());

        run(api -> api.approveWorkflowRun("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runs/3000000000/approve");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/actions/runs/3000000000/approve");
    }

    @Test
    void approveWorkflowRun_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/actions/runs/3000000000/approve", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsWorkflowRunsApi> request =
                api -> api.approveWorkflowRun("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runs/3000000000/approve");
    }

    @Test
    void getWorkflowRunAttempt_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/runs/3000000000/attempts/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubWorkflowRun.class, "workflow-run.json")));

        final Optional<GitHubWorkflowRun> result =
                call(api -> api.getWorkflowRunAttempt("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.workflowRun());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runs/3000000000/attempts/3000000000");
        HTTP.verifyNoQueryParam(
                GET, "/repos/owner/repo/actions/runs/3000000000/attempts/3000000000", "exclude_pull_requests");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/runs/3000000000/attempts/3000000000");
    }

    @Test
    void getWorkflowRunAttempt_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET, "/repos/owner/repo/actions/runs/3000000000/attempts/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubWorkflowRun> result =
                call(api -> api.getWorkflowRunAttempt("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runs/3000000000/attempts/3000000000");
    }

    @Test
    void downloadWorkflowRunAttemptLogs_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect(
                "/repos/owner/repo/actions/runs/3000000000/attempts/3000000000/logs",
                "https://github.example.test/files/1",
                302);

        final URI location =
                call(api -> api.downloadWorkflowRunAttemptLogs("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(location).hasToString("https://github.example.test/files/1");
    }

    @Test
    void downloadWorkflowRunAttemptLogs_shouldWriteTheBytes_whenTheRedirectLeadsToAFile() throws Exception {
        HTTP.stubRedirect(
                "/repos/owner/repo/actions/runs/3000000000/attempts/3000000000/logs",
                HTTP.uri("/redirected.bin").toString(),
                302);
        HTTP.stub(GET, "/redirected.bin", StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.downloadWorkflowRunAttemptLogs("owner", "repo", 3_000_000_000L, 3_000_000_000L, out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/redirected.bin");
        HTTP.verifyHeader(GET, "/redirected.bin", "Accept", "*/*");
    }

    @Test
    void cancelWorkflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/actions/runs/3000000000/cancel", GitHubApiStubSupport.noContent());

        run(api -> api.cancelWorkflowRun("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runs/3000000000/cancel");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/actions/runs/3000000000/cancel");
    }

    @Test
    void cancelWorkflowRun_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/actions/runs/3000000000/cancel", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsWorkflowRunsApi> request =
                api -> api.cancelWorkflowRun("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runs/3000000000/cancel");
    }

    @Test
    void reviewCustomGatesForRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/actions/runs/3000000000/deployment_protection_rule",
                GitHubApiStubSupport.noContent());

        run(api -> api.reviewCustomGatesForRun(
                "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.reviewCustomGatesForRunPayload()));

        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runs/3000000000/deployment_protection_rule");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/actions/runs/3000000000/deployment_protection_rule",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.reviewCustomGatesForRunPayload()));
        HTTP.verifyHeader(
                POST,
                "/repos/owner/repo/actions/runs/3000000000/deployment_protection_rule",
                "Content-Type",
                "application/json");
    }

    @Test
    void reviewCustomGatesForRun_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/repos/owner/repo/actions/runs/3000000000/deployment_protection_rule",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsWorkflowRunsApi> request = api -> api.reviewCustomGatesForRun(
                "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.reviewCustomGatesForRunPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runs/3000000000/deployment_protection_rule");
    }

    @Test
    void forceCancelWorkflowRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/actions/runs/3000000000/force-cancel", GitHubApiStubSupport.noContent());

        run(api -> api.forceCancelWorkflowRun("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runs/3000000000/force-cancel");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/actions/runs/3000000000/force-cancel");
    }

    @Test
    void forceCancelWorkflowRun_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/actions/runs/3000000000/force-cancel", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsWorkflowRunsApi> request =
                api -> api.forceCancelWorkflowRun("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runs/3000000000/force-cancel");
    }

    @Test
    void downloadWorkflowRunLogs_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect("/repos/owner/repo/actions/runs/3000000000/logs", "https://github.example.test/files/1", 302);

        final URI location = call(api -> api.downloadWorkflowRunLogs("owner", "repo", 3_000_000_000L));

        assertThat(location).hasToString("https://github.example.test/files/1");
    }

    @Test
    void downloadWorkflowRunLogs_shouldWriteTheBytes_whenTheRedirectLeadsToAFile() throws Exception {
        HTTP.stubRedirect(
                "/repos/owner/repo/actions/runs/3000000000/logs",
                HTTP.uri("/redirected.bin").toString(),
                302);
        HTTP.stub(GET, "/redirected.bin", StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.downloadWorkflowRunLogs("owner", "repo", 3_000_000_000L, out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/redirected.bin");
        HTTP.verifyHeader(GET, "/redirected.bin", "Accept", "*/*");
    }

    @Test
    void deleteWorkflowRunLogs_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/runs/3000000000/logs", GitHubApiStubSupport.noContent());

        run(api -> api.deleteWorkflowRunLogs("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/runs/3000000000/logs");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/actions/runs/3000000000/logs");
    }

    @Test
    void deleteWorkflowRunLogs_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/actions/runs/3000000000/logs", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsWorkflowRunsApi> request =
                api -> api.deleteWorkflowRunLogs("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/actions/runs/3000000000/logs");
    }

    @Test
    void getPendingDeploymentsForRun_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/runs/3000000000/pending_deployments",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubPendingDeployment.class, "pending-deployment.json") + "]"));

        final List<GitHubPendingDeployment> result =
                call(api -> api.getPendingDeploymentsForRun("owner", "repo", 3_000_000_000L));

        assertThat(result).containsExactly(ActionsCatalogFixtures.pendingDeployment());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runs/3000000000/pending_deployments");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/runs/3000000000/pending_deployments");
    }

    @Test
    void reviewPendingDeploymentsForRun_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/actions/runs/3000000000/pending_deployments",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubDeployment.class, "deployment.json") + "]"));

        final List<GitHubDeployment> result = call(api -> api.reviewPendingDeploymentsForRun(
                "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.reviewPendingDeploymentsForRunPayload()));

        assertThat(result).containsExactly(CommonCatalogFixtures.deployment());
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runs/3000000000/pending_deployments");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/actions/runs/3000000000/pending_deployments",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.reviewPendingDeploymentsForRunPayload()));
        HTTP.verifyHeader(
                POST,
                "/repos/owner/repo/actions/runs/3000000000/pending_deployments",
                "Content-Type",
                "application/json");
    }

    @Test
    void reRunWorkflow_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/actions/runs/3000000000/rerun", GitHubApiStubSupport.noContent());

        run(api -> api.reRunWorkflow("owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.reRunWorkflowPayload()));

        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runs/3000000000/rerun");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/actions/runs/3000000000/rerun",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.reRunWorkflowPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/actions/runs/3000000000/rerun", "Content-Type", "application/json");
    }

    @Test
    void reRunWorkflow_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/actions/runs/3000000000/rerun", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsWorkflowRunsApi> request = api ->
                api.reRunWorkflow("owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.reRunWorkflowPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runs/3000000000/rerun");
    }

    @Test
    void reRunWorkflowWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/actions/runs/3000000000/rerun", GitHubApiStubSupport.noContent());

        run(api -> api.reRunWorkflow("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runs/3000000000/rerun");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/actions/runs/3000000000/rerun");
    }

    @Test
    void reRunWorkflowWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/actions/runs/3000000000/rerun", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsWorkflowRunsApi> request =
                api -> api.reRunWorkflow("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runs/3000000000/rerun");
    }

    @Test
    void reRunWorkflowFailedJobs_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST, "/repos/owner/repo/actions/runs/3000000000/rerun-failed-jobs", GitHubApiStubSupport.noContent());

        run(api -> api.reRunWorkflowFailedJobs(
                "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.reRunWorkflowFailedJobsPayload()));

        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runs/3000000000/rerun-failed-jobs");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/actions/runs/3000000000/rerun-failed-jobs",
                GitHubApiStubSupport.json(ActionsCatalogFixtures.reRunWorkflowFailedJobsPayload()));
        HTTP.verifyHeader(
                POST,
                "/repos/owner/repo/actions/runs/3000000000/rerun-failed-jobs",
                "Content-Type",
                "application/json");
    }

    @Test
    void reRunWorkflowFailedJobs_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/actions/runs/3000000000/rerun-failed-jobs", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsWorkflowRunsApi> request = api -> api.reRunWorkflowFailedJobs(
                "owner", "repo", 3_000_000_000L, ActionsCatalogFixtures.reRunWorkflowFailedJobsPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runs/3000000000/rerun-failed-jobs");
    }

    @Test
    void reRunWorkflowFailedJobsWithoutBody_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                POST, "/repos/owner/repo/actions/runs/3000000000/rerun-failed-jobs", GitHubApiStubSupport.noContent());

        run(api -> api.reRunWorkflowFailedJobs("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runs/3000000000/rerun-failed-jobs");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/actions/runs/3000000000/rerun-failed-jobs");
    }

    @Test
    void reRunWorkflowFailedJobsWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/actions/runs/3000000000/rerun-failed-jobs", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubActionsWorkflowRunsApi> request =
                api -> api.reRunWorkflowFailedJobs("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/actions/runs/3000000000/rerun-failed-jobs");
    }

    @Test
    void getWorkflowRunUsage_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/runs/3000000000/timing",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubWorkflowRunUsage.class, "workflow-run-usage.json")));

        final Optional<GitHubWorkflowRunUsage> result =
                call(api -> api.getWorkflowRunUsage("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.workflowRunUsage());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runs/3000000000/timing");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/runs/3000000000/timing");
    }

    @Test
    void getWorkflowRunUsage_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/actions/runs/3000000000/timing", GitHubApiStubSupport.notFound());

        final Optional<GitHubWorkflowRunUsage> result =
                call(api -> api.getWorkflowRunUsage("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runs/3000000000/timing");
    }

    @Test
    void listWorkflowRuns_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/workflows/workflow_id/runs",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubWorkflowRuns.class, "workflow-runs.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/actions/workflows/workflow_id/runs?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubWorkflowRuns.class, "workflow-runs.json")));

        final List<GitHubWorkflowRun> items =
                call(api -> api.listWorkflowRuns("owner", "repo", "workflow_id").all());

        final List<GitHubWorkflowRun> once =
                ActionsCatalogFixtures.workflowRuns().workflowRuns();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/workflows/workflow_id/runs", 2);
    }
}
