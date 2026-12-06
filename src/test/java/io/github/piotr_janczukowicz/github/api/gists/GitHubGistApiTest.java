package io.github.piotr_janczukowicz.github.api.gists;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubBaseGist;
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
class GitHubGistApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubGistApi api() {
        return new GitHubGistApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubGistApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void list_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final GitHubPage<GitHubBaseGist> page = api().list();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.baseGist());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final GitHubPage<GitHubBaseGist> page = api().list(GistsCatalogFixtures.listGistsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.baseGist());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("since", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final GitHubPage<GitHubBaseGist> page = api().list(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.baseGist());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final GitHubPage<GitHubBaseGist> page =
                api().list(GistsCatalogFixtures.listGistsFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.baseGist());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("since", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void list_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list((GitHubListGistsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubGistApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.list(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void create_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGistSimple.class, "gist-simple.json")));

        final GitHubGistSimple result = api().create(GistsCatalogFixtures.createGistPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(GistsCatalogFixtures.gistSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /gists");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"description\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void create_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().create(GistsCatalogFixtures.createGistPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void create_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.create(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPublic_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final GitHubPage<GitHubBaseGist> page = api().listPublic();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.baseGist());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists/public");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPublic_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final GitHubPage<GitHubBaseGist> page = api().listPublic(GistsCatalogFixtures.listPublicGistsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.baseGist());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists/public");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("since", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void listPublic_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final GitHubPage<GitHubBaseGist> page = api().listPublic(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.baseGist());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists/public");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPublic_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final GitHubPage<GitHubBaseGist> page =
                api().listPublic(GistsCatalogFixtures.listPublicGistsFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.baseGist());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists/public");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("since", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void listPublic_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPublic((GitHubListPublicGistsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPublic_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPublic((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPublic_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubGistApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listPublic(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listStarred_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final GitHubPage<GitHubBaseGist> page = api().listStarred();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.baseGist());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists/starred");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listStarred_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final GitHubPage<GitHubBaseGist> page = api().listStarred(GistsCatalogFixtures.listStarredFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.baseGist());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists/starred");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("since", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void listStarred_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final GitHubPage<GitHubBaseGist> page = api().listStarred(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.baseGist());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists/starred");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listStarred_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final GitHubPage<GitHubBaseGist> page =
                api().listStarred(GistsCatalogFixtures.listStarredFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.baseGist());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists/starred");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("since", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void listStarred_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listStarred((GitHubListStarredFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listStarred_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listStarred((GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listStarred_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubGistApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listStarred(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGistSimple.class, "gist-simple.json")));

        final Optional<GitHubGistSimple> result = api().get("gist_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(GistsCatalogFixtures.gistSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists/gist_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGistSimple> result = api().get("gist_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void get_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("gistId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGistSimple.class, "gist-simple.json")));

        final GitHubGistSimple result = api().update("gist_id", GistsCatalogFixtures.updateGistPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(GistsCatalogFixtures.gistSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /gists/gist_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"description\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void update_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().update("gist_id", GistsCatalogFixtures.updateGistPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void update_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.update("gist_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void update_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGistApi api = api();
        final GitHubUpdateGistPayload payload = GistsCatalogFixtures.updateGistPayload();

        final Throwable thrown = catchThrowable(() -> api.update(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("gistId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().delete("gist_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /gists/gist_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void delete_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().delete("gist_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void delete_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.delete(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("gistId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommits_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubGistCommit.class, "gist-commit.json") + "]"));

        final GitHubPage<GitHubGistCommit> page = api().listCommits("gist_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(GistsCatalogFixtures.gistCommit());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists/gist_id/commits");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listCommits_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubGistCommit.class, "gist-commit.json") + "]"));

        final GitHubPage<GitHubGistCommit> page = api().listCommits("gist_id", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(GistsCatalogFixtures.gistCommit());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists/gist_id/commits");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listCommits_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommits("gist_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommits_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubGistApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listCommits("gist_id", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCommits_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommits(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("gistId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForks_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubGistSimple.class, "gist-simple.json") + "]"));

        final GitHubPage<GitHubGistSimple> page = api().listForks("gist_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(GistsCatalogFixtures.gistSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists/gist_id/forks");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForks_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, "[" + FileUtils.readString(GitHubGistSimple.class, "gist-simple.json") + "]"));

        final GitHubPage<GitHubGistSimple> page = api().listForks("gist_id", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(GistsCatalogFixtures.gistSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists/gist_id/forks");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listForks_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForks("gist_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForks_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubGistApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listForks("gist_id", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listForks_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForks(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("gistId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void fork_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubBaseGist.class, "base-gist.json")));

        final GitHubBaseGist result = api().fork("gist_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.baseGist());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /gists/gist_id/forks");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void fork_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().fork("gist_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void fork_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.fork(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("gistId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void checkIsStarred_shouldReturnTrue_whenTheResourceExists() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, null));

        final boolean exists = api().checkIsStarred("gist_id");

        assertThat(exists).isTrue();
    }

    @Test
    void checkIsStarred_shouldReturnFalse_whenTheResourceIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final boolean exists = api().checkIsStarred("gist_id");

        assertThat(exists).isFalse();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void checkIsStarred_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.checkIsStarred(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("gistId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void star_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().star("gist_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /gists/gist_id/star");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void star_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().star("gist_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void star_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.star(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("gistId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void unstar_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().unstar("gist_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /gists/gist_id/star");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void unstar_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().unstar("gist_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void unstar_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.unstar(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("gistId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRevision_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGistSimple.class, "gist-simple.json")));

        final Optional<GitHubGistSimple> result = api().getRevision("gist_id", "sha");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(GistsCatalogFixtures.gistSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /gists/gist_id/sha");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRevision_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGistSimple> result = api().getRevision("gist_id", "sha");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRevision_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRevision(value, "sha"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("gistId");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final GitHubPage<GitHubBaseGist> page = api().listForUser("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.baseGist());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/gists");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForUser_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final GitHubPage<GitHubBaseGist> page =
                api().listForUser("username", GistsCatalogFixtures.listGistsForUserFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.baseGist());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/gists");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("since", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void listForUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final GitHubPage<GitHubBaseGist> page = api().listForUser("username", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.baseGist());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/gists");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listForUser_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubBaseGist.class, "base-gist.json") + "]"));

        final GitHubPage<GitHubBaseGist> page = api().listForUser(
                        "username", GistsCatalogFixtures.listGistsForUserFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.baseGist());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/gists");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("since", "2026-01-01T00:00:00Z");
        });
    }

    @Test
    void listForUser_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForUser("username", (GitHubListGistsForUserFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForUser("username", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubGistApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listForUser("username", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGistApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
