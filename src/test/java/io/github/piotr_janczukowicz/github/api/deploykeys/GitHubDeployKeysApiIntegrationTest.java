package io.github.piotr_janczukowicz.github.api.deploykeys;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubDeployKeysApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubDeployKeysApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubDeployKeysApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubDeployKeysApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubDeployKeysApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listDeployKeys_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/keys",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubDeployKey.class, "deploy-key.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/keys?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubDeployKey.class, "deploy-key.json") + "]"));

        final List<GitHubDeployKey> items =
                call(api -> api.listDeployKeys("owner", "repo").all());

        assertThat(items).containsExactly(DeployKeysCatalogFixtures.deployKey(), DeployKeysCatalogFixtures.deployKey());
        HTTP.verifyRequested(GET, "/repos/owner/repo/keys", 2);
    }

    @Test
    void createDeployKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/keys",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubDeployKey.class, "deploy-key.json")));

        final GitHubDeployKey result =
                call(api -> api.createDeployKey("owner", "repo", DeployKeysCatalogFixtures.createDeployKeyPayload()));

        assertThat(result).isEqualTo(DeployKeysCatalogFixtures.deployKey());
        HTTP.verifyRequested(POST, "/repos/owner/repo/keys");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/keys",
                GitHubApiStubSupport.json(DeployKeysCatalogFixtures.createDeployKeyPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/keys", "Content-Type", "application/json");
    }

    @Test
    void createDeployKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/keys", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDeployKeysApi, Object> request =
                api -> api.createDeployKey("owner", "repo", DeployKeysCatalogFixtures.createDeployKeyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/keys");
    }

    @Test
    void getDeployKey_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/keys/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubDeployKey.class, "deploy-key.json")));

        final Optional<GitHubDeployKey> result = call(api -> api.getDeployKey("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(DeployKeysCatalogFixtures.deployKey());
        HTTP.verifyRequested(GET, "/repos/owner/repo/keys/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/keys/3000000000");
    }

    @Test
    void getDeployKey_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/keys/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubDeployKey> result = call(api -> api.getDeployKey("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/keys/3000000000");
    }

    @Test
    void deleteDeployKey_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/keys/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteDeployKey("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/keys/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/keys/3000000000");
    }

    @Test
    void deleteDeployKey_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/keys/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubDeployKeysApi> request = api -> api.deleteDeployKey("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/keys/3000000000");
    }
}
