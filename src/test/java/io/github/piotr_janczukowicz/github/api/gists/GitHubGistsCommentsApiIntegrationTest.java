package io.github.piotr_janczukowicz.github.api.gists;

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
class GitHubGistsCommentsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubGistsCommentsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubGistsCommentsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubGistsCommentsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubGistsCommentsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listComments_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/gists/gist_id/comments",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubGistComment.class, "gist-comment.json") + "]")
                        .header("Link", "<" + base + "/gists/gist_id/comments?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubGistComment.class, "gist-comment.json") + "]"));

        final List<GitHubGistComment> items =
                call(api -> api.listComments("gist_id").all());

        assertThat(items).containsExactly(GistsCatalogFixtures.gistComment(), GistsCatalogFixtures.gistComment());
        HTTP.verifyRequested(GET, "/gists/gist_id/comments", 2);
    }

    @Test
    void createComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/gists/gist_id/comments",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGistComment.class, "gist-comment.json")));

        final GitHubGistComment result =
                call(api -> api.createComment("gist_id", GistsCatalogFixtures.createCommentPayload()));

        assertThat(result).isEqualTo(GistsCatalogFixtures.gistComment());
        HTTP.verifyRequested(POST, "/gists/gist_id/comments");
        HTTP.verifyBody(
                POST,
                "/gists/gist_id/comments",
                GitHubApiStubSupport.json(GistsCatalogFixtures.createCommentPayload()));
        HTTP.verifyHeader(POST, "/gists/gist_id/comments", "Content-Type", "application/json");
    }

    @Test
    void createComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/gists/gist_id/comments", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubGistsCommentsApi, Object> request =
                api -> api.createComment("gist_id", GistsCatalogFixtures.createCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/gists/gist_id/comments");
    }

    @Test
    void getComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/gists/gist_id/comments/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGistComment.class, "gist-comment.json")));

        final Optional<GitHubGistComment> result = call(api -> api.getComment("gist_id", 3_000_000_000L));

        assertThat(result).contains(GistsCatalogFixtures.gistComment());
        HTTP.verifyRequested(GET, "/gists/gist_id/comments/3000000000");
        HTTP.verifyAbsentBody(GET, "/gists/gist_id/comments/3000000000");
    }

    @Test
    void getComment_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/gists/gist_id/comments/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubGistComment> result = call(api -> api.getComment("gist_id", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/gists/gist_id/comments/3000000000");
    }

    @Test
    void updateComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/gists/gist_id/comments/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGistComment.class, "gist-comment.json")));

        final GitHubGistComment result =
                call(api -> api.updateComment("gist_id", 3_000_000_000L, GistsCatalogFixtures.updateCommentPayload()));

        assertThat(result).isEqualTo(GistsCatalogFixtures.gistComment());
        HTTP.verifyRequested(PATCH, "/gists/gist_id/comments/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/gists/gist_id/comments/3000000000",
                GitHubApiStubSupport.json(GistsCatalogFixtures.updateCommentPayload()));
        HTTP.verifyHeader(PATCH, "/gists/gist_id/comments/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/gists/gist_id/comments/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubGistsCommentsApi, Object> request =
                api -> api.updateComment("gist_id", 3_000_000_000L, GistsCatalogFixtures.updateCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/gists/gist_id/comments/3000000000");
    }

    @Test
    void deleteComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/gists/gist_id/comments/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteComment("gist_id", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/gists/gist_id/comments/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/gists/gist_id/comments/3000000000");
    }

    @Test
    void deleteComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/gists/gist_id/comments/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubGistsCommentsApi> request = api -> api.deleteComment("gist_id", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/gists/gist_id/comments/3000000000");
    }
}
