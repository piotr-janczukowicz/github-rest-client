package io.github.piotr_janczukowicz.github.api.reactions;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubReactionsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubReactionsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubReactionsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubReactionsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubReactionsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listForCommitComment_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/comments/3000000000/reactions",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/comments/3000000000/reactions?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final List<GitHubReaction> items = call(
                api -> api.listForCommitComment("owner", "repo", 3_000_000_000L).all());

        assertThat(items).containsExactly(ReactionsCatalogFixtures.reaction(), ReactionsCatalogFixtures.reaction());
        HTTP.verifyRequested(GET, "/repos/owner/repo/comments/3000000000/reactions", 2);
    }

    @Test
    void createForCommitComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/comments/3000000000/reactions",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubReaction.class, "reaction.json")));

        final GitHubReaction result = call(api -> api.createForCommitComment(
                "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForCommitCommentPayload()));

        assertThat(result).isEqualTo(ReactionsCatalogFixtures.reaction());
        HTTP.verifyRequested(POST, "/repos/owner/repo/comments/3000000000/reactions");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/comments/3000000000/reactions",
                GitHubApiStubSupport.json(ReactionsCatalogFixtures.createForCommitCommentPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/comments/3000000000/reactions", "Content-Type", "application/json");
    }

    @Test
    void createForCommitComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/comments/3000000000/reactions", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubReactionsApi, Object> request = api -> api.createForCommitComment(
                "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForCommitCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/comments/3000000000/reactions");
    }

    @Test
    void deleteForCommitComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE, "/repos/owner/repo/comments/3000000000/reactions/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteForCommitComment("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/comments/3000000000/reactions/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/comments/3000000000/reactions/3000000000");
    }

    @Test
    void deleteForCommitComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE, "/repos/owner/repo/comments/3000000000/reactions/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubReactionsApi> request =
                api -> api.deleteForCommitComment("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/comments/3000000000/reactions/3000000000");
    }

    @Test
    void listForIssueComment_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/comments/3000000000/reactions",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/issues/comments/3000000000/reactions?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final List<GitHubReaction> items = call(
                api -> api.listForIssueComment("owner", "repo", 3_000_000_000L).all());

        assertThat(items).containsExactly(ReactionsCatalogFixtures.reaction(), ReactionsCatalogFixtures.reaction());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/comments/3000000000/reactions", 2);
    }

    @Test
    void createForIssueComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/issues/comments/3000000000/reactions",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubReaction.class, "reaction.json")));

        final GitHubReaction result = call(api -> api.createForIssueComment(
                "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForCommitCommentPayload()));

        assertThat(result).isEqualTo(ReactionsCatalogFixtures.reaction());
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/comments/3000000000/reactions");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/issues/comments/3000000000/reactions",
                GitHubApiStubSupport.json(ReactionsCatalogFixtures.createForCommitCommentPayload()));
        HTTP.verifyHeader(
                POST, "/repos/owner/repo/issues/comments/3000000000/reactions", "Content-Type", "application/json");
    }

    @Test
    void createForIssueComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/issues/comments/3000000000/reactions", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubReactionsApi, Object> request = api -> api.createForIssueComment(
                "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForCommitCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/comments/3000000000/reactions");
    }

    @Test
    void deleteForIssueComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/issues/comments/3000000000/reactions/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.deleteForIssueComment("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/comments/3000000000/reactions/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/issues/comments/3000000000/reactions/3000000000");
    }

    @Test
    void deleteForIssueComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/issues/comments/3000000000/reactions/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubReactionsApi> request =
                api -> api.deleteForIssueComment("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/comments/3000000000/reactions/3000000000");
    }

    @Test
    void listForIssue_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/issues/3000000000/reactions",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/issues/3000000000/reactions?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final List<GitHubReaction> items =
                call(api -> api.listForIssue("owner", "repo", 3_000_000_000L).all());

        assertThat(items).containsExactly(ReactionsCatalogFixtures.reaction(), ReactionsCatalogFixtures.reaction());
        HTTP.verifyRequested(GET, "/repos/owner/repo/issues/3000000000/reactions", 2);
    }

    @Test
    void createForIssue_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/issues/3000000000/reactions",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubReaction.class, "reaction.json")));

        final GitHubReaction result = call(api -> api.createForIssue(
                "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForCommitCommentPayload()));

        assertThat(result).isEqualTo(ReactionsCatalogFixtures.reaction());
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/reactions");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/issues/3000000000/reactions",
                GitHubApiStubSupport.json(ReactionsCatalogFixtures.createForCommitCommentPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/issues/3000000000/reactions", "Content-Type", "application/json");
    }

    @Test
    void createForIssue_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/issues/3000000000/reactions", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubReactionsApi, Object> request = api -> api.createForIssue(
                "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForCommitCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/issues/3000000000/reactions");
    }

    @Test
    void deleteForIssue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/issues/3000000000/reactions/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteForIssue("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/reactions/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/issues/3000000000/reactions/3000000000");
    }

    @Test
    void deleteForIssue_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/issues/3000000000/reactions/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubReactionsApi> request =
                api -> api.deleteForIssue("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/issues/3000000000/reactions/3000000000");
    }

    @Test
    void listForPullRequestReviewComment_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/pulls/comments/3000000000/reactions",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/pulls/comments/3000000000/reactions?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final List<GitHubReaction> items =
                call(api -> api.listForPullRequestReviewComment("owner", "repo", 3_000_000_000L)
                        .all());

        assertThat(items).containsExactly(ReactionsCatalogFixtures.reaction(), ReactionsCatalogFixtures.reaction());
        HTTP.verifyRequested(GET, "/repos/owner/repo/pulls/comments/3000000000/reactions", 2);
    }

    @Test
    void createForPullRequestReviewComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/pulls/comments/3000000000/reactions",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubReaction.class, "reaction.json")));

        final GitHubReaction result = call(api -> api.createForPullRequestReviewComment(
                "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForCommitCommentPayload()));

        assertThat(result).isEqualTo(ReactionsCatalogFixtures.reaction());
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/comments/3000000000/reactions");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/pulls/comments/3000000000/reactions",
                GitHubApiStubSupport.json(ReactionsCatalogFixtures.createForCommitCommentPayload()));
        HTTP.verifyHeader(
                POST, "/repos/owner/repo/pulls/comments/3000000000/reactions", "Content-Type", "application/json");
    }

    @Test
    void createForPullRequestReviewComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/pulls/comments/3000000000/reactions", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubReactionsApi, Object> request = api -> api.createForPullRequestReviewComment(
                "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForCommitCommentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/pulls/comments/3000000000/reactions");
    }

    @Test
    void deleteForPullRequestComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/pulls/comments/3000000000/reactions/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.deleteForPullRequestComment("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/pulls/comments/3000000000/reactions/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/pulls/comments/3000000000/reactions/3000000000");
    }

    @Test
    void deleteForPullRequestComment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/pulls/comments/3000000000/reactions/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubReactionsApi> request =
                api -> api.deleteForPullRequestComment("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/pulls/comments/3000000000/reactions/3000000000");
    }

    @Test
    void listForRelease_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/releases/3000000000/reactions",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/releases/3000000000/reactions?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final List<GitHubReaction> items =
                call(api -> api.listForRelease("owner", "repo", 3_000_000_000L).all());

        assertThat(items).containsExactly(ReactionsCatalogFixtures.reaction(), ReactionsCatalogFixtures.reaction());
        HTTP.verifyRequested(GET, "/repos/owner/repo/releases/3000000000/reactions", 2);
    }

    @Test
    void createForRelease_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/releases/3000000000/reactions",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubReaction.class, "reaction.json")));

        final GitHubReaction result = call(api -> api.createForRelease(
                "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForReleasePayload()));

        assertThat(result).isEqualTo(ReactionsCatalogFixtures.reaction());
        HTTP.verifyRequested(POST, "/repos/owner/repo/releases/3000000000/reactions");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/releases/3000000000/reactions",
                GitHubApiStubSupport.json(ReactionsCatalogFixtures.createForReleasePayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/releases/3000000000/reactions", "Content-Type", "application/json");
    }

    @Test
    void createForRelease_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/releases/3000000000/reactions", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubReactionsApi, Object> request = api -> api.createForRelease(
                "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForReleasePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/releases/3000000000/reactions");
    }

    @Test
    void deleteForRelease_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE, "/repos/owner/repo/releases/3000000000/reactions/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteForRelease("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/releases/3000000000/reactions/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/releases/3000000000/reactions/3000000000");
    }

    @Test
    void deleteForRelease_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE, "/repos/owner/repo/releases/3000000000/reactions/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubReactionsApi> request =
                api -> api.deleteForRelease("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/releases/3000000000/reactions/3000000000");
    }
}
