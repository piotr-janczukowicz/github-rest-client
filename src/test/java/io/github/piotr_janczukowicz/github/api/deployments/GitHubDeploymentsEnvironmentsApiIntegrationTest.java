package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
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
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubDeploymentsEnvironmentsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubDeploymentsEnvironmentsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubDeploymentsEnvironmentsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubDeploymentsEnvironmentsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubDeploymentsEnvironmentsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getAllEnvironments_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/environments",
                GitHubApiStubSupport.okJson(
                                FileUtils.readString(GitHubEnvironmentsPage.class, "environments-page.json"))
                        .header("Link", "<" + base + "/repos/owner/repo/environments?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubEnvironmentsPage.class, "environments-page.json")));

        final List<GitHubEnvironment> items =
                call(api -> api.getAllEnvironments("owner", "repo").all());

        final List<GitHubEnvironment> once =
                DeploymentsCatalogFixtures.environmentsPage().environments();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/environments", 2);
    }

    @Test
    void getEnvironment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/environments/environment_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubEnvironment.class, "environment.json")));

        final Optional<GitHubEnvironment> result = call(api -> api.getEnvironment("owner", "repo", "environment_name"));

        assertThat(result).contains(DeploymentsCatalogFixtures.environment());
        HTTP.verifyRequested(GET, "/repos/owner/repo/environments/environment_name");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/environments/environment_name");
    }

    @Test
    void getEnvironment_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/repos/owner/repo/environments/environment_name", GitHubApiStubSupport.notFound());

        final Optional<GitHubEnvironment> result = call(api -> api.getEnvironment("owner", "repo", "environment_name"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/repos/owner/repo/environments/environment_name");
    }

    @Test
    void createOrUpdateEnvironment_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/environments/environment_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubEnvironment.class, "environment.json")));

        final GitHubEnvironment result = call(api -> api.createOrUpdateEnvironment(
                "owner", "repo", "environment_name", DeploymentsCatalogFixtures.createOrUpdateEnvironmentPayload()));

        assertThat(result).isEqualTo(DeploymentsCatalogFixtures.environment());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/environments/environment_name");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/environments/environment_name",
                GitHubApiStubSupport.json(DeploymentsCatalogFixtures.createOrUpdateEnvironmentPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/environments/environment_name", "Content-Type", "application/json");
    }

    @Test
    void createOrUpdateEnvironment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/environments/environment_name", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDeploymentsEnvironmentsApi, Object> request = api -> api.createOrUpdateEnvironment(
                "owner", "repo", "environment_name", DeploymentsCatalogFixtures.createOrUpdateEnvironmentPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/environments/environment_name");
    }

    @Test
    void createOrUpdateEnvironmentWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/environments/environment_name",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubEnvironment.class, "environment.json")));

        final GitHubEnvironment result =
                call(api -> api.createOrUpdateEnvironment("owner", "repo", "environment_name"));

        assertThat(result).isEqualTo(DeploymentsCatalogFixtures.environment());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/environments/environment_name");
        HTTP.verifyAbsentBody(PUT, "/repos/owner/repo/environments/environment_name");
    }

    @Test
    void createOrUpdateEnvironmentWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/environments/environment_name", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDeploymentsEnvironmentsApi, Object> request =
                api -> api.createOrUpdateEnvironment("owner", "repo", "environment_name");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/environments/environment_name");
    }

    @Test
    void deleteAnEnvironment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/repos/owner/repo/environments/environment_name", GitHubApiStubSupport.noContent());

        run(api -> api.deleteAnEnvironment("owner", "repo", "environment_name"));

        HTTP.verifyRequested(DELETE, "/repos/owner/repo/environments/environment_name");
        HTTP.verifyAbsentBody(DELETE, "/repos/owner/repo/environments/environment_name");
    }

    @Test
    void deleteAnEnvironment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/repos/owner/repo/environments/environment_name", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubDeploymentsEnvironmentsApi> request =
                api -> api.deleteAnEnvironment("owner", "repo", "environment_name");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/repos/owner/repo/environments/environment_name");
    }
}
