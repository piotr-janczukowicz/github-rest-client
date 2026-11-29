package io.github.piotr_janczukowicz.github.api.gitdatabase;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubGitRefsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubGitRefsApi api() {
        return new GitHubGitRefsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubGitRefsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listMatchingRefs_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, "[" + FileUtils.readString(GitHubGitRef.class, "git-ref.json") + "]"));

        final List<GitHubGitRef> result = api().listMatchingRefs("owner", "repo", "ref");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(GitDatabaseCatalogFixtures.gitRef());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/git/matching-refs/ref");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listMatchingRefs_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGitRefsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listMatchingRefs(value, "repo", "ref"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRef_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGitRef.class, "git-ref.json")));

        final Optional<GitHubGitRef> result = api().getRef("owner", "repo", "ref");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(GitDatabaseCatalogFixtures.gitRef());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/git/ref/ref");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRef_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGitRef> result = api().getRef("owner", "repo", "ref");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRef_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGitRefsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRef(value, "repo", "ref"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createRef_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGitRef.class, "git-ref.json")));

        final GitHubGitRef result = api().createRef("owner", "repo", GitDatabaseCatalogFixtures.createRefPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(GitDatabaseCatalogFixtures.gitRef());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/git/refs");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"ref\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRef_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().createRef("owner", "repo", GitDatabaseCatalogFixtures.createRefPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createRef_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubGitRefsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRef("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRef_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGitRefsApi api = api();
        final GitHubCreateRefPayload payload = GitDatabaseCatalogFixtures.createRefPayload();

        final Throwable thrown = catchThrowable(() -> api.createRef(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRef_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGitRef.class, "git-ref.json")));

        final GitHubGitRef result =
                api().updateRef("owner", "repo", "ref", GitDatabaseCatalogFixtures.updateRefPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(GitDatabaseCatalogFixtures.gitRef());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /repos/owner/repo/git/refs/ref");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"sha\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRef_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().updateRef("owner", "repo", "ref", GitDatabaseCatalogFixtures.updateRefPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateRef_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubGitRefsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateRef("owner", "repo", "ref", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRef_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGitRefsApi api = api();
        final GitHubUpdateRefPayload payload = GitDatabaseCatalogFixtures.updateRefPayload();

        final Throwable thrown = catchThrowable(() -> api.updateRef(value, "repo", "ref", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteRef_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteRef("owner", "repo", "ref");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /repos/owner/repo/git/refs/ref");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteRef_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteRef("owner", "repo", "ref"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteRef_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGitRefsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteRef(value, "repo", "ref"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
