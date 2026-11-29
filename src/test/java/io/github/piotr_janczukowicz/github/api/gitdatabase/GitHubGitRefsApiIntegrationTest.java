package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubGitRefsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubGitRefsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubGitRefsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubGitRefsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubGitRefsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listMatchingRefs_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/git/matching-refs/ref",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubGitRef.class, "git-ref.json") + "]"));

        final List<GitHubGitRef> result = call(api -> api.listMatchingRefs("owner", "repo", "ref"));

        assertThat(result).containsExactly(GitDatabaseCatalogFixtures.gitRef());
        HTTP.verifyRequested(GET, "/repos/owner/repo/git/matching-refs/ref");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/git/matching-refs/ref");
    }

    @Test
    void getRef_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/git/ref/ref",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGitRef.class, "git-ref.json")));

        final Optional<GitHubGitRef> result = call(api -> api.getRef("owner", "repo", "ref"));

        assertThat(result).contains(GitDatabaseCatalogFixtures.gitRef());
        HTTP.verifyRequested(GET, "/repos/owner/repo/git/ref/ref");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/git/ref/ref");
    }

    @Test
    void getRef_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/git/ref/ref", GitHubApiStubSupport.notFound());

        final Optional<GitHubGitRef> result = call(api -> api.getRef("owner", "repo", "ref"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/git/ref/ref");
    }

    @Test
    void createRef_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/git/refs",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGitRef.class, "git-ref.json")));

        final GitHubGitRef result =
                call(api -> api.createRef("owner", "repo", GitDatabaseCatalogFixtures.createRefPayload()));

        assertThat(result).isEqualTo(GitDatabaseCatalogFixtures.gitRef());
        HTTP.verifyRequested(POST, "/repos/owner/repo/git/refs");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/git/refs",
                GitHubApiStubSupport.json(GitDatabaseCatalogFixtures.createRefPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/git/refs", "Content-Type", "application/json");
    }

    @Test
    void createRef_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/git/refs", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubGitRefsApi, Object> request =
                api -> api.createRef("owner", "repo", GitDatabaseCatalogFixtures.createRefPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/git/refs");
    }

    @Test
    void updateRef_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/git/refs/ref",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGitRef.class, "git-ref.json")));

        final GitHubGitRef result =
                call(api -> api.updateRef("owner", "repo", "ref", GitDatabaseCatalogFixtures.updateRefPayload()));

        assertThat(result).isEqualTo(GitDatabaseCatalogFixtures.gitRef());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/git/refs/ref");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/git/refs/ref",
                GitHubApiStubSupport.json(GitDatabaseCatalogFixtures.updateRefPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/git/refs/ref", "Content-Type", "application/json");
    }

    @Test
    void updateRef_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/git/refs/ref", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubGitRefsApi, Object> request =
                api -> api.updateRef("owner", "repo", "ref", GitDatabaseCatalogFixtures.updateRefPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/git/refs/ref");
    }

    @Test
    void deleteRef_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/git/refs/ref", GitHubApiStubSupport.noContent());

        run(api -> api.deleteRef("owner", "repo", "ref"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/git/refs/ref");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/git/refs/ref");
    }

    @Test
    void deleteRef_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/git/refs/ref", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubGitRefsApi> request = api -> api.deleteRef("owner", "repo", "ref");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/git/refs/ref");
    }
}
