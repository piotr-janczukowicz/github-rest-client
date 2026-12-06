package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubPullRequestSimple;
import io.github.piotr_janczukowicz.github.client.GhesVersion;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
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
class GitHubPullRequestsReviewRequestsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubPullRequestsReviewRequestsApi api() {
        return new GitHubPullRequestsReviewRequestsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubPullRequestsReviewRequestsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listRequestedReviewers_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubPullRequestReviewRequest.class, "pull-request-review-request.json")));

        final GitHubPullRequestReviewRequest result = api().listRequestedReviewers("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PullRequestsCatalogFixtures.pullRequestReviewRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/pulls/3000000000/requested_reviewers");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listRequestedReviewers_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listRequestedReviewers("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRequestedReviewers_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsReviewRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRequestedReviewers(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void requestReviewers_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json")));

        final GitHubPullRequestSimple result = api().requestReviewers(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.requestReviewersPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestSimple());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/pulls/3000000000/requested_reviewers");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"reviewers\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void requestReviewers_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().requestReviewers(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.requestReviewersPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void requestReviewers_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPullRequestsReviewRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.requestReviewers("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void requestReviewers_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsReviewRequestsApi api = api();
        final GitHubRequestReviewersPayload payload = PullRequestsCatalogFixtures.requestReviewersPayload();

        final Throwable thrown = catchThrowable(() -> api.requestReviewers(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void requestReviewersWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json")));

        final GitHubPullRequestSimple result = api().requestReviewers("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestSimple());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/pulls/3000000000/requested_reviewers");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void requestReviewersWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().requestReviewers("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void requestReviewersWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsReviewRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.requestReviewers(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeRequestedReviewers_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json")));

        final GitHubPullRequestSimple result = api().removeRequestedReviewers(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.removeReviewersPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestSimple());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /repos/owner/repo/pulls/3000000000/requested_reviewers");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"reviewers\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void removeRequestedReviewers_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removeRequestedReviewers(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.removeReviewersPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void removeRequestedReviewers_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPullRequestsReviewRequestsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.removeRequestedReviewers("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeRequestedReviewers_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsReviewRequestsApi api = api();
        final GitHubRemoveReviewersPayload payload = PullRequestsCatalogFixtures.removeReviewersPayload();

        final Throwable thrown =
                catchThrowable(() -> api.removeRequestedReviewers(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void rerequestReviewers_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubPullRequestsReviewRequestsApi oldGhes =
                new GitHubPullRequestsReviewRequestsApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.rerequestReviewers(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.rerequestReviewersPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void rerequestReviewers_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubPullRequestsReviewRequestsApi oldGhes =
                new GitHubPullRequestsReviewRequestsApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.rerequestReviewers(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.rerequestReviewersPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void rerequestReviewers_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json")));

        final GitHubPullRequestSimple result = api().rerequestReviewers(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.rerequestReviewersPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestSimple());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/pulls/3000000000/requested_reviewers/rerequest");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"reviewers\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void rerequestReviewers_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().rerequestReviewers(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.rerequestReviewersPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void rerequestReviewers_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPullRequestsReviewRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.rerequestReviewers("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void rerequestReviewers_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsReviewRequestsApi api = api();
        final GitHubRerequestReviewersPayload payload = PullRequestsCatalogFixtures.rerequestReviewersPayload();

        final Throwable thrown = catchThrowable(() -> api.rerequestReviewers(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void rerequestReviewersWithoutBody_shouldRefuse_whenTheGhesVersionIsTooOld() {
        final GitHubPullRequestsReviewRequestsApi oldGhes =
                new GitHubPullRequestsReviewRequestsApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.rerequestReviewers("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void rerequestReviewersWithoutBody_shouldSendNoRequest_whenTheGhesVersionIsTooOld() throws Exception {
        final GitHubPullRequestsReviewRequestsApi oldGhes =
                new GitHubPullRequestsReviewRequestsApi(GitHubApiTestClients.caller(transport, new GhesVersion(3, 22)));

        final Throwable thrown = catchThrowable(() -> oldGhes.rerequestReviewers("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void rerequestReviewersWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubPullRequestSimple.class, "pull-request-simple.json")));

        final GitHubPullRequestSimple result = api().rerequestReviewers("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.pullRequestSimple());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/pulls/3000000000/requested_reviewers/rerequest");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void rerequestReviewersWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().rerequestReviewers("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void rerequestReviewersWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsReviewRequestsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.rerequestReviewers(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
