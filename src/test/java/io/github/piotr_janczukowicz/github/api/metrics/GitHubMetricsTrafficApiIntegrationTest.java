package io.github.piotr_janczukowicz.github.api.metrics;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubMetricsTrafficApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubMetricsTrafficApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubMetricsTrafficApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getClones_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/traffic/clones",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubCloneTraffic.class, "clone-traffic.json")));

        final GitHubCloneTraffic result = call(api -> api.getClones("owner", "repo"));

        assertThat(result).isEqualTo(MetricsCatalogFixtures.cloneTraffic());
        HTTP.verifyRequested(GET, "/repos/owner/repo/traffic/clones");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/traffic/clones", "per");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/traffic/clones");
    }

    @Test
    void getClones_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/traffic/clones", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubMetricsTrafficApi, Object> request = api -> api.getClones("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/traffic/clones");
    }

    @Test
    void getTopPaths_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/traffic/popular/paths",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubContentTraffic.class, "content-traffic.json") + "]"));

        final List<GitHubContentTraffic> result = call(api -> api.getTopPaths("owner", "repo"));

        assertThat(result).containsExactly(MetricsCatalogFixtures.contentTraffic());
        HTTP.verifyRequested(GET, "/repos/owner/repo/traffic/popular/paths");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/traffic/popular/paths");
    }

    @Test
    void getTopReferrers_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/traffic/popular/referrers",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubReferrerTraffic.class, "referrer-traffic.json") + "]"));

        final List<GitHubReferrerTraffic> result = call(api -> api.getTopReferrers("owner", "repo"));

        assertThat(result).containsExactly(MetricsCatalogFixtures.referrerTraffic());
        HTTP.verifyRequested(GET, "/repos/owner/repo/traffic/popular/referrers");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/traffic/popular/referrers");
    }

    @Test
    void getViews_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/traffic/views",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubViewTraffic.class, "view-traffic.json")));

        final GitHubViewTraffic result = call(api -> api.getViews("owner", "repo"));

        assertThat(result).isEqualTo(MetricsCatalogFixtures.viewTraffic());
        HTTP.verifyRequested(GET, "/repos/owner/repo/traffic/views");
        HTTP.verifyNoQueryParam(GET, "/repos/owner/repo/traffic/views", "per");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/traffic/views");
    }

    @Test
    void getViews_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/traffic/views", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubMetricsTrafficApi, Object> request = api -> api.getViews("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/traffic/views");
    }
}
