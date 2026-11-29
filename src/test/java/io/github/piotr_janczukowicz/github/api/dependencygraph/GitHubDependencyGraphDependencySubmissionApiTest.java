package io.github.piotr_janczukowicz.github.api.dependencygraph;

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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubDependencyGraphDependencySubmissionApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubDependencyGraphDependencySubmissionApi api() {
        return new GitHubDependencyGraphDependencySubmissionApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubDependencyGraphDependencySubmissionApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void createRepositorySnapshot_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubCreateRepositorySnapshotResponse.class,
                                "create-repository-snapshot-response.json")));

        final GitHubCreateRepositorySnapshotResponse result = api().createRepositorySnapshot(
                        "owner", "repo", DependencyGraphCatalogFixtures.createRepositorySnapshotPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(DependencyGraphCatalogFixtures.createRepositorySnapshotResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /repos/owner/repo/dependency-graph/snapshots");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"version\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createRepositorySnapshot_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createRepositorySnapshot(
                        "owner", "repo", DependencyGraphCatalogFixtures.createRepositorySnapshotPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createRepositorySnapshot_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubDependencyGraphDependencySubmissionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createRepositorySnapshot("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createRepositorySnapshot_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubDependencyGraphDependencySubmissionApi api = api();
        final GitHubCreateRepositorySnapshotPayload payload =
                DependencyGraphCatalogFixtures.createRepositorySnapshotPayload();

        final Throwable thrown = catchThrowable(() -> api.createRepositorySnapshot(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
