package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubRepositoriesAutolinksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubRepositoriesAutolinksApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubRepositoriesAutolinksApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubRepositoriesAutolinksApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubRepositoriesAutolinksApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listAutolinks_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/autolinks",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubAutolink.class, "autolink.json") + "]"));

        final List<GitHubAutolink> result = call(api -> api.listAutolinks("owner", "repo"));

        assertThat(result).containsExactly(RepositoriesCatalogFixtures.autolink());
        HTTP.verifyRequested(GET, "/repos/owner/repo/autolinks");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/autolinks");
    }

    @Test
    void createAutolink_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/autolinks",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAutolink.class, "autolink.json")));

        final GitHubAutolink result =
                call(api -> api.createAutolink("owner", "repo", RepositoriesCatalogFixtures.createAutolinkPayload()));

        assertThat(result).isEqualTo(RepositoriesCatalogFixtures.autolink());
        HTTP.verifyRequested(POST, "/repos/owner/repo/autolinks");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/autolinks",
                GitHubApiStubSupport.json(RepositoriesCatalogFixtures.createAutolinkPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/autolinks", "Content-Type", "application/json");
    }

    @Test
    void createAutolink_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/autolinks", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoriesAutolinksApi, Object> request =
                api -> api.createAutolink("owner", "repo", RepositoriesCatalogFixtures.createAutolinkPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/autolinks");
    }

    @Test
    void getAutolink_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/autolinks/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubAutolink.class, "autolink.json")));

        final Optional<GitHubAutolink> result = call(api -> api.getAutolink("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(RepositoriesCatalogFixtures.autolink());
        HTTP.verifyRequested(GET, "/repos/owner/repo/autolinks/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/autolinks/3000000000");
    }

    @Test
    void getAutolink_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/autolinks/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubAutolink> result = call(api -> api.getAutolink("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/autolinks/3000000000");
    }

    @Test
    void deleteAutolink_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/autolinks/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteAutolink("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/autolinks/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/autolinks/3000000000");
    }

    @Test
    void deleteAutolink_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/autolinks/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubRepositoriesAutolinksApi> request =
                api -> api.deleteAutolink("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/autolinks/3000000000");
    }
}
