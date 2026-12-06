package io.github.piotr_janczukowicz.github.api.pullrequests;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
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
class GitHubPullRequestsCopilotCodeReviewApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubPullRequestsCopilotCodeReviewApi api() {
        return new GitHubPullRequestsCopilotCodeReviewApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubPullRequestsCopilotCodeReviewApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void requestCopilotCodeReview_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubPullRequestsCopilotCodeReviewApi otherFlavor =
                new GitHubPullRequestsCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.requestCopilotCodeReview(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.requestCopilotCodeReviewPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void requestCopilotCodeReview_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubPullRequestsCopilotCodeReviewApi otherFlavor =
                new GitHubPullRequestsCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.requestCopilotCodeReview(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.requestCopilotCodeReviewPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void requestCopilotCodeReview_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotCodeReviewRequest.class, "copilot-code-review-request.json")));

        final GitHubCopilotCodeReviewRequest result = api().requestCopilotCodeReview(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.requestCopilotCodeReviewPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PullRequestsCatalogFixtures.copilotCodeReviewRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/pulls/3000000000/copilot-code-review");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"review_effort\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void requestCopilotCodeReview_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().requestCopilotCodeReview(
                        "owner",
                        "repo",
                        3_000_000_000L,
                        PullRequestsCatalogFixtures.requestCopilotCodeReviewPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void requestCopilotCodeReview_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPullRequestsCopilotCodeReviewApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.requestCopilotCodeReview("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void requestCopilotCodeReview_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsCopilotCodeReviewApi api = api();
        final GitHubRequestCopilotCodeReviewPayload payload =
                PullRequestsCatalogFixtures.requestCopilotCodeReviewPayload();

        final Throwable thrown =
                catchThrowable(() -> api.requestCopilotCodeReview(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void requestCopilotCodeReviewWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubPullRequestsCopilotCodeReviewApi otherFlavor =
                new GitHubPullRequestsCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.requestCopilotCodeReview("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void requestCopilotCodeReviewWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubPullRequestsCopilotCodeReviewApi otherFlavor =
                new GitHubPullRequestsCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.requestCopilotCodeReview("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void requestCopilotCodeReviewWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCopilotCodeReviewRequest.class, "copilot-code-review-request.json")));

        final GitHubCopilotCodeReviewRequest result = api().requestCopilotCodeReview("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PullRequestsCatalogFixtures.copilotCodeReviewRequest());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/pulls/3000000000/copilot-code-review");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void requestCopilotCodeReviewWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().requestCopilotCodeReview("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void requestCopilotCodeReviewWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubPullRequestsCopilotCodeReviewApi api = api();

        final Throwable thrown = catchThrowable(() -> api.requestCopilotCodeReview(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
