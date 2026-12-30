package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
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
class GitHubPullRequestsArtifactsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubPullRequestsArtifactsApi api() {
        return new GitHubPullRequestsArtifactsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubPullRequestsArtifactsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listPullRequestArtifacts_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubPullRequestsArtifactsApi otherFlavor =
                new GitHubPullRequestsArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listPullRequestArtifacts("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listPullRequestArtifacts_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubPullRequestsArtifactsApi otherFlavor =
                new GitHubPullRequestsArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listPullRequestArtifacts("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listPullRequestArtifacts_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPullRequestArtifact.class, "pull-request-artifact.json")
                                + "]"));

        final GitHubPage<GitHubPullRequestArtifact> page =
                api().listPullRequestArtifacts("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PullRequestsCatalogFixtures.pullRequestArtifact());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/3000000000/artifacts");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listPullRequestArtifacts_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPullRequestArtifact.class, "pull-request-artifact.json")
                                + "]"));

        final GitHubPage<GitHubPullRequestArtifact> page = api().listPullRequestArtifacts(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.listPullRequestArtifactsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PullRequestsCatalogFixtures.pullRequestArtifact());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/3000000000/artifacts");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("commit_oid", "current");
        });
    }

    @Test
    void listPullRequestArtifacts_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPullRequestArtifact.class, "pull-request-artifact.json")
                                + "]"));

        final GitHubPage<GitHubPullRequestArtifact> page =
                api().listPullRequestArtifacts("owner", "repo", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PullRequestsCatalogFixtures.pullRequestArtifact());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/3000000000/artifacts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listPullRequestArtifacts_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubPullRequestArtifact.class, "pull-request-artifact.json")
                                + "]"));

        final GitHubPage<GitHubPullRequestArtifact> page = api().listPullRequestArtifacts(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.listPullRequestArtifactsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(PullRequestsCatalogFixtures.pullRequestArtifact());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/3000000000/artifacts");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("commit_oid", "current");
        });
    }

    @Test
    void listPullRequestArtifacts_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubPullRequestsArtifactsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPullRequestArtifacts(
                "owner", "repo", 3_000_000_000L, (GitHubListPullRequestArtifactsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPullRequestArtifacts_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubPullRequestsArtifactsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listPullRequestArtifacts("owner", "repo", 3_000_000_000L, (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listPullRequestArtifacts_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubPullRequestsArtifactsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listPullRequestArtifacts("owner", "repo", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listPullRequestArtifacts_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsArtifactsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listPullRequestArtifacts(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPullRequestArtifact_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubPullRequestsArtifactsApi otherFlavor =
                new GitHubPullRequestsArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getPullRequestArtifact("owner", "repo", 3_000_000_000L, "identifier"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getPullRequestArtifact_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubPullRequestsArtifactsApi otherFlavor =
                new GitHubPullRequestsArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getPullRequestArtifact("owner", "repo", 3_000_000_000L, "identifier"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getPullRequestArtifact_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetPullRequestArtifactResponse.class,
                                "get-pull-request-artifact-response.json")));

        final Optional<GitHubGetPullRequestArtifactResponse> result =
                api().getPullRequestArtifact("owner", "repo", 3_000_000_000L, "identifier");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PullRequestsCatalogFixtures.getPullRequestArtifactResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/3000000000/artifacts/identifier");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getPullRequestArtifact_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGetPullRequestArtifactResponse> result =
                api().getPullRequestArtifact("owner", "repo", 3_000_000_000L, "identifier");

        assertThat(result).isEmpty();
    }

    @Test
    void getPullRequestArtifact_shouldSendThePageRequest_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetPullRequestArtifactResponse.class,
                                "get-pull-request-artifact-response.json")));

        api().getPullRequestArtifact("owner", "repo", 3_000_000_000L, "identifier", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertThat(request.uri()).hasParameter("page", "2");
    }

    @Test
    void getPullRequestArtifact_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubPullRequestsArtifactsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getPullRequestArtifact("owner", "repo", 3_000_000_000L, "identifier", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPullRequestArtifact_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubPullRequestsArtifactsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(
                () -> api.getPullRequestArtifact("owner", "repo", 3_000_000_000L, "identifier", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPullRequestArtifact_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsArtifactsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getPullRequestArtifact(value, "repo", 3_000_000_000L, "identifier"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createOrUpdatePullRequestArtifact_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubPullRequestsArtifactsApi otherFlavor =
                new GitHubPullRequestsArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createOrUpdatePullRequestArtifact(
                "owner",
                "repo",
                3_000_000_000L,
                "identifier",
                PullRequestsCatalogFixtures.createOrUpdatePullRequestArtifactPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createOrUpdatePullRequestArtifact_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubPullRequestsArtifactsApi otherFlavor =
                new GitHubPullRequestsArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createOrUpdatePullRequestArtifact(
                "owner",
                "repo",
                3_000_000_000L,
                "identifier",
                PullRequestsCatalogFixtures.createOrUpdatePullRequestArtifactPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createOrUpdatePullRequestArtifact_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubPullRequestArtifact.class, "pull-request-artifact.json")));

        final GitHubPullRequestArtifact result = api().createOrUpdatePullRequestArtifact(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        "identifier",
                        PullRequestsCatalogFixtures.createOrUpdatePullRequestArtifactPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestArtifact());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /repos/owner/repo/pulls/3000000000/artifacts/identifier");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOrUpdatePullRequestArtifact_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createOrUpdatePullRequestArtifact(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        "identifier",
                        PullRequestsCatalogFixtures.createOrUpdatePullRequestArtifactPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createOrUpdatePullRequestArtifact_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPullRequestsArtifactsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.createOrUpdatePullRequestArtifact("owner", "repo", 3_000_000_000L, "identifier", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createOrUpdatePullRequestArtifact_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsArtifactsApi api = api();
        final GitHubCreateOrUpdatePullRequestArtifactPayload payload =
                PullRequestsCatalogFixtures.createOrUpdatePullRequestArtifactPayload();

        final Throwable thrown = catchThrowable(
                () -> api.createOrUpdatePullRequestArtifact(value, "repo", 3_000_000_000L, "identifier", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updatePullRequestArtifact_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubPullRequestsArtifactsApi otherFlavor =
                new GitHubPullRequestsArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePullRequestArtifact(
                "owner",
                "repo",
                3_000_000_000L,
                "identifier",
                PullRequestsCatalogFixtures.updatePullRequestArtifactPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updatePullRequestArtifact_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubPullRequestsArtifactsApi otherFlavor =
                new GitHubPullRequestsArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updatePullRequestArtifact(
                "owner",
                "repo",
                3_000_000_000L,
                "identifier",
                PullRequestsCatalogFixtures.updatePullRequestArtifactPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updatePullRequestArtifact_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubPullRequestArtifact.class, "pull-request-artifact.json")));

        final GitHubPullRequestArtifact result = api().updatePullRequestArtifact(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        "identifier",
                        PullRequestsCatalogFixtures.updatePullRequestArtifactPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestArtifact());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/pulls/3000000000/artifacts/identifier");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"body\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updatePullRequestArtifact_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updatePullRequestArtifact(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        "identifier",
                        PullRequestsCatalogFixtures.updatePullRequestArtifactPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updatePullRequestArtifact_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPullRequestsArtifactsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updatePullRequestArtifact("owner", "repo", 3_000_000_000L, "identifier", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updatePullRequestArtifact_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsArtifactsApi api = api();
        final GitHubUpdatePullRequestArtifactPayload payload =
                PullRequestsCatalogFixtures.updatePullRequestArtifactPayload();

        final Throwable thrown = catchThrowable(
                () -> api.updatePullRequestArtifact(value, "repo", 3_000_000_000L, "identifier", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deletePullRequestArtifact_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubPullRequestsArtifactsApi otherFlavor =
                new GitHubPullRequestsArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.deletePullRequestArtifact("owner", "repo", 3_000_000_000L, "identifier"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deletePullRequestArtifact_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubPullRequestsArtifactsApi otherFlavor =
                new GitHubPullRequestsArtifactsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.deletePullRequestArtifact("owner", "repo", 3_000_000_000L, "identifier"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deletePullRequestArtifact_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deletePullRequestArtifact("owner", "repo", 3_000_000_000L, "identifier");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/pulls/3000000000/artifacts/identifier");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deletePullRequestArtifact_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deletePullRequestArtifact("owner", "repo", 3_000_000_000L, "identifier"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deletePullRequestArtifact_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsArtifactsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deletePullRequestArtifact(value, "repo", 3_000_000_000L, "identifier"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
