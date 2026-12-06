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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubPullRequestsAgentMergeApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubPullRequestsAgentMergeApi api() {
        return new GitHubPullRequestsAgentMergeApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubPullRequestsAgentMergeApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getAgentMergeEnrollment_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubPullRequestsAgentMergeApi otherFlavor =
                new GitHubPullRequestsAgentMergeApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getAgentMergeEnrollment("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAgentMergeEnrollment_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubPullRequestsAgentMergeApi otherFlavor =
                new GitHubPullRequestsAgentMergeApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getAgentMergeEnrollment("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAgentMergeEnrollment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetAgentMergeEnrollmentResponse.class,
                                "get-agent-merge-enrollment-response.json")));

        final Optional<GitHubGetAgentMergeEnrollmentResponse> result =
                api().getAgentMergeEnrollment("owner", "repo", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(PullRequestsCatalogFixtures.getAgentMergeEnrollmentResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /agents/repos/owner/repo/pulls/3000000000/agent-merge");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getAgentMergeEnrollment_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGetAgentMergeEnrollmentResponse> result =
                api().getAgentMergeEnrollment("owner", "repo", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAgentMergeEnrollment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsAgentMergeApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAgentMergeEnrollment(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void putAgentMergeEnrollment_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubPullRequestsAgentMergeApi otherFlavor =
                new GitHubPullRequestsAgentMergeApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.putAgentMergeEnrollment(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.putAgentMergeEnrollmentPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void putAgentMergeEnrollment_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubPullRequestsAgentMergeApi otherFlavor =
                new GitHubPullRequestsAgentMergeApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.putAgentMergeEnrollment(
                "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.putAgentMergeEnrollmentPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void putAgentMergeEnrollment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubPutAgentMergeEnrollmentResponse.class,
                                "put-agent-merge-enrollment-response.json")));

        final GitHubPutAgentMergeEnrollmentResponse result = api().putAgentMergeEnrollment(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.putAgentMergeEnrollmentPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(PullRequestsCatalogFixtures.putAgentMergeEnrollmentResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /agents/repos/owner/repo/pulls/3000000000/agent-merge");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"allowed_actions\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void putAgentMergeEnrollment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().putAgentMergeEnrollment(
                        "owner", "repo", 3_000_000_000L, PullRequestsCatalogFixtures.putAgentMergeEnrollmentPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void putAgentMergeEnrollment_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubPullRequestsAgentMergeApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.putAgentMergeEnrollment("owner", "repo", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void putAgentMergeEnrollment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsAgentMergeApi api = api();
        final GitHubPutAgentMergeEnrollmentPayload payload =
                PullRequestsCatalogFixtures.putAgentMergeEnrollmentPayload();

        final Throwable thrown =
                catchThrowable(() -> api.putAgentMergeEnrollment(value, "repo", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteAgentMergeEnrollment_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubPullRequestsAgentMergeApi otherFlavor =
                new GitHubPullRequestsAgentMergeApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteAgentMergeEnrollment("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteAgentMergeEnrollment_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubPullRequestsAgentMergeApi otherFlavor =
                new GitHubPullRequestsAgentMergeApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteAgentMergeEnrollment("owner", "repo", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteAgentMergeEnrollment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteAgentMergeEnrollment("owner", "repo", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /agents/repos/owner/repo/pulls/3000000000/agent-merge");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteAgentMergeEnrollment_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteAgentMergeEnrollment("owner", "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteAgentMergeEnrollment_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubPullRequestsAgentMergeApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteAgentMergeEnrollment(value, "repo", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
