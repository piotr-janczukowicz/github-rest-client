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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubMetricsCommunityApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubMetricsCommunityApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubMetricsCommunityApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getCommunityProfileMetrics_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/community/profile",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubCommunityProfile.class, "community-profile.json")));

        final GitHubCommunityProfile result = call(api -> api.getCommunityProfileMetrics("owner", "repo"));

        assertThat(result).isEqualTo(MetricsCatalogFixtures.communityProfile());
        HTTP.verifyRequested(GET, "/repos/owner/repo/community/profile");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/community/profile");
    }

    @Test
    void getCommunityProfileMetrics_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/community/profile", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubMetricsCommunityApi, Object> request =
                api -> api.getCommunityProfileMetrics("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/community/profile");
    }
}
