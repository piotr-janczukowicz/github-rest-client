package io.github.piotr_janczukowicz.github.api.teams;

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
import java.util.List;
import java.util.Optional;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubTeamsTeamSyncApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubTeamsTeamSyncApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubTeamsTeamSyncApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listIdpGroupsForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/team-sync/groups",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGroupMapping.class, "group-mapping.json"))
                        .header("Link", "<" + base + "/orgs/org/team-sync/groups?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGroupMapping.class, "group-mapping.json")));

        final List<GitHubGroupMappingGroup> items =
                call(api -> api.listIdpGroupsForOrg("org").all());

        final List<GitHubGroupMappingGroup> once =
                TeamsCatalogFixtures.groupMapping().groups();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/team-sync/groups", 2);
    }

    @Test
    void listIdpGroupsInOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/teams/team_slug/team-sync/group-mappings",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGroupMapping.class, "group-mapping.json")));

        final Optional<GitHubGroupMapping> result = call(api -> api.listIdpGroupsInOrg("org", "team_slug"));

        assertThat(result).contains(TeamsCatalogFixtures.groupMapping());
        HTTP.verifyRequested(GET, "/orgs/org/teams/team_slug/team-sync/group-mappings");
        HTTP.verifyAbsentBody(GET, "/orgs/org/teams/team_slug/team-sync/group-mappings");
    }

    @Test
    void listIdpGroupsInOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/teams/team_slug/team-sync/group-mappings", GitHubApiStubSupport.notFound());

        final Optional<GitHubGroupMapping> result = call(api -> api.listIdpGroupsInOrg("org", "team_slug"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/teams/team_slug/team-sync/group-mappings");
    }

    @Test
    void createOrUpdateIdpGroupConnectionsInOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/teams/team_slug/team-sync/group-mappings",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGroupMapping.class, "group-mapping.json")));

        final GitHubGroupMapping result = call(api -> api.createOrUpdateIdpGroupConnectionsInOrg(
                "org", "team_slug", TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsInOrgPayload()));

        assertThat(result).isEqualTo(TeamsCatalogFixtures.groupMapping());
        HTTP.verifyRequested(PATCH, "/orgs/org/teams/team_slug/team-sync/group-mappings");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/teams/team_slug/team-sync/group-mappings",
                GitHubApiStubSupport.json(TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsInOrgPayload()));
        HTTP.verifyHeader(
                PATCH, "/orgs/org/teams/team_slug/team-sync/group-mappings", "Content-Type", "application/json");
    }

    @Test
    void createOrUpdateIdpGroupConnectionsInOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/teams/team_slug/team-sync/group-mappings", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubTeamsTeamSyncApi, Object> request = api -> api.createOrUpdateIdpGroupConnectionsInOrg(
                "org", "team_slug", TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsInOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/teams/team_slug/team-sync/group-mappings");
    }

    @Test
    void listIdpGroupsForLegacy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/teams/3000000000/team-sync/group-mappings",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGroupMapping.class, "group-mapping.json")));

        final Optional<GitHubGroupMapping> result = call(api -> api.listIdpGroupsForLegacy(3_000_000_000L));

        assertThat(result).contains(TeamsCatalogFixtures.groupMapping());
        HTTP.verifyRequested(GET, "/teams/3000000000/team-sync/group-mappings");
        HTTP.verifyAbsentBody(GET, "/teams/3000000000/team-sync/group-mappings");
    }

    @Test
    void listIdpGroupsForLegacy_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/teams/3000000000/team-sync/group-mappings", GitHubApiStubSupport.notFound());

        final Optional<GitHubGroupMapping> result = call(api -> api.listIdpGroupsForLegacy(3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/teams/3000000000/team-sync/group-mappings");
    }

    @Test
    void createOrUpdateIdpGroupConnectionsLegacy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/teams/3000000000/team-sync/group-mappings",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubGroupMapping.class, "group-mapping.json")));

        final GitHubGroupMapping result = call(api -> api.createOrUpdateIdpGroupConnectionsLegacy(
                3_000_000_000L, TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsLegacyPayload()));

        assertThat(result).isEqualTo(TeamsCatalogFixtures.groupMapping());
        HTTP.verifyRequested(PATCH, "/teams/3000000000/team-sync/group-mappings");
        HTTP.verifyBody(
                PATCH,
                "/teams/3000000000/team-sync/group-mappings",
                GitHubApiStubSupport.json(TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsLegacyPayload()));
        HTTP.verifyHeader(PATCH, "/teams/3000000000/team-sync/group-mappings", "Content-Type", "application/json");
    }

    @Test
    void createOrUpdateIdpGroupConnectionsLegacy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/teams/3000000000/team-sync/group-mappings", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubTeamsTeamSyncApi, Object> request = api -> api.createOrUpdateIdpGroupConnectionsLegacy(
                3_000_000_000L, TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsLegacyPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/teams/3000000000/team-sync/group-mappings");
    }
}
