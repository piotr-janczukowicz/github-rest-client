package io.github.piotr_janczukowicz.github.api.dependabot;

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
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubDependabotRunnerSettingsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubDependabotRunnerSettingsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubDependabotRunnerSettingsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getRepositoryRunnerSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/repos/owner/repo/dependabot/runner-settings",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubDependabotRunnerSettings.class, "dependabot-runner-settings.json")));

        final GitHubDependabotRunnerSettings result = call(api -> api.getRepositoryRunnerSettings("owner", "repo"));

        assertThat(result).isEqualTo(DependabotCatalogFixtures.dependabotRunnerSettings());
        HTTP.verifyRequested(GET, "/repos/owner/repo/dependabot/runner-settings");
        HTTP.verifyAbsentBody(GET, "/repos/owner/repo/dependabot/runner-settings");
    }

    @Test
    void getRepositoryRunnerSettings_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/repos/owner/repo/dependabot/runner-settings", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDependabotRunnerSettingsApi, Object> request =
                api -> api.getRepositoryRunnerSettings("owner", "repo");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/repos/owner/repo/dependabot/runner-settings");
    }

    @Test
    void setRepositoryRunnerSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/repos/owner/repo/dependabot/runner-settings",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubDependabotRunnerSettings.class, "dependabot-runner-settings.json")));

        final GitHubDependabotRunnerSettings result = call(api -> api.setRepositoryRunnerSettings(
                "owner", "repo", DependabotCatalogFixtures.setRepositoryRunnerSettingsPayload()));

        assertThat(result).isEqualTo(DependabotCatalogFixtures.dependabotRunnerSettings());
        HTTP.verifyRequested(PUT, "/repos/owner/repo/dependabot/runner-settings");
        HTTP.verifyBody(
                PUT,
                "/repos/owner/repo/dependabot/runner-settings",
                GitHubApiStubSupport.json(DependabotCatalogFixtures.setRepositoryRunnerSettingsPayload()));
        HTTP.verifyHeader(PUT, "/repos/owner/repo/dependabot/runner-settings", "Content-Type", "application/json");
    }

    @Test
    void setRepositoryRunnerSettings_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/repos/owner/repo/dependabot/runner-settings", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubDependabotRunnerSettingsApi, Object> request = api -> api.setRepositoryRunnerSettings(
                "owner", "repo", DependabotCatalogFixtures.setRepositoryRunnerSettingsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/repos/owner/repo/dependabot/runner-settings");
    }
}
