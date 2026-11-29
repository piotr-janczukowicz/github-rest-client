package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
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
class GitHubCopilotCloudAgentManagementApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCopilotCloudAgentManagementApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCopilotCloudAgentManagementApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getCopilotCloudAgentConfiguration_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/copilot/cloud-agent/configuration",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetCopilotCloudAgentConfigurationResponse.class,
                        "get-copilot-cloud-agent-configuration-response.json")));

        final GitHubGetCopilotCloudAgentConfigurationResponse result =
                call(api -> api.getCopilotCloudAgentConfiguration("owner", "repo"));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.getCopilotCloudAgentConfigurationResponse());
        HTTP.verifyRequested(GET, "/repos/owner/repo/copilot/cloud-agent/configuration");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/copilot/cloud-agent/configuration");
    }

    @Test
    void getCopilotCloudAgentConfiguration_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/copilot/cloud-agent/configuration", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotCloudAgentManagementApi, Object> request =
                api -> api.getCopilotCloudAgentConfiguration("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/copilot/cloud-agent/configuration");
    }
}
