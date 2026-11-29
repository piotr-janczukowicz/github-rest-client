package io.github.piotr_janczukowicz.github.api.metrics;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.http.client.HttpAcceptedPolling;
import io.github.piotr_janczukowicz.http.client.HttpComputed;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubMetricsStatisticsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubMetricsStatisticsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubMetricsStatisticsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getCodeFrequencyStats_shouldReturnTheResult_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/stats/code_frequency", GitHubApiStubSupport.okJson("[[1]]"));

        final List<List<Integer>> result = call(api -> api.getCodeFrequencyStats("owner", "repo"));

        assertThat(result).containsExactly(List.of(1));
        HTTP.verifyRequested(GET, "/repos/owner/repo/stats/code_frequency");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/stats/code_frequency");
    }

    @Test
    void getCodeFrequencyStats_shouldReturnNothing_whenResponseIsAccepted() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/stats/code_frequency", StubHttpServer.status(202));

        final List<List<Integer>> result = call(api -> api.getCodeFrequencyStats("owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/stats/code_frequency");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/stats/code_frequency");
    }

    @Test
    void getCodeFrequencyStats_shouldReturnReady_whenResponseIsOkAndPollingIsGiven() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/stats/code_frequency", GitHubApiStubSupport.okJson("[[1]]"));

        final HttpComputed<List<List<Integer>>> result =
                call(api -> api.getCodeFrequencyStats("owner", "repo", new HttpAcceptedPolling(1, Duration.ZERO)));

        assertThat(result).isEqualTo(new HttpComputed.Ready<>(List.of(List.of(1))));
        HTTP.verifyRequested(GET, "/repos/owner/repo/stats/code_frequency");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/stats/code_frequency");
    }

    @Test
    void getCodeFrequencyStats_shouldReturnNotReady_whenResponseStaysAccepted() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/stats/code_frequency", StubHttpServer.status(202));

        final HttpComputed<List<List<Integer>>> result =
                call(api -> api.getCodeFrequencyStats("owner", "repo", new HttpAcceptedPolling(1, Duration.ZERO)));

        assertThat(result).isInstanceOf(HttpComputed.NotReady.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/stats/code_frequency");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/stats/code_frequency");
    }

    @Test
    void getCommitActivityStats_shouldReturnTheResult_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/stats/commit_activity",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubCommitActivity.class, "commit-activity.json") + "]"));

        final List<GitHubCommitActivity> result = call(api -> api.getCommitActivityStats("owner", "repo"));

        assertThat(result).containsExactly(MetricsCatalogFixtures.commitActivity());
        HTTP.verifyRequested(GET, "/repos/owner/repo/stats/commit_activity");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/stats/commit_activity");
    }

    @Test
    void getCommitActivityStats_shouldReturnNothing_whenResponseIsAccepted() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/stats/commit_activity", StubHttpServer.status(202));

        final List<GitHubCommitActivity> result = call(api -> api.getCommitActivityStats("owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/stats/commit_activity");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/stats/commit_activity");
    }

    @Test
    void getCommitActivityStats_shouldReturnReady_whenResponseIsOkAndPollingIsGiven() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/stats/commit_activity",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubCommitActivity.class, "commit-activity.json") + "]"));

        final HttpComputed<List<GitHubCommitActivity>> result =
                call(api -> api.getCommitActivityStats("owner", "repo", new HttpAcceptedPolling(1, Duration.ZERO)));

        assertThat(result).isEqualTo(new HttpComputed.Ready<>(List.of(MetricsCatalogFixtures.commitActivity())));
        HTTP.verifyRequested(GET, "/repos/owner/repo/stats/commit_activity");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/stats/commit_activity");
    }

    @Test
    void getCommitActivityStats_shouldReturnNotReady_whenResponseStaysAccepted() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/stats/commit_activity", StubHttpServer.status(202));

        final HttpComputed<List<GitHubCommitActivity>> result =
                call(api -> api.getCommitActivityStats("owner", "repo", new HttpAcceptedPolling(1, Duration.ZERO)));

        assertThat(result).isInstanceOf(HttpComputed.NotReady.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/stats/commit_activity");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/stats/commit_activity");
    }

    @Test
    void getContributorsStats_shouldReturnTheResult_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/stats/contributors",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubContributorActivity.class, "contributor-activity.json") + "]"));

        final List<GitHubContributorActivity> result = call(api -> api.getContributorsStats("owner", "repo"));

        assertThat(result).containsExactly(MetricsCatalogFixtures.contributorActivity());
        HTTP.verifyRequested(GET, "/repos/owner/repo/stats/contributors");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/stats/contributors");
    }

    @Test
    void getContributorsStats_shouldReturnNothing_whenResponseIsAccepted() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/stats/contributors", StubHttpServer.status(202));

        final List<GitHubContributorActivity> result = call(api -> api.getContributorsStats("owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/stats/contributors");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/stats/contributors");
    }

    @Test
    void getContributorsStats_shouldReturnReady_whenResponseIsOkAndPollingIsGiven() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/stats/contributors",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubContributorActivity.class, "contributor-activity.json") + "]"));

        final HttpComputed<List<GitHubContributorActivity>> result =
                call(api -> api.getContributorsStats("owner", "repo", new HttpAcceptedPolling(1, Duration.ZERO)));

        assertThat(result).isEqualTo(new HttpComputed.Ready<>(List.of(MetricsCatalogFixtures.contributorActivity())));
        HTTP.verifyRequested(GET, "/repos/owner/repo/stats/contributors");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/stats/contributors");
    }

    @Test
    void getContributorsStats_shouldReturnNotReady_whenResponseStaysAccepted() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/stats/contributors", StubHttpServer.status(202));

        final HttpComputed<List<GitHubContributorActivity>> result =
                call(api -> api.getContributorsStats("owner", "repo", new HttpAcceptedPolling(1, Duration.ZERO)));

        assertThat(result).isInstanceOf(HttpComputed.NotReady.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/stats/contributors");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/stats/contributors");
    }

    @Test
    void getParticipationStats_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/stats/participation",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubParticipationStats.class, "participation-stats.json")));

        final GitHubParticipationStats result = call(api -> api.getParticipationStats("owner", "repo"));

        assertThat(result).isEqualTo(MetricsCatalogFixtures.participationStats());
        HTTP.verifyRequested(GET, "/repos/owner/repo/stats/participation");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/stats/participation");
    }

    @Test
    void getParticipationStats_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/stats/participation", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubMetricsStatisticsApi, Object> request =
                api -> api.getParticipationStats("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/stats/participation");
    }

    @Test
    void getPunchCardStats_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/stats/punch_card", GitHubApiStubSupport.okJson("[[1]]"));

        final List<List<Integer>> result = call(api -> api.getPunchCardStats("owner", "repo"));

        assertThat(result).containsExactly(List.of(1));
        HTTP.verifyRequested(GET, "/repos/owner/repo/stats/punch_card");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/stats/punch_card");
    }

    @Test
    void getPunchCardStats_shouldReturnNoItems_whenResponseIsNoContent() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/stats/punch_card", GitHubApiStubSupport.noContent());

        final List<List<Integer>> result = call(api -> api.getPunchCardStats("owner", "repo"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/stats/punch_card");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/stats/punch_card");
    }
}
