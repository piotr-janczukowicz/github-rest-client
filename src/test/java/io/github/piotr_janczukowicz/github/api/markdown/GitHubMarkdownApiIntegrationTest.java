package io.github.piotr_janczukowicz.github.api.markdown;

import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubMarkdownApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubMarkdownApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubMarkdownApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void render_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(POST, "/markdown", GitHubApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.render(MarkdownCatalogFixtures.renderMarkdownPayload()));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(POST, "/markdown");
        HTTP.verifyBody(POST, "/markdown", GitHubApiStubSupport.json(MarkdownCatalogFixtures.renderMarkdownPayload()));
        HTTP.verifyHeader(POST, "/markdown", "Content-Type", "application/json");
        HTTP.verifyHeader(POST, "/markdown", "Accept", "text/html, */*;q=0.1");
    }

    @Test
    void renderRaw_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(POST, "/markdown/raw", GitHubApiStubSupport.okJson("echo hi"));

        final String text = call(api -> api.renderRaw("text", GitHubRenderRawContentType.TEXT_PLAIN));

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(POST, "/markdown/raw");
        HTTP.verifyHeader(POST, "/markdown/raw", "Accept", "text/html, */*;q=0.1");
    }
}
