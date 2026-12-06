package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestReviewComment;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubPullRequestsCommentsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubPullRequestsCommentsApi api() {
        return new GitHubPullRequestsCommentsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubPullRequestsCommentsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listReviewCommentsForRepo_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")
                                + "]"));

        final GitHubPage<GitHubPullRequestReviewComment> page = api().listReviewCommentsForRepo("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.pullRequestReviewComment());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pulls/comments");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listReviewCommentsForRepo_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")
                                + "]"));

        final GitHubPage<GitHubPullRequestReviewComment> page = api().listReviewCommentsForRepo(
                        "owner", "repo", PullRequestsCatalogFixtures.listRepoReviewCommentsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.pullRequestReviewComment());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pulls/comments");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void listReviewCommentsForRepo_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")
                                + "]"));

        final GitHubPage<GitHubPullRequestReviewComment> page =
                api().listReviewCommentsForRepo("owner", "repo", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.pullRequestReviewComment());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pulls/comments");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listReviewCommentsForRepo_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")
                                + "]"));

        final GitHubPage<GitHubPullRequestReviewComment> page = api().listReviewCommentsForRepo(
                        "owner",
                        "repo",
                        PullRequestsCatalogFixtures.listRepoReviewCommentsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.pullRequestReviewComment());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/pulls/comments");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void listReviewCommentsForRepo_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubPullRequestsCommentsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listReviewCommentsForRepo("owner", "repo", (GitHubListRepoReviewCommentsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReviewCommentsForRepo_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubPullRequestsCommentsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listReviewCommentsForRepo("owner", "repo", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReviewCommentsForRepo_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubPullRequestsCommentsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listReviewCommentsForRepo("owner", "repo", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listReviewCommentsForRepo_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsCommentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReviewCommentsForRepo(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getReviewComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")));

        final Optional<GitHubPullRequestReviewComment> result = api().getReviewComment("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.pullRequestReviewComment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/comments/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getReviewComment_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubPullRequestReviewComment> result = api().getReviewComment("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getReviewComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsCommentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getReviewComment(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateReviewComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")));

        final GitHubPullRequestReviewComment result = api().updateReviewComment(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.updateReviewCommentPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestReviewComment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/pulls/comments/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateReviewComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateReviewComment(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.updateReviewCommentPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateReviewComment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPullRequestsCommentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateReviewComment("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateReviewComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsCommentsApi api = api();
        final GitHubUpdateReviewCommentPayload payload = PullRequestsCatalogFixtures.updateReviewCommentPayload();

        final Throwable thrown = catchThrowable(() -> api.updateReviewComment(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteReviewComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteReviewComment("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/pulls/comments/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteReviewComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteReviewComment("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteReviewComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsCommentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteReviewComment(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReviewComments_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")
                                + "]"));

        final GitHubPage<GitHubPullRequestReviewComment> page =
                api().listReviewComments("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.pullRequestReviewComment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/3000000000/comments");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listReviewComments_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")
                                + "]"));

        final GitHubPage<GitHubPullRequestReviewComment> page = api().listReviewComments(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.listPullReviewCommentsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.pullRequestReviewComment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/3000000000/comments");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void listReviewComments_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")
                                + "]"));

        final GitHubPage<GitHubPullRequestReviewComment> page =
                api().listReviewComments("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.pullRequestReviewComment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/3000000000/comments");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listReviewComments_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")
                                + "]"));

        final GitHubPage<GitHubPullRequestReviewComment> page = api().listReviewComments(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.listPullReviewCommentsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.pullRequestReviewComment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/3000000000/comments");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("sort", "created");
        });
    }

    @Test
    void listReviewComments_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubPullRequestsCommentsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listReviewComments("owner", "repo", 3_000_000_000L, (GitHubListPullReviewCommentsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReviewComments_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubPullRequestsCommentsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listReviewComments("owner", "repo", 3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listReviewComments_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubPullRequestsCommentsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listReviewComments("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listReviewComments_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsCommentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listReviewComments(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createReviewComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")));

        final GitHubPullRequestReviewComment result = api().createReviewComment(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.createReviewCommentPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestReviewComment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/pulls/3000000000/comments");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createReviewComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createReviewComment(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.createReviewCommentPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createReviewComment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPullRequestsCommentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createReviewComment("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createReviewComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsCommentsApi api = api();
        final GitHubCreateReviewCommentPayload payload = PullRequestsCatalogFixtures.createReviewCommentPayload();

        final Throwable thrown = catchThrowable(() -> api.createReviewComment(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createReplyForReviewComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubPullRequestReviewComment.class, "pull-request-review-comment.json")));

        final GitHubPullRequestReviewComment result = api().createReplyForReviewComment(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.createReviewCommentReplyPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestReviewComment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/pulls/3000000000/comments/3000000000/replies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createReplyForReviewComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createReplyForReviewComment(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.createReviewCommentReplyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createReplyForReviewComment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPullRequestsCommentsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.createReplyForReviewComment("owner", "repo", 3_000_000_000L, 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createReplyForReviewComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsCommentsApi api = api();
        final GitHubCreateReviewCommentReplyPayload payload =
                PullRequestsCatalogFixtures.createReviewCommentReplyPayload();

        final Throwable thrown = catchThrowable(
                () -> api.createReplyForReviewComment(value, "repo", 3_000_000_000L, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
