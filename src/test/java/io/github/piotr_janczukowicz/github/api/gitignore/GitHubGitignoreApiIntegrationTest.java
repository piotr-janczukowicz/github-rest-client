package io.github.piotr_janczukowicz.github.api.gitignore;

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
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubGitignoreApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubGitignoreApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubGitignoreApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getAllTemplates_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/gitignore/templates", GitHubApiStubSupport.okJson("[\"x\"]"));

        final List<String> result = call(GitHubGitignoreApi::getAllTemplates);

        assertThat(result).containsExactly("x");
        HTTP.verifyRequested(GET, "/gitignore/templates");
        HTTP.verifyAbsentBody(GET, "/gitignore/templates");
    }

    @Test
    void getTemplate_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/gitignore/templates/name",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubGitignoreTemplate.class, "gitignore-template.json")));

        final Optional<GitHubGitignoreTemplate> result = call(api -> api.getTemplate("name"));

        assertThat(result).contains(GitignoreCatalogFixtures.gitignoreTemplate());
        HTTP.verifyRequested(GET, "/gitignore/templates/name");
        HTTP.verifyAbsentBody(GET, "/gitignore/templates/name");
    }

    @Test
    void getTemplate_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/gitignore/templates/name", GitHubApiStubSupport.notFound());

        final Optional<GitHubGitignoreTemplate> result = call(api -> api.getTemplate("name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/gitignore/templates/name");
    }
}
