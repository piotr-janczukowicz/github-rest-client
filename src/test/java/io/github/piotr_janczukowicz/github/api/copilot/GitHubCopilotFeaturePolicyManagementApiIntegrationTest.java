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
class GitHubCopilotFeaturePolicyManagementApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCopilotFeaturePolicyManagementApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCopilotFeaturePolicyManagementApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getOrganizationFeaturePolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/copilot/feature-policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetOrganizationFeaturePoliciesResponse.class,
                        "get-organization-feature-policies-response.json")));

        final GitHubGetOrganizationFeaturePoliciesResponse result =
                call(api -> api.getOrganizationFeaturePolicies("org"));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.getOrganizationFeaturePoliciesResponse());
        HTTP.verifyRequested(GET, "/orgs/org/copilot/feature-policies");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot/feature-policies");
    }

    @Test
    void getOrganizationFeaturePolicies_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/copilot/feature-policies", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotFeaturePolicyManagementApi, Object> request =
                api -> api.getOrganizationFeaturePolicies("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/copilot/feature-policies");
    }

    @Test
    void updateOrganizationFeaturePolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/copilot/feature-policies",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubUpdateOrganizationFeaturePoliciesResponse.class,
                        "update-organization-feature-policies-response.json")));

        final GitHubUpdateOrganizationFeaturePoliciesResponse result =
                call(api -> api.updateOrganizationFeaturePolicies(
                        "org", CopilotCatalogFixtures.updateOrganizationFeaturePoliciesPayload()));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.updateOrganizationFeaturePoliciesResponse());
        HTTP.verifyRequested(PATCH, "/orgs/org/copilot/feature-policies");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/copilot/feature-policies",
                GitHubApiStubSupport.json(CopilotCatalogFixtures.updateOrganizationFeaturePoliciesPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/copilot/feature-policies", "Content-Type", "application/json");
    }

    @Test
    void updateOrganizationFeaturePolicies_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/copilot/feature-policies", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotFeaturePolicyManagementApi, Object> request =
                api -> api.updateOrganizationFeaturePolicies(
                        "org", CopilotCatalogFixtures.updateOrganizationFeaturePoliciesPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/copilot/feature-policies");
    }
}
