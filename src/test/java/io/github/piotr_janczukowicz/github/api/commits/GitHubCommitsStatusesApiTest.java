package io.github.piotr_janczukowicz.github.api.commits;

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
class GitHubCommitsStatusesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCommitsStatusesApi api() {
        return new GitHubCommitsStatusesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCommitsStatusesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getCombinedStatusForRef_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCombinedCommitStatus.class, "combined-commit-status.json")));

        final Optional<GitHubCombinedCommitStatus> result = api().getCombinedStatusForRef("owner", "repo", "ref");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommitsCatalogFixtures.combinedCommitStatus());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/commits/ref/status");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCombinedStatusForRef_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubCombinedCommitStatus> result = api().getCombinedStatusForRef("owner", "repo", "ref");

        assertThat(result).isEmpty();
    }

    @Test
    void getCombinedStatusForRef_shouldSendThePageRequest_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubCombinedCommitStatus.class, "combined-commit-status.json")));

        api().getCombinedStatusForRef("owner", "repo", "ref", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("page", "2");
    }

    @Test
    void getCombinedStatusForRef_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCommitsStatusesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCombinedStatusForRef("owner", "repo", "ref", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCombinedStatusForRef_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCommitsStatusesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getCombinedStatusForRef("owner", "repo", "ref", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCombinedStatusForRef_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCommitsStatusesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCombinedStatusForRef(value, "repo", "ref"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommitStatusesForRef_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubCommitStatus.class, "commit-status.json") + "]"));

        final GitHubPage<GitHubCommitStatus> page = api().listCommitStatusesForRef("owner", "repo", "ref");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommitsCatalogFixtures.commitStatus());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/commits/ref/statuses");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listCommitStatusesForRef_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubCommitStatus.class, "commit-status.json") + "]"));

        final GitHubPage<GitHubCommitStatus> page =
                api().listCommitStatusesForRef("owner", "repo", "ref", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommitsCatalogFixtures.commitStatus());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/commits/ref/statuses");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listCommitStatusesForRef_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubCommitsStatusesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommitStatusesForRef("owner", "repo", "ref", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCommitStatusesForRef_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubCommitsStatusesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listCommitStatusesForRef("owner", "repo", "ref", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCommitStatusesForRef_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCommitsStatusesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCommitStatusesForRef(value, "repo", "ref"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createCommitStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubCommitStatus.class, "commit-status.json")));

        final GitHubCommitStatus result =
                api().createCommitStatus("owner", "repo", "sha", CommitsCatalogFixtures.createCommitStatusPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommitsCatalogFixtures.commitStatus());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /repos/owner/repo/statuses/sha");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"state\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createCommitStatus_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().createCommitStatus("owner", "repo", "sha", CommitsCatalogFixtures.createCommitStatusPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createCommitStatus_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCommitsStatusesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createCommitStatus("owner", "repo", "sha", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createCommitStatus_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCommitsStatusesApi api = api();
        final GitHubCreateCommitStatusPayload payload = CommitsCatalogFixtures.createCommitStatusPayload();

        final Throwable thrown = catchThrowable(() -> api.createCommitStatus(value, "repo", "sha", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
