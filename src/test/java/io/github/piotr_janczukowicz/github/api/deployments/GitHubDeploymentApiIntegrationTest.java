package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubDeployment;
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
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubDeploymentApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubDeploymentApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubDeploymentApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubDeploymentApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubDeploymentApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listDeployments_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/deployments",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubDeployment.class, "deployment.json") + "]")
                        .header("Link", "<" + base + "/repos/owner/repo/deployments?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubDeployment.class, "deployment.json") + "]"));

        final List<GitHubDeployment> items =
                call(api -> api.listDeployments("owner", "repo").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.deployment(), CommonCatalogFixtures.deployment());
        HTTP.verifyRequested(GET, "/repos/owner/repo/deployments", 2);
    }

    @Test
    void createDeployment_shouldReturnCreated_whenTheStatusIs201() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/deployments",
                StubHttpServer.status(201)
                        .header("Content-Type", "application/json")
                        .body((FileUtils.readString(GitHubDeployment.class, "deployment.json"))
                                .getBytes(StandardCharsets.UTF_8)));

        final GitHubCreateDeploymentResult result = call(
                api -> api.createDeployment("owner", "repo", DeploymentsCatalogFixtures.createDeploymentPayload()));

        assertThat(result).isEqualTo(new GitHubCreateDeploymentResult.Created(CommonCatalogFixtures.deployment()));
        HTTP.verifyRequested(POST, "/repos/owner/repo/deployments");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/deployments",
                GitHubApiStubSupport.json(DeploymentsCatalogFixtures.createDeploymentPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/deployments", "Content-Type", "application/json");
    }

    @Test
    void createDeployment_shouldReturnAccepted_whenTheStatusIs202() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/deployments",
                StubHttpServer.status(202)
                        .header("Content-Type", "application/json")
                        .body((FileUtils.readString(
                                        GitHubDeploymentMergedBranch.class, "deployment-merged-branch.json"))
                                .getBytes(StandardCharsets.UTF_8)));

        final GitHubCreateDeploymentResult result = call(
                api -> api.createDeployment("owner", "repo", DeploymentsCatalogFixtures.createDeploymentPayload()));

        assertThat(result)
                .isEqualTo(
                        new GitHubCreateDeploymentResult.Accepted(DeploymentsCatalogFixtures.deploymentMergedBranch()));
        HTTP.verifyRequested(POST, "/repos/owner/repo/deployments");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/deployments",
                GitHubApiStubSupport.json(DeploymentsCatalogFixtures.createDeploymentPayload()));
        HTTP.verifyHeader(POST, "/repos/owner/repo/deployments", "Content-Type", "application/json");
    }

    @Test
    void createDeployment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/deployments", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDeploymentApi, Object> request =
                api -> api.createDeployment("owner", "repo", DeploymentsCatalogFixtures.createDeploymentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/deployments");
    }

    @Test
    void getDeployment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/deployments/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubDeployment.class, "deployment.json")));

        final Optional<GitHubDeployment> result = call(api -> api.getDeployment("owner", "repo", 3_000_000_000L));

        assertThat(result).contains(CommonCatalogFixtures.deployment());
        HTTP.verifyRequested(GET, "/repos/owner/repo/deployments/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/deployments/3000000000");
    }

    @Test
    void getDeployment_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/deployments/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubDeployment> result = call(api -> api.getDeployment("owner", "repo", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/deployments/3000000000");
    }

    @Test
    void deleteDeployment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/deployments/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteDeployment("owner", "repo", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/deployments/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/deployments/3000000000");
    }

    @Test
    void deleteDeployment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/deployments/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubDeploymentApi> request = api -> api.deleteDeployment("owner", "repo", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/deployments/3000000000");
    }
}
