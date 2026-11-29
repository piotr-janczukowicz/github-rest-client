package io.github.piotr_janczukowicz.github.api.commits;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubCommitComment;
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
class GitHubCommitsCommentsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCommitsCommentsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCommitsCommentsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubCommitsCommentsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCommitsCommentsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listCommitCommentsForRepo_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/comments",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubCommitComment.class, "commit-comment.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/comments?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubCommitComment.class, "commit-comment.json") + "]"));

        final List<GitHubCommitComment> items =
                call(api -> api.listCommitCommentsForRepo("owner", "repo").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.commitComment(), CommonCatalogFixtures.commitComment());
        HTTP.verifyRequested(GET, "/repos/owner/repo/comments", 2);
    }

    @Test
    void getCommitComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/comments/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCommitComment.class, "commit-comment.json")));

        final Optional<GitHubCommitComment> result = call(api -> api.getCommitComment("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.commitComment());
        HTTP.verifyRequested(GET, "/repos/owner/repo/comments/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/comments/3000000000");
    }

    @Test
    void getCommitComment_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/comments/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubCommitComment> result = call(api -> api.getCommitComment("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/comments/3000000000");
    }

    @Test
    void updateCommitComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/repos/owner/repo/comments/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCommitComment.class, "commit-comment.json")));

        final GitHubCommitComment result = call(api -> api.updateCommitComment(
                "owner", "repo", 3_000_000_000L, CommitsCatalogFixtures.updateCommitCommentPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.commitComment());
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/comments/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/repos/owner/repo/comments/3000000000",
                GitHubApiStubSupport.json(CommitsCatalogFixtures.updateCommitCommentPayload()));
        HTTP.verifyHeader(PATCH, "/repos/owner/repo/comments/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateCommitComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/repos/owner/repo/comments/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCommitsCommentsApi, Object> request = api -> api.updateCommitComment(
                "owner", "repo", 3_000_000_000L, CommitsCatalogFixtures.updateCommitCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/repos/owner/repo/comments/3000000000");
    }

    @Test
    void deleteCommitComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/comments/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteCommitComment("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/comments/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/comments/3000000000");
    }

    @Test
    void deleteCommitComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/comments/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCommitsCommentsApi> request =
                api -> api.deleteCommitComment("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/comments/3000000000");
    }

    @Test
    void listCommentsForCommit_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/commits/commit_sha/comments",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubCommitComment.class, "commit-comment.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/commits/commit_sha/comments?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubCommitComment.class, "commit-comment.json") + "]"));

        final List<GitHubCommitComment> items = call(
                api -> api.listCommentsForCommit("owner", "repo", "commit_sha").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.commitComment(), CommonCatalogFixtures.commitComment());
        HTTP.verifyRequested(GET, "/repos/owner/repo/commits/commit_sha/comments", 2);
    }

    @Test
    void createCommitComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/commits/commit_sha/comments",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCommitComment.class, "commit-comment.json")));

        final GitHubCommitComment result = call(api -> api.createCommitComment(
                "owner", "repo", "commit_sha", CommitsCatalogFixtures.createCommitCommentPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.commitComment());
        HTTP.verifyRequested(POST, "/repos/owner/repo/commits/commit_sha/comments");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/commits/commit_sha/comments",
                GitHubApiStubSupport.json(CommitsCatalogFixtures.createCommitCommentPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/commits/commit_sha/comments", "Content-Type", "application/json");
    }

    @Test
    void createCommitComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/commits/commit_sha/comments", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCommitsCommentsApi, Object> request = api -> api.createCommitComment(
                "owner", "repo", "commit_sha", CommitsCatalogFixtures.createCommitCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/commits/commit_sha/comments");
    }
}
