package io.github.piotr_janczukowicz.github.api.copilot;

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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubCopilotTeamCustomizationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubCopilotTeamCustomizationsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubCopilotTeamCustomizationsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubCopilotTeamCustomizationsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubCopilotTeamCustomizationsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void getCopilotTeamCustomizations_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/teams/team_slug/copilot/customizations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubGetCopilotTeamCustomizationsResponse.class,
                        "get-copilot-team-customizations-response.json")));

        final Optional<GitHubGetCopilotTeamCustomizationsResponse> result =
                call(api -> api.getCopilotTeamCustomizations("org", "team_slug"));

        assertThat(result).contains(CopilotCatalogFixtures.getCopilotTeamCustomizationsResponse());
        HTTP.verifyRequested(GET, "/orgs/org/teams/team_slug/copilot/customizations");
        HTTP.verifyAbsentBody(GET, "/orgs/org/teams/team_slug/copilot/customizations");
    }

    @Test
    void getCopilotTeamCustomizations_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/teams/team_slug/copilot/customizations", GitHubApiStubSupport.notFound());

        final Optional<GitHubGetCopilotTeamCustomizationsResponse> result =
                call(api -> api.getCopilotTeamCustomizations("org", "team_slug"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/teams/team_slug/copilot/customizations");
    }

    @Test
    void setCopilotTeamCustomizations_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/teams/team_slug/copilot/customizations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubSetCopilotTeamCustomizationsResponse.class,
                        "set-copilot-team-customizations-response.json")));

        final GitHubSetCopilotTeamCustomizationsResponse result = call(api -> api.setCopilotTeamCustomizations(
                "org", "team_slug", CopilotCatalogFixtures.setCopilotTeamCustomizationsPayload()));

        assertThat(result).isEqualTo(CopilotCatalogFixtures.setCopilotTeamCustomizationsResponse());
        HTTP.verifyRequested(PUT, "/orgs/org/teams/team_slug/copilot/customizations");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/teams/team_slug/copilot/customizations",
                GitHubApiStubSupport.json(CopilotCatalogFixtures.setCopilotTeamCustomizationsPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/teams/team_slug/copilot/customizations", "Content-Type", "application/json");
    }

    @Test
    void setCopilotTeamCustomizations_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/teams/team_slug/copilot/customizations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubCopilotTeamCustomizationsApi, Object> request = api -> api.setCopilotTeamCustomizations(
                "org", "team_slug", CopilotCatalogFixtures.setCopilotTeamCustomizationsPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/teams/team_slug/copilot/customizations");
    }

    @Test
    void deleteCopilotTeamCustomizations_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/teams/team_slug/copilot/customizations", GitHubApiStubSupport.noContent());

        run(api -> api.deleteCopilotTeamCustomizations("org", "team_slug"));

        HTTP.verifyRequested(DELETE, "/orgs/org/teams/team_slug/copilot/customizations");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/teams/team_slug/copilot/customizations");
    }

    @Test
    void deleteCopilotTeamCustomizations_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/teams/team_slug/copilot/customizations", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubCopilotTeamCustomizationsApi> request =
                api -> api.deleteCopilotTeamCustomizations("org", "team_slug");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/teams/team_slug/copilot/customizations");
    }
}
