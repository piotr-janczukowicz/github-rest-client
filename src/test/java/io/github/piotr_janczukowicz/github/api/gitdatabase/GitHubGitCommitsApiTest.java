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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubGitCommitsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubGitCommitsApi api() {
        return new GitHubGitCommitsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubGitCommitsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void createCommit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGitCommit.class, "git-commit.json")));

        final GitHubGitCommit result =
                api().createCommit("owner", "repo", GitDatabaseCatalogFixtures.createCommitPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(GitDatabaseCatalogFixtures.gitCommit());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/git/commits");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"message\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createCommit_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createCommit("owner", "repo", GitDatabaseCatalogFixtures.createCommitPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createCommit_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubGitCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createCommit("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createCommit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGitCommitsApi api = api();
        final GitHubCreateCommitPayload payload = GitDatabaseCatalogFixtures.createCommitPayload();

        final Throwable thrown = catchThrowable(() -> api.createCommit(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCommit_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGitCommit.class, "git-commit.json")));

        final Optional<GitHubGitCommit> result = api().getCommit("owner", "repo", "commit_sha");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(GitDatabaseCatalogFixtures.gitCommit());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/git/commits/commit_sha");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCommit_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGitCommit> result = api().getCommit("owner", "repo", "commit_sha");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCommit_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubGitCommitsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCommit(value, "repo", "commit_sha"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
