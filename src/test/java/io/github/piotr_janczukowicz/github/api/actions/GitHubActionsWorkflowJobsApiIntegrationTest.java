package io.github.piotr_janczukowicz.github.api.actions;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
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
class GitHubActionsWorkflowJobsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActionsWorkflowJobsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActionsWorkflowJobsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubActionsWorkflowJobsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubActionsWorkflowJobsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getJobForWorkflowRun_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/jobs/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubJob.class, "job.json")));

        final Optional<GitHubJob> result = call(api -> api.getJobForWorkflowRun("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(ActionsCatalogFixtures.job());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/jobs/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/actions/jobs/3000000000");
    }

    @Test
    void getJobForWorkflowRun_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/actions/jobs/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubJob> result = call(api -> api.getJobForWorkflowRun("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/jobs/3000000000");
    }

    @Test
    void downloadJobLogsForWorkflowRun_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect("/repos/owner/repo/actions/jobs/3000000000/logs", "https://github.example.test/files/1", 302);

        final URI location = call(api -> api.downloadJobLogsForWorkflowRun("owner", "repo", 3_000_000_000L));

        assertThat(location).hasToString("https://github.example.test/files/1");
    }

    @Test
    void downloadJobLogsForWorkflowRun_shouldWriteTheBytes_whenTheRedirectLeadsToAFile() throws Exception {
        HTTP.stubRedirect(
                "/repos/owner/repo/actions/jobs/3000000000/logs",
                HTTP.uri("/redirected.bin").toString(),
                302);
        HTTP.stub(GET, "/redirected.bin", StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.downloadJobLogsForWorkflowRun("owner", "repo", 3_000_000_000L, out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/redirected.bin");
        HTTP.verifyHeader(GET, "/redirected.bin", "Accept", "*/*");
    }

    @Test
    void downloadStepLogsForWorkflowRunJob_shouldReturnTheLocation_whenResponseIsARedirect() throws Exception {
        HTTP.stubRedirect(
                "/repos/owner/repo/actions/jobs/3000000000/steps/3000000000/logs",
                "https://github.example.test/files/1",
                302);

        final URI location =
                call(api -> api.downloadStepLogsForWorkflowRunJob("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(location).hasToString("https://github.example.test/files/1");
    }

    @Test
    void downloadStepLogsForWorkflowRunJob_shouldWriteTheBytes_whenTheRedirectLeadsToAFile() throws Exception {
        HTTP.stubRedirect(
                "/repos/owner/repo/actions/jobs/3000000000/steps/3000000000/logs",
                HTTP.uri("/redirected.bin").toString(),
                302);
        HTTP.stub(GET, "/redirected.bin", StubHttpServer.status(200).body(new byte[] {1, 2, 3}));
        final ByteArrayOutputStream out = new ByteArrayOutputStream();

        run(api -> api.downloadStepLogsForWorkflowRunJob("owner", "repo", 3_000_000_000L, 3_000_000_000L, out));

        assertThat(out.toByteArray()).containsExactly(1, 2, 3);
        HTTP.verifyRequested(GET, "/redirected.bin");
        HTTP.verifyHeader(GET, "/redirected.bin", "Accept", "*/*");
    }

    @Test
    void listJobsForWorkflowRunAttempt_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/runs/3000000000/attempts/3000000000/jobs",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubJobs.class, "jobs.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/actions/runs/3000000000/attempts/3000000000/jobs?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubJobs.class, "jobs.json")));

        final List<GitHubJob> items =
                call(api -> api.listJobsForWorkflowRunAttempt("owner", "repo", 3_000_000_000L, 3_000_000_000L)
                        .all());

        final List<GitHubJob> once = ActionsCatalogFixtures.jobs().jobs();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runs/3000000000/attempts/3000000000/jobs", 2);
    }

    @Test
    void listJobsForWorkflowRun_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/actions/runs/3000000000/jobs",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubJobs.class, "jobs.json"))
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/actions/runs/3000000000/jobs?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubJobs.class, "jobs.json")));

        final List<GitHubJob> items = call(api ->
                api.listJobsForWorkflowRun("owner", "repo", 3_000_000_000L).all());

        final List<GitHubJob> once = ActionsCatalogFixtures.jobs().jobs();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/actions/runs/3000000000/jobs", 2);
    }
}
