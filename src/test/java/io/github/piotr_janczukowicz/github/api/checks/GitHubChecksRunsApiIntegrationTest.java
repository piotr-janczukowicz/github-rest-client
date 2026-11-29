package io.github.piotr_janczukowicz.github.api.checks;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
class GitHubChecksRunsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubChecksRunsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubChecksRunsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubChecksRunsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubChecksRunsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/check-runs",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCheckRun.class, "check-run.json")));

        final GitHubCheckRun result =
                call(api -> api.create("owner", "repo", ChecksCatalogFixtures.createCheckRunPayload()));

        assertThat(result).isEqualTo(ChecksCatalogFixtures.checkRun());
        HTTP.verifyRequested(POST, "/repos/owner/repo/check-runs");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/check-runs",
                GitHubApiStubSupport.json(ChecksCatalogFixtures.createCheckRunPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/check-runs", "Content-Type", "application/json");
    }

    @Test
    void create_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/check-runs", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubChecksRunsApi, Object> request =
                api -> api.create("owner", "repo", ChecksCatalogFixtures.createCheckRunPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/check-runs");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/check-runs/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCheckRun.class, "check-run.json")));

        final Optional<GitHubCheckRun> result = call(api -> api.get("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(ChecksCatalogFixtures.checkRun());
        HTTP.verifyRequested(GET, "/repos/owner/repo/check-runs/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/check-runs/3000000000");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/check-runs/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubCheckRun> result = call(api -> api.get("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/check-runs/3000000000");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/check-runs/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCheckRun.class, "check-run.json")));

        final GitHubCheckRun result =
                call(api -> api.update("owner", "repo", 3_000_000_000L, ChecksCatalogFixtures.updateCheckRunPayload()));

        assertThat(result).isEqualTo(ChecksCatalogFixtures.checkRun());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/check-runs/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/check-runs/3000000000",
                GitHubApiStubSupport.json(ChecksCatalogFixtures.updateCheckRunPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/check-runs/3000000000", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/check-runs/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubChecksRunsApi, Object> request =
                api -> api.update("owner", "repo", 3_000_000_000L, ChecksCatalogFixtures.updateCheckRunPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/check-runs/3000000000");
    }

    @Test
    void listAnnotations_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/check-runs/3000000000/annotations",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubCheckAnnotation.class, "check-annotation.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/check-runs/3000000000/annotations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubCheckAnnotation.class, "check-annotation.json") + "]"));

        final List<GitHubCheckAnnotation> items =
                call(api -> api.listAnnotations("owner", "repo", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(ChecksCatalogFixtures.checkAnnotation(), ChecksCatalogFixtures.checkAnnotation());
        HTTP.verifyRequested(GET, "/repos/owner/repo/check-runs/3000000000/annotations", 2);
    }

    @Test
    void rerequestRun_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/repos/owner/repo/check-runs/3000000000/rerequest", GitHubApiStubSupport.noContent());

        run(api -> api.rerequestRun("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(POST, "/repos/owner/repo/check-runs/3000000000/rerequest");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/check-runs/3000000000/rerequest");
    }

    @Test
    void rerequestRun_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/check-runs/3000000000/rerequest", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubChecksRunsApi> request = api -> api.rerequestRun("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/check-runs/3000000000/rerequest");
    }

    @Test
    void listForSuite_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/check-suites/3000000000/check-runs",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCheckRunsPage.class, "check-runs-page.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/check-suites/3000000000/check-runs?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCheckRunsPage.class, "check-runs-page.json")));

        final List<GitHubCheckRun> items =
                call(api -> api.listForSuite("owner", "repo", 3_000_000_000L).all());

        final List<GitHubCheckRun> once = ChecksCatalogFixtures.checkRunsPage().checkRuns();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/check-suites/3000000000/check-runs", 2);
    }

    @Test
    void listForRef_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/commits/ref/check-runs",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCheckRunsPage.class, "check-runs-page.json"))
                        .header("Link", "<" + base + "/repos/owner/repo/commits/ref/check-runs?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCheckRunsPage.class, "check-runs-page.json")));

        final List<GitHubCheckRun> items =
                call(api -> api.listForRef("owner", "repo", "ref").all());

        final List<GitHubCheckRun> once = ChecksCatalogFixtures.checkRunsPage().checkRuns();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/commits/ref/check-runs", 2);
    }
}
