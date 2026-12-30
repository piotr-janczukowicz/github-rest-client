package io.github.piotr_janczukowicz.github.api.markdown;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import org.junit.jupiter.api.Test;

@UnitTest
class GitHubMarkdownApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubMarkdownApi api() {
        return new GitHubMarkdownApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubMarkdownApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void render_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String text = api().render(MarkdownCatalogFixtures.renderMarkdownPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(text).isEqualTo("echo hi");
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /markdown");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"text\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
            softly.assertThat(request.headers().get("Accept")).contains("text/html, */*;q=0.1");
        });
    }

    @Test
    void render_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubMarkdownApi api = api();

        final Throwable thrown = catchThrowable(() -> api.render(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void renderRaw_shouldReturnTheText_whenResponseIsOk() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        final String echoed = api().renderRaw("text", GitHubRenderRawContentType.TEXT_PLAIN);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(echoed).isEqualTo("echo hi");
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /markdown/raw");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEqualTo("text");
            softly.assertThat(request.headers().get("Content-Type")).contains("text/plain");
            softly.assertThat(request.headers().get("Accept")).contains("text/html, */*;q=0.1");
        });
    }

    @Test
    void renderRaw_shouldSendTheMediaType_whenTextPlainIsSelected() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        api().renderRaw("text", GitHubRenderRawContentType.TEXT_PLAIN);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(request.headers().get("Content-Type")).contains("text/plain");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEqualTo("text");
        });
    }

    @Test
    void renderRaw_shouldSendTheMediaType_whenTextXMarkdownIsSelected() throws Exception {
        when(transport.execute(any())).thenReturn(response(200, "echo hi"));

        api().renderRaw("text", GitHubRenderRawContentType.TEXT_X_MARKDOWN);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(request.headers().get("Content-Type")).contains("text/x-markdown");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEqualTo("text");
        });
    }
}
