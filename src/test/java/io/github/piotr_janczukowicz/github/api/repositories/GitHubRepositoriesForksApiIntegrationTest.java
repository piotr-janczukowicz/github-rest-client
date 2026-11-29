package io.github.piotr_janczukowicz.github.api.repositories;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubFullRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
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
class GitHubRepositoriesForksApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubRepositoriesForksApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubRepositoriesForksApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listForks_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/forks",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/forks?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubMinimalRepository.class, "minimal-repository.json") + "]"));

        final List<GitHubMinimalRepository> items =
                call(api -> api.listForks("owner", "repo").all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.minimalRepository(), CommonCatalogFixtures.minimalRepository());
        HTTP.verifyRequested(GET, "/repos/owner/repo/forks", 2);
    }

    @Test
    void createFork_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/forks",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubFullRepository.class, "full-repository.json")));

        final GitHubFullRepository result =
                call(api -> api.createFork("owner", "repo", RepositoriesCatalogFixtures.createForkPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.fullRepository());
        HTTP.verifyRequested(POST, "/repos/owner/repo/forks");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/forks",
                GitHubApiStubSupport.json(RepositoriesCatalogFixtures.createForkPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/forks", "Content-Type", "application/json");
    }

    @Test
    void createFork_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/forks", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoriesForksApi, Object> request =
                api -> api.createFork("owner", "repo", RepositoriesCatalogFixtures.createForkPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/forks");
    }

    @Test
    void createForkWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/forks",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubFullRepository.class, "full-repository.json")));

        final GitHubFullRepository result = call(api -> api.createFork("owner", "repo"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.fullRepository());
        HTTP.verifyRequested(POST, "/repos/owner/repo/forks");
        HTTP.verifyAbsentBody(POST, "/repos/owner/repo/forks");
    }

    @Test
    void createForkWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/forks", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubRepositoriesForksApi, Object> request = api -> api.createFork("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/forks");
    }
}
