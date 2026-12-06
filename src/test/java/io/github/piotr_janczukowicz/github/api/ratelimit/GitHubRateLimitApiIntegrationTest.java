package io.github.piotr_janczukowicz.github.api.ratelimit;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubRateLimitApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubRateLimitApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubRateLimitApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/rate_limit",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubRateLimitOverview.class, "rate-limit-overview.json")));

        final Optional<GitHubRateLimitOverview> result = call(GitHubRateLimitApi::get);

        assertThat(result).contains(RateLimitCatalogFixtures.rateLimitOverview());
        HTTP.verifyRequested(GET, "/rate_limit");
        HTTP.verifyAbsentBody(GET, "/rate_limit");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/rate_limit", GitHubApiStubSupport.notFound());

        final Optional<GitHubRateLimitOverview> result = call(GitHubRateLimitApi::get);

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/rate_limit");
    }
}
