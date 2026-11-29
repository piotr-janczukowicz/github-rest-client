package io.github.piotr_janczukowicz.github.api.metrics;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.client.HttpAcceptedPolling;
import io.github.piotr_janczukowicz.http.client.HttpComputed;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.time.Duration;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubMetricsStatisticsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubMetricsStatisticsApi api() {
        return new GitHubMetricsStatisticsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubMetricsStatisticsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getCodeFrequencyStats_shouldReturnTheResult_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "[[1]]"));

        final List<List<Integer>> result = api().getCodeFrequencyStats("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(List.of(1));
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/stats/code_frequency");
        });
    }

    @Test
    void getCodeFrequencyStats_shouldReturnNothing_whenResponseIsAccepted() throws Exception {
        when(transport.execute(any())).thenReturn(response(202, null));

        final List<List<Integer>> result = api().getCodeFrequencyStats("owner", "repo");

        assertThat(result).isEmpty();
    }

    @Test
    void getCodeFrequencyStats_shouldReturnReady_whenResponseIsOkAndPollingIsGiven() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "[[1]]"));

        final HttpComputed<List<List<Integer>>> result =
                api().getCodeFrequencyStats("owner", "repo", new HttpAcceptedPolling(1, Duration.ZERO));

        assertThat(result).isEqualTo(new HttpComputed.Ready<>(List.of(List.of(1))));
    }

    @Test
    void getCodeFrequencyStats_shouldReturnNotReady_whenResponseStaysAccepted() throws Exception {
        when(transport.execute(any())).thenReturn(response(202, null));

        final HttpComputed<List<List<Integer>>> result =
                api().getCodeFrequencyStats("owner", "repo", new HttpAcceptedPolling(1, Duration.ZERO));

        assertThat(result).isInstanceOf(HttpComputed.NotReady.class);
    }

    @Test
    void getCodeFrequencyStats_shouldRefuseNull_whenPollingIsNull() throws Exception {
        final GitHubMetricsStatisticsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCodeFrequencyStats("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("polling");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCodeFrequencyStats_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMetricsStatisticsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCodeFrequencyStats(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCommitActivityStats_shouldReturnTheResult_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubCommitActivity.class, "commit-activity.json") + "]"));

        final List<GitHubCommitActivity> result = api().getCommitActivityStats("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(MetricsCatalogFixtures.commitActivity());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/stats/commit_activity");
        });
    }

    @Test
    void getCommitActivityStats_shouldReturnNothing_whenResponseIsAccepted() throws Exception {
        when(transport.execute(any())).thenReturn(response(202, null));

        final List<GitHubCommitActivity> result = api().getCommitActivityStats("owner", "repo");

        assertThat(result).isEmpty();
    }

    @Test
    void getCommitActivityStats_shouldReturnReady_whenResponseIsOkAndPollingIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubCommitActivity.class, "commit-activity.json") + "]"));

        final HttpComputed<List<GitHubCommitActivity>> result =
                api().getCommitActivityStats("owner", "repo", new HttpAcceptedPolling(1, Duration.ZERO));

        assertThat(result).isEqualTo(new HttpComputed.Ready<>(List.of(MetricsCatalogFixtures.commitActivity())));
    }

    @Test
    void getCommitActivityStats_shouldReturnNotReady_whenResponseStaysAccepted() throws Exception {
        when(transport.execute(any())).thenReturn(response(202, null));

        final HttpComputed<List<GitHubCommitActivity>> result =
                api().getCommitActivityStats("owner", "repo", new HttpAcceptedPolling(1, Duration.ZERO));

        assertThat(result).isInstanceOf(HttpComputed.NotReady.class);
    }

    @Test
    void getCommitActivityStats_shouldRefuseNull_whenPollingIsNull() throws Exception {
        final GitHubMetricsStatisticsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCommitActivityStats("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("polling");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCommitActivityStats_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMetricsStatisticsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCommitActivityStats(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getContributorsStats_shouldReturnTheResult_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubContributorActivity.class, "contributor-activity.json")
                                + "]"));

        final List<GitHubContributorActivity> result = api().getContributorsStats("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(MetricsCatalogFixtures.contributorActivity());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/stats/contributors");
        });
    }

    @Test
    void getContributorsStats_shouldReturnNothing_whenResponseIsAccepted() throws Exception {
        when(transport.execute(any())).thenReturn(response(202, null));

        final List<GitHubContributorActivity> result = api().getContributorsStats("owner", "repo");

        assertThat(result).isEmpty();
    }

    @Test
    void getContributorsStats_shouldReturnReady_whenResponseIsOkAndPollingIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubContributorActivity.class, "contributor-activity.json")
                                + "]"));

        final HttpComputed<List<GitHubContributorActivity>> result =
                api().getContributorsStats("owner", "repo", new HttpAcceptedPolling(1, Duration.ZERO));

        assertThat(result).isEqualTo(new HttpComputed.Ready<>(List.of(MetricsCatalogFixtures.contributorActivity())));
    }

    @Test
    void getContributorsStats_shouldReturnNotReady_whenResponseStaysAccepted() throws Exception {
        when(transport.execute(any())).thenReturn(response(202, null));

        final HttpComputed<List<GitHubContributorActivity>> result =
                api().getContributorsStats("owner", "repo", new HttpAcceptedPolling(1, Duration.ZERO));

        assertThat(result).isInstanceOf(HttpComputed.NotReady.class);
    }

    @Test
    void getContributorsStats_shouldRefuseNull_whenPollingIsNull() throws Exception {
        final GitHubMetricsStatisticsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getContributorsStats("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("polling");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getContributorsStats_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMetricsStatisticsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getContributorsStats(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getParticipationStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubParticipationStats.class, "participation-stats.json")));

        final GitHubParticipationStats result = api().getParticipationStats("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(MetricsCatalogFixtures.participationStats());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/stats/participation");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getParticipationStats_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getParticipationStats("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getParticipationStats_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMetricsStatisticsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getParticipationStats(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getPunchCardStats_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "[[1]]"));

        final List<List<Integer>> result = api().getPunchCardStats("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(List.of(1));
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /repos/owner/repo/stats/punch_card");
        });
    }

    @Test
    void getPunchCardStats_shouldReturnNoItems_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        final List<List<Integer>> result = api().getPunchCardStats("owner", "repo");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getPunchCardStats_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubMetricsStatisticsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getPunchCardStats(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
