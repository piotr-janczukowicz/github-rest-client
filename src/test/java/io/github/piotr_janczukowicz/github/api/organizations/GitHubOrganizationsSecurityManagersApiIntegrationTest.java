package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeamSimple;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubOrganizationsSecurityManagersApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOrganizationsSecurityManagersApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOrganizationsSecurityManagersApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubOrganizationsSecurityManagersApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubOrganizationsSecurityManagersApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listSecurityManagerTeams_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/security-managers",
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubTeamSimple.class, "team-simple.json") + "]"));

        final List<GitHubTeamSimple> result = call(api -> api.listSecurityManagerTeams("org"));

        assertThat(result).containsExactly(CommonCatalogFixtures.teamSimple());
        HTTP.verifyRequested(GET, "/orgs/org/security-managers");
        HTTP.verifyAbsentBody(GET, "/orgs/org/security-managers");
    }

    @Test
    void addSecurityManagerTeam_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/security-managers/teams/team_slug", GitHubApiStubSupport.noContent());

        run(api -> api.addSecurityManagerTeam("org", "team_slug"));

        HTTP.verifyRequested(PUT, "/orgs/org/security-managers/teams/team_slug");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/security-managers/teams/team_slug");
    }

    @Test
    void addSecurityManagerTeam_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/security-managers/teams/team_slug", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsSecurityManagersApi> request =
                api -> api.addSecurityManagerTeam("org", "team_slug");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/security-managers/teams/team_slug");
    }

    @Test
    void removeSecurityManagerTeam_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/security-managers/teams/team_slug", GitHubApiStubSupport.noContent());

        run(api -> api.removeSecurityManagerTeam("org", "team_slug"));

        HTTP.verifyRequested(DELETE, "/orgs/org/security-managers/teams/team_slug");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/security-managers/teams/team_slug");
    }

    @Test
    void removeSecurityManagerTeam_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/security-managers/teams/team_slug", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsSecurityManagersApi> request =
                api -> api.removeSecurityManagerTeam("org", "team_slug");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/security-managers/teams/team_slug");
    }
}
