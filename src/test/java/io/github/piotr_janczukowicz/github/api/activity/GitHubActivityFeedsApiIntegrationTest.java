package io.github.piotr_janczukowicz.github.api.activity;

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
class GitHubActivityFeedsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubActivityFeedsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubActivityFeedsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getFeeds_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/feeds", GitHubApiStubSupport.okJson(FileUtils.readString(GitHubFeed.class, "feed.json")));

        final GitHubFeed result = call(GitHubActivityFeedsApi::getFeeds);

        assertThat(result).isEqualTo(ActivityCatalogFixtures.feed());
        HTTP.verifyRequested(GET, "/feeds");
        HTTP.verifyAbsentBody(GET, "/feeds");
    }

    @Test
    void getFeeds_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/feeds", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubActivityFeedsApi, Object> request = GitHubActivityFeedsApi::getFeeds;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/feeds");
    }
}
