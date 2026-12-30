package io.github.piotr_janczukowicz.github.api.meta;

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
import java.time.LocalDate;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubMetaApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubMetaApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubMetaApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void root_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/", GitHubApiStubSupport.okJson(FileUtils.readString(GitHubApiRoot.class, "api-root.json")));

        final GitHubApiRoot result = call(GitHubMetaApi::root);

        assertThat(result).isEqualTo(MetaCatalogFixtures.apiRoot());
        HTTP.verifyRequested(GET, "/");
        HTTP.verifyAbsentBody(GET, "/");
    }

    @Test
    void root_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubMetaApi, Object> request = GitHubMetaApi::root;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/");
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/meta",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubApiOverview.class, "api-overview.json")));

        final GitHubApiOverview result = call(GitHubMetaApi::get);

        assertThat(result).isEqualTo(MetaCatalogFixtures.apiOverview());
        HTTP.verifyRequested(GET, "/meta");
        HTTP.verifyAbsentBody(GET, "/meta");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/meta", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubMetaApi, Object> request = GitHubMetaApi::get;

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/meta");
    }

    @Test
    void getOctocat_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/octocat", GitHubApiStubSupport.okJson("echo hi"));

        final String text = call(GitHubMetaApi::getOctocat);

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/octocat");
        HTTP.verifyNoQueryParam(GET, "/octocat", "s");
        HTTP.verifyAbsentBody(GET, "/octocat");
        HTTP.verifyHeader(GET, "/octocat", "Accept", "application/octocat-stream, */*;q=0.1");
    }

    @Test
    void getAllVersions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/versions", GitHubApiStubSupport.okJson("[\"2026-01-01\"]"));

        final List<LocalDate> result = call(GitHubMetaApi::getAllVersions);

        assertThat(result).containsExactly(LocalDate.parse("2026-01-01"));
        HTTP.verifyRequested(GET, "/versions");
        HTTP.verifyAbsentBody(GET, "/versions");
    }

    @Test
    void getZen_shouldReturnTheText_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/zen", GitHubApiStubSupport.okJson("echo hi"));

        final String text = call(GitHubMetaApi::getZen);

        assertThat(text).isEqualTo("echo hi");
        HTTP.verifyRequested(GET, "/zen");
        HTTP.verifyAbsentBody(GET, "/zen");
        HTTP.verifyHeader(GET, "/zen", "Accept", "text/plain, */*;q=0.1");
    }
}
