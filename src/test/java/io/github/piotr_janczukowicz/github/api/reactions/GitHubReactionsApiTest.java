package io.github.piotr_janczukowicz.github.api.reactions;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubReactionsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubReactionsApi api() {
        return new GitHubReactionsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubReactionsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listForCommitComment_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page = api().listForCommitComment("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/comments/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForCommitComment_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page = api().listForCommitComment(
                        "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.listForCommitCommentFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/comments/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("content", "+1");
        });
    }

    @Test
    void listForCommitComment_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page =
                api().listForCommitComment("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/comments/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listForCommitComment_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page = api().listForCommitComment(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        ReactionsCatalogFixtures.listForCommitCommentFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/comments/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("content", "+1");
        });
    }

    @Test
    void listForCommitComment_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listForCommitComment("owner", "repo", 3_000_000_000L, (GitHubListForCommitCommentFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForCommitComment_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listForCommitComment("owner", "repo", 3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForCommitComment_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubReactionsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listForCommitComment("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("unsupported pagination request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listForCommitComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForCommitComment(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createForCommitComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubReaction.class, "reaction.json")));

        final GitHubReaction result = api().createForCommitComment(
                        "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForCommitCommentPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/comments/3000000000/reactions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"content\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createForCommitComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createForCommitComment(
                        "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForCommitCommentPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createForCommitComment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createForCommitComment("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createForCommitComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReactionsApi api = api();
        final GitHubCreateForCommitCommentPayload payload = ReactionsCatalogFixtures.createForCommitCommentPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createForCommitComment(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteForCommitComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteForCommitComment("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/comments/3000000000/reactions/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteForCommitComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteForCommitComment("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteForCommitComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteForCommitComment(value, "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForIssueComment_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page = api().listForIssueComment("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/comments/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForIssueComment_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page = api().listForIssueComment(
                        "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.listForCommitCommentFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/comments/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("content", "+1");
        });
    }

    @Test
    void listForIssueComment_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page =
                api().listForIssueComment("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/comments/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listForIssueComment_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page = api().listForIssueComment(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        ReactionsCatalogFixtures.listForCommitCommentFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/comments/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("content", "+1");
        });
    }

    @Test
    void listForIssueComment_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown = catchThrowable(() ->
                api.listForIssueComment("owner", "repo", 3_000_000_000L, (GitHubListForCommitCommentFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForIssueComment_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listForIssueComment("owner", "repo", 3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForIssueComment_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubReactionsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listForIssueComment("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("unsupported pagination request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listForIssueComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForIssueComment(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createForIssueComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubReaction.class, "reaction.json")));

        final GitHubReaction result = api().createForIssueComment(
                        "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForCommitCommentPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/issues/comments/3000000000/reactions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"content\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createForIssueComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createForIssueComment(
                        "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForCommitCommentPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createForIssueComment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createForIssueComment("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createForIssueComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReactionsApi api = api();
        final GitHubCreateForCommitCommentPayload payload = ReactionsCatalogFixtures.createForCommitCommentPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createForIssueComment(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteForIssueComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteForIssueComment("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/issues/comments/3000000000/reactions/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteForIssueComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteForIssueComment("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteForIssueComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteForIssueComment(value, "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForIssue_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page = api().listForIssue("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForIssue_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page = api().listForIssue(
                        "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.listForCommitCommentFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("content", "+1");
        });
    }

    @Test
    void listForIssue_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page =
                api().listForIssue("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listForIssue_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page = api().listForIssue(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        ReactionsCatalogFixtures.listForCommitCommentFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/issues/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("content", "+1");
        });
    }

    @Test
    void listForIssue_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listForIssue("owner", "repo", 3_000_000_000L, (GitHubListForCommitCommentFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForIssue_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listForIssue("owner", "repo", 3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForIssue_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubReactionsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listForIssue("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("unsupported pagination request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listForIssue_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForIssue(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createForIssue_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubReaction.class, "reaction.json")));

        final GitHubReaction result = api().createForIssue(
                        "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForCommitCommentPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/issues/3000000000/reactions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"content\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createForIssue_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createForIssue(
                        "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForCommitCommentPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createForIssue_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createForIssue("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createForIssue_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReactionsApi api = api();
        final GitHubCreateForCommitCommentPayload payload = ReactionsCatalogFixtures.createForCommitCommentPayload();

        final Throwable thrown = catchThrowable(() -> api.createForIssue(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteForIssue_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteForIssue("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/issues/3000000000/reactions/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteForIssue_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteForIssue("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteForIssue_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteForIssue(value, "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForPullRequestReviewComment_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page = api().listForPullRequestReviewComment("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/comments/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForPullRequestReviewComment_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page = api().listForPullRequestReviewComment(
                        "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.listForCommitCommentFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/comments/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("content", "+1");
        });
    }

    @Test
    void listForPullRequestReviewComment_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page =
                api().listForPullRequestReviewComment("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/comments/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listForPullRequestReviewComment_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page = api().listForPullRequestReviewComment(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        ReactionsCatalogFixtures.listForCommitCommentFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/comments/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("content", "+1");
        });
    }

    @Test
    void listForPullRequestReviewComment_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForPullRequestReviewComment(
                "owner", "repo", 3_000_000_000L, (GitHubListForCommitCommentFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForPullRequestReviewComment_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listForPullRequestReviewComment("owner", "repo", 3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForPullRequestReviewComment_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubReactionsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listForPullRequestReviewComment("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("unsupported pagination request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listForPullRequestReviewComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listForPullRequestReviewComment(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createForPullRequestReviewComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubReaction.class, "reaction.json")));

        final GitHubReaction result = api().createForPullRequestReviewComment(
                        "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForCommitCommentPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/pulls/comments/3000000000/reactions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"content\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createForPullRequestReviewComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createForPullRequestReviewComment(
                        "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForCommitCommentPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createForPullRequestReviewComment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createForPullRequestReviewComment("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createForPullRequestReviewComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReactionsApi api = api();
        final GitHubCreateForCommitCommentPayload payload = ReactionsCatalogFixtures.createForCommitCommentPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createForPullRequestReviewComment(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteForPullRequestComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteForPullRequestComment("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/pulls/comments/3000000000/reactions/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteForPullRequestComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteForPullRequestComment("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteForPullRequestComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteForPullRequestComment(value, "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForRelease_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page = api().listForRelease("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/releases/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForRelease_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page =
                api().listForRelease("owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.listForReleaseFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/releases/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("content", "+1");
        });
    }

    @Test
    void listForRelease_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page =
                api().listForRelease("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/releases/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listForRelease_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubReaction.class, "reaction.json") + "]"));

        final GitHubPage<GitHubReaction> page = api().listForRelease(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        ReactionsCatalogFixtures.listForReleaseFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/releases/3000000000/reactions");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("content", "+1");
        });
    }

    @Test
    void listForRelease_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listForRelease("owner", "repo", 3_000_000_000L, (GitHubListForReleaseFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForRelease_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listForRelease("owner", "repo", 3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForRelease_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubReactionsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listForRelease("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("unsupported pagination request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listForRelease_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForRelease(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createForRelease_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubReaction.class, "reaction.json")));

        final GitHubReaction result = api().createForRelease(
                        "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForReleasePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(ReactionsCatalogFixtures.reaction());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/releases/3000000000/reactions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"content\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createForRelease_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createForRelease(
                        "owner", "repo", 3_000_000_000L, ReactionsCatalogFixtures.createForReleasePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createForRelease_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createForRelease("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createForRelease_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReactionsApi api = api();
        final GitHubCreateForReleasePayload payload = ReactionsCatalogFixtures.createForReleasePayload();

        final Throwable thrown = catchThrowable(() -> api.createForRelease(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteForRelease_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteForRelease("owner", "repo", 3_000_000_000L, 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/releases/3000000000/reactions/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteForRelease_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteForRelease("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteForRelease_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubReactionsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteForRelease(value, "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
