package io.github.piotr_janczukowicz.github.api.emojis;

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
import java.io.IOException;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubEmojisApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEmojisApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEmojisApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void get_shouldReturnTheValuesByName_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/emojis", GitHubApiStubSupport.okJson("{\"alpha\":\"x\"}"));

        final Map<String, String> result = call(GitHubEmojisApi::get);

        assertThat(result).containsOnly(Map.entry("alpha", "x"));
        HTTP.verifyRequested(GET, "/emojis");
        HTTP.verifyAbsentBody(GET, "/emojis");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/emojis", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEmojisApi, Object> request = GitHubEmojisApi::get;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/emojis");
    }
}
