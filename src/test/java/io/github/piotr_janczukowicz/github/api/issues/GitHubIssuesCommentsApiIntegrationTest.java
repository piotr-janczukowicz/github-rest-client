package io.github.piotr_janczukowicz.github.api.issues;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubIssueComment;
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
class GitHubIssuesCommentsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubIssuesCommentsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubIssuesCommentsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubIssuesCommentsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubIssuesCommentsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listCommentsForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/comments",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubIssueComment.class, "issue-comment.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/issues/comments?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubIssueComment.class, "issue-comment.json") + "]"));

        final List<GitHubIssueComment> items =
                call(api -> api.listCommentsForRepo("owner", "repo").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.issueComment(), CommonCatalogFixtures.issueComment());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/comments", 2);
    }

    @Test
    void getComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/comments/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssueComment.class, "issue-comment.json")));

        final Optional<GitHubIssueComment> result = call(api -> api.getComment("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.issueComment());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/comments/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/issues/comments/3000000000");
    }

    @Test
    void getComment_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/issues/comments/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubIssueComment> result = call(api -> api.getComment("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/comments/3000000000");
    }

    @Test
    void updateComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/issues/comments/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssueComment.class, "issue-comment.json")));

        final GitHubIssueComment result = call(api ->
                api.updateComment("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.updateCommentPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issueComment());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/issues/comments/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/issues/comments/3000000000",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.updateCommentPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/issues/comments/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/issues/comments/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesCommentsApi, Object> request =
                api -> api.updateComment("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.updateCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/issues/comments/3000000000");
    }

    @Test
    void deleteComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/issues/comments/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteComment("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/comments/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/issues/comments/3000000000");
    }

    @Test
    void deleteComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/issues/comments/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubIssuesCommentsApi> request = api -> api.deleteComment("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/comments/3000000000");
    }

    @Test
    void pinComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/issues/comments/3000000000/pin",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssueComment.class, "issue-comment.json")));

        final GitHubIssueComment result = call(api -> api.pinComment("owner", "repo", 3_000_000_000L));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issueComment());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/issues/comments/3000000000/pin");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/issues/comments/3000000000/pin");
    }

    @Test
    void pinComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/issues/comments/3000000000/pin", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesCommentsApi, Object> request =
                api -> api.pinComment("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/issues/comments/3000000000/pin");
    }

    @Test
    void unpinComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/issues/comments/3000000000/pin", GitHubApiStubSupport.noContent());

        run(api -> api.unpinComment("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/comments/3000000000/pin");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/issues/comments/3000000000/pin");
    }

    @Test
    void unpinComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/issues/comments/3000000000/pin", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubIssuesCommentsApi> request = api -> api.unpinComment("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/comments/3000000000/pin");
    }

    @Test
    void listComments_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/3000000000/comments",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubIssueComment.class, "issue-comment.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/issues/3000000000/comments?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubIssueComment.class, "issue-comment.json") + "]"));

        final List<GitHubIssueComment> items =
                call(api -> api.listComments("owner", "repo", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.issueComment(), CommonCatalogFixtures.issueComment());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/3000000000/comments", 2);
    }

    @Test
    void createComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/issues/3000000000/comments",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubIssueComment.class, "issue-comment.json")));

        final GitHubIssueComment result = call(api ->
                api.createComment("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.createCommentPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.issueComment());
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/comments");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/issues/3000000000/comments",
                GitHubApiStubSupport.json(IssuesCatalogFixtures.createCommentPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/issues/3000000000/comments", "Content-Type", "application/json");
    }

    @Test
    void createComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/issues/3000000000/comments", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubIssuesCommentsApi, Object> request =
                api -> api.createComment("owner", "repo", 3_000_000_000L, IssuesCatalogFixtures.createCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/comments");
    }
}
