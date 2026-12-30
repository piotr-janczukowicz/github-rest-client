package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.client.GitHubCaller;
import io.github.piotr_janczukowicz.github.client.GitHubClient;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiSamples;
import io.github.piotr_janczukowicz.github.test.GitHubApiStubSupport;
import io.github.piotr_janczukowicz.test.http.StubHttpServer;
import io.github.piotr_janczukowicz.testsupport.IntegrationTest;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Map;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubCopilotContentExclusionManagementApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCopilotContentExclusionManagementApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCopilotContentExclusionManagementApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void copilotContentExclusionForOrganization_shouldReturnTheValuesByName_whenResponseIsOk() throws Exception {
        HTTP.stub(GET, "/orgs/org/copilot/content_exclusion", GitHubApiStubSupport.okJson("{\"alpha\":[\"x\"]}"));

        final Map<String, List<String>> result = call(api -> api.copilotContentExclusionForOrganization("org"));

        assertThat(result).isEqualTo(Map.of("alpha", List.of("x")));
        HTTP.verifyRequested(GET, "/orgs/org/copilot/content_exclusion");
        HTTP.verifyAbsentBody(GET, "/orgs/org/copilot/content_exclusion");
    }

    @Test
    void copilotContentExclusionForOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/copilot/content_exclusion", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotContentExclusionManagementApi, Object> request =
                api -> api.copilotContentExclusionForOrganization("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/copilot/content_exclusion");
    }

    @Test
    void setCopilotContentExclusionForOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/copilot/content_exclusion",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSetCopilotContentExclusionForOrganizationResponse.class,
                        "set-copilot-content-exclusion-for-organization-response.json")));

        final GitHubSetCopilotContentExclusionForOrganizationResponse result =
                call(api -> api.setCopilotContentExclusionForOrganization(
                        "org", Map.of("alpha", List.of(GitHubApiSamples.gitHubCopilotContentExclusionRule()))));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.setCopilotContentExclusionForOrganizationResponse());
        HTTP.verifyRequested(PUT, "/orgs/org/copilot/content_exclusion");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/copilot/content_exclusion",
                GitHubApiStubSupport.json(
                        Map.of("alpha", List.of(GitHubApiSamples.gitHubCopilotContentExclusionRule()))));
        HTTP.verifyHeader(PUT, "/orgs/org/copilot/content_exclusion", "Content-Type", "application/json");
    }

    @Test
    void setCopilotContentExclusionForOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/copilot/content_exclusion", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotContentExclusionManagementApi, Object> request =
                api -> api.setCopilotContentExclusionForOrganization(
                        "org", Map.of("alpha", List.of(GitHubApiSamples.gitHubCopilotContentExclusionRule())));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/copilot/content_exclusion");
    }

    @Test
    void copilotContentExclusionForEnterprise_shouldReturnTheValuesByName_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/copilot/content_exclusion",
                GitHubApiStubSupport.okJson("{\"alpha\":[\"x\"]}"));

        final Map<String, List<String>> result = call(api -> api.copilotContentExclusionForEnterprise("enterprise"));

        assertThat(result).isEqualTo(Map.of("alpha", List.of("x")));
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/content_exclusion");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/copilot/content_exclusion");
    }

    @Test
    void copilotContentExclusionForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/copilot/content_exclusion", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotContentExclusionManagementApi, Object> request =
                api -> api.copilotContentExclusionForEnterprise("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/copilot/content_exclusion");
    }

    @Test
    void setCopilotContentExclusionForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/copilot/content_exclusion",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSetCopilotContentExclusionForEnterpriseResponse.class,
                        "set-copilot-content-exclusion-for-enterprise-response.json")));

        final GitHubSetCopilotContentExclusionForEnterpriseResponse result =
                call(api -> api.setCopilotContentExclusionForEnterprise(
                        "enterprise",
                        Map.of("alpha", List.of(GitHubApiSamples.gitHubCopilotEnterpriseContentExclusionRule()))));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.setCopilotContentExclusionForEnterpriseResponse());
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/copilot/content_exclusion");
        HTTP.verifyBody(
                PUT,
                "/enterprises/enterprise/copilot/content_exclusion",
                GitHubApiStubSupport.json(
                        Map.of("alpha", List.of(GitHubApiSamples.gitHubCopilotEnterpriseContentExclusionRule()))));
        HTTP.verifyHeader(PUT, "/enterprises/enterprise/copilot/content_exclusion", "Content-Type", "application/json");
    }

    @Test
    void setCopilotContentExclusionForEnterprise_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/enterprises/enterprise/copilot/content_exclusion", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotContentExclusionManagementApi, Object> request =
                api -> api.setCopilotContentExclusionForEnterprise(
                        "enterprise",
                        Map.of("alpha", List.of(GitHubApiSamples.gitHubCopilotEnterpriseContentExclusionRule())));

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/copilot/content_exclusion");
    }
}
