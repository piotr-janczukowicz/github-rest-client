package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubCopilotModelPolicyManagementApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCopilotModelPolicyManagementApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCopilotModelPolicyManagementApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getOrganizationModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/copilot/model-policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetOrganizationModelPoliciesResponse.class,
                        "get-organization-model-policies-response.json")));

        final GitHubGetOrganizationModelPoliciesResponse result = call(api -> api.getOrganizationModelPolicies("org"));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.getOrganizationModelPoliciesResponse());
        HTTP.verifyRequested(GET, "/orgs/org/copilot/model-policies");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot/model-policies");
    }

    @Test
    void getOrganizationModelPolicies_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/copilot/model-policies", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotModelPolicyManagementApi, Object> request =
                api -> api.getOrganizationModelPolicies("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/copilot/model-policies");
    }

    @Test
    void updateOrganizationModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/copilot/model-policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubUpdateOrganizationModelPoliciesResponse.class,
                        "update-organization-model-policies-response.json")));

        final GitHubUpdateOrganizationModelPoliciesResponse result = call(api -> api.updateOrganizationModelPolicies(
                "org", CopilotCatalogFixtures.updateOrganizationModelPoliciesPayload()));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.updateOrganizationModelPoliciesResponse());
        HTTP.verifyRequested(PATCH, "/orgs/org/copilot/model-policies");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/copilot/model-policies",
                GitHubApiStubSupport.json(CopilotCatalogFixtures.updateOrganizationModelPoliciesPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/copilot/model-policies", "Content-Type", "application/json");
    }

    @Test
    void updateOrganizationModelPolicies_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/copilot/model-policies", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotModelPolicyManagementApi, Object> request =
                api -> api.updateOrganizationModelPolicies(
                        "org", CopilotCatalogFixtures.updateOrganizationModelPoliciesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/copilot/model-policies");
    }
}
