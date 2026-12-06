package io.github.piotr_janczukowicz.github.api.gists;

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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubGistsCommentsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubGistsCommentsApi api() {
        return new GitHubGistsCommentsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubGistsCommentsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listComments_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubGistComment.class, "gist-comment.json") + "]"));

        final GitHubPage<GitHubGistComment> page = api().listComments("gist_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(GistsCatalogFixtures.gistComment());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists/gist_id/comments");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listComments_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubGistComment.class, "gist-comment.json") + "]"));

        final GitHubPage<GitHubGistComment> page = api().listComments("gist_id", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(GistsCatalogFixtures.gistComment());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists/gist_id/comments");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listComments_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubGistsCommentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listComments("gist_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listComments_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubGistsCommentsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listComments("gist_id", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listComments_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGistsCommentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listComments(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("gistId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGistComment.class, "gist-comment.json")));

        final GitHubGistComment result = api().createComment("gist_id", GistsCatalogFixtures.createCommentPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(GistsCatalogFixtures.gistComment());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /gists/gist_id/comments");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createComment("gist_id", GistsCatalogFixtures.createCommentPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createComment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubGistsCommentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createComment("gist_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGistsCommentsApi api = api();
        final GitHubCreateCommentPayload payload = GistsCatalogFixtures.createCommentPayload();

        final Throwable thrown = catchThrowable(() -> api.createComment(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("gistId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGistComment.class, "gist-comment.json")));

        final Optional<GitHubGistComment> result = api().getComment("gist_id", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(GistsCatalogFixtures.gistComment());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists/gist_id/comments/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getComment_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGistComment> result = api().getComment("gist_id", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGistsCommentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getComment(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("gistId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateComment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGistComment.class, "gist-comment.json")));

        final GitHubGistComment result =
                api().updateComment("gist_id", 3_000_000_000L, GistsCatalogFixtures.updateCommentPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(GistsCatalogFixtures.gistComment());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /gists/gist_id/comments/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updateComment("gist_id", 3_000_000_000L, GistsCatalogFixtures.updateCommentPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateComment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubGistsCommentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateComment("gist_id", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGistsCommentsApi api = api();
        final GitHubUpdateCommentPayload payload = GistsCatalogFixtures.updateCommentPayload();

        final Throwable thrown = catchThrowable(() -> api.updateComment(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("gistId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteComment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteComment("gist_id", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /gists/gist_id/comments/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteComment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteComment("gist_id", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteComment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGistsCommentsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteComment(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("gistId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
