package io.github.piotr_janczukowicz.github.api.deployments;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
class GitHubDeploymentsBranchPoliciesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubDeploymentsBranchPoliciesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubDeploymentsBranchPoliciesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubDeploymentsBranchPoliciesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubDeploymentsBranchPoliciesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listDeploymentBranchPolicies_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/repos/owner/repo/environments/environment_name/deployment-branch-policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubDeploymentBranchPoliciesPage.class, "deployment-branch-policies-page.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/repos/owner/repo/environments/environment_name/deployment-branch-policies?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubDeploymentBranchPoliciesPage.class, "deployment-branch-policies-page.json")));

        final List<GitHubDeploymentBranchPolicy> items =
                call(api -> api.listDeploymentBranchPolicies("owner", "repo", "environment_name")
                        .all());

        final List<GitHubDeploymentBranchPolicy> once =
                DeploymentsCatalogFixtures.deploymentBranchPoliciesPage().branchPolicies();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/repos/owner/repo/environments/environment_name/deployment-branch-policies", 2);
    }

    @Test
    void createDeploymentBranchPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/repos/owner/repo/environments/environment_name/deployment-branch-policies",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubDeploymentBranchPolicy.class, "deployment-branch-policy.json")));

        final GitHubDeploymentBranchPolicy result = call(api -> api.createDeploymentBranchPolicy(
                "owner", "repo", "environment_name", DeploymentsCatalogFixtures.createDeploymentBranchPolicyPayload()));

        assertThat(result).isEqualTo(DeploymentsCatalogFixtures.deploymentBranchPolicy());
        HTTP.verifyRequested(POST, "/repos/owner/repo/environments/environment_name/deployment-branch-policies");
        HTTP.verifyBody(
                POST,
                "/repos/owner/repo/environments/environment_name/deployment-branch-policies",
                GitHubApiStubSupport.json(DeploymentsCatalogFixtures.createDeploymentBranchPolicyPayload()));
        HTTP.verifyHeader(
                POST,
                "/repos/owner/repo/environments/environment_name/deployment-branch-policies",
                "Content-Type",
                "application/json");
    }

    @Test
    void createDeploymentBranchPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/repos/owner/repo/environments/environment_name/deployment-branch-policies",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDeploymentsBranchPoliciesApi, Object> request = api -> api.createDeploymentBranchPolicy(
                "owner", "repo", "environment_name", DeploymentsCatalogFixtures.createDeploymentBranchPolicyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/repos/owner/repo/environments/environment_name/deployment-branch-policies");
    }

    @Test
    void getDeploymentBranchPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubDeploymentBranchPolicy.class, "deployment-branch-policy.json")));

        final Optional<GitHubDeploymentBranchPolicy> result =
                call(api -> api.getDeploymentBranchPolicy("owner", "repo", "environment_name", 3_000_000_000L));

        assertThat(result).contains(DeploymentsCatalogFixtures.deploymentBranchPolicy());
        HTTP.verifyRequested(
                GET, "/repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000");
        HTTP.verifyAbsentBody(
                GET, "/repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000");
    }

    @Test
    void getDeploymentBranchPolicy_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000",
                GitHubApiStubSupport.notFound());

        final Optional<GitHubDeploymentBranchPolicy> result =
                call(api -> api.getDeploymentBranchPolicy("owner", "repo", "environment_name", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(
                GET, "/repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000");
    }

    @Test
    void updateDeploymentBranchPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubDeploymentBranchPolicy.class, "deployment-branch-policy.json")));

        final GitHubDeploymentBranchPolicy result = call(api -> api.updateDeploymentBranchPolicy(
                "owner",
                "repo",
                "environment_name",
                3_000_000_000L,
                DeploymentsCatalogFixtures.updateDeploymentBranchPolicyPayload()));

        assertThat(result).isEqualTo(DeploymentsCatalogFixtures.deploymentBranchPolicy());
        HTTP.verifyRequested(
                PUT, "/repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000",
                GitHubApiStubSupport.json(DeploymentsCatalogFixtures.updateDeploymentBranchPolicyPayload()));
        HTTP.verifyHeader(
                PUT,
                "/repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000",
                "Content-Type",
                "application/json");
    }

    @Test
    void updateDeploymentBranchPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDeploymentsBranchPoliciesApi, Object> request = api -> api.updateDeploymentBranchPolicy(
                "owner",
                "repo",
                "environment_name",
                3_000_000_000L,
                DeploymentsCatalogFixtures.updateDeploymentBranchPolicyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(
                PUT, "/repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000");
    }

    @Test
    void deleteDeploymentBranchPolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.deleteDeploymentBranchPolicy("owner", "repo", "environment_name", 3_000_000_000L));

        HTTP.verifyRequested(
                DELETE, "/repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000");
        HTTP.verifyAbsentBody(
                DELETE, "/repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000");
    }

    @Test
    void deleteDeploymentBranchPolicy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubDeploymentsBranchPoliciesApi> request =
                api -> api.deleteDeploymentBranchPolicy("owner", "repo", "environment_name", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(
                DELETE, "/repos/owner/repo/environments/environment_name/deployment-branch-policies/3000000000");
    }
}
