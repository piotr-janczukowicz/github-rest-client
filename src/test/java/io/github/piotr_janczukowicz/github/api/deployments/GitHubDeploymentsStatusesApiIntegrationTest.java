package io.github.piotr_janczukowicz.github.api.deployments;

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
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubDeploymentsStatusesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubDeploymentsStatusesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubDeploymentsStatusesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listDeploymentStatuses_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/deployments/3000000000/statuses",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubDeploymentStatus.class, "deployment-status.json") + "]")
                        .header(
                                "Link",
                                "<" + base + "/repos/owner/repo/deployments/3000000000/statuses?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubDeploymentStatus.class, "deployment-status.json") + "]"));

        final List<GitHubDeploymentStatus> items = call(api ->
                api.listDeploymentStatuses("owner", "repo", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        DeploymentsCatalogFixtures.deploymentStatus(), DeploymentsCatalogFixtures.deploymentStatus());
        HTTP.verifyRequested(GET, "/repos/owner/repo/deployments/3000000000/statuses", 2);
    }

    @Test
    void createDeploymentStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/deployments/3000000000/statuses",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubDeploymentStatus.class, "deployment-status.json")));

        final GitHubDeploymentStatus result = call(api -> api.createDeploymentStatus(
                "owner", "repo", 3_000_000_000L, DeploymentsCatalogFixtures.createDeploymentStatusPayload()));

        assertThat(result).isEqualTo(DeploymentsCatalogFixtures.deploymentStatus());
        HTTP.verifyRequested(POST, "/repos/owner/repo/deployments/3000000000/statuses");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/deployments/3000000000/statuses",
                GitHubApiStubSupport.json(DeploymentsCatalogFixtures.createDeploymentStatusPayload()));
        HTTP.verifyHeader(
                POST, "/repos/owner/repo/deployments/3000000000/statuses", "Content-Type", "application/json");
    }

    @Test
    void createDeploymentStatus_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/repos/owner/repo/deployments/3000000000/statuses", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDeploymentsStatusesApi, Object> request = api -> api.createDeploymentStatus(
                "owner", "repo", 3_000_000_000L, DeploymentsCatalogFixtures.createDeploymentStatusPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/deployments/3000000000/statuses");
    }

    @Test
    void getDeploymentStatus_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/deployments/3000000000/statuses/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubDeploymentStatus.class, "deployment-status.json")));

        final Optional<GitHubDeploymentStatus> result =
                call(api -> api.getDeploymentStatus("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).contains(DeploymentsCatalogFixtures.deploymentStatus());
        HTTP.verifyRequested(GET, "/repos/owner/repo/deployments/3000000000/statuses/3000000000");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/deployments/3000000000/statuses/3000000000");
    }

    @Test
    void getDeploymentStatus_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/deployments/3000000000/statuses/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubDeploymentStatus> result =
                call(api -> api.getDeploymentStatus("owner", "repo", 3_000_000_000L, 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/deployments/3000000000/statuses/3000000000");
    }
}
