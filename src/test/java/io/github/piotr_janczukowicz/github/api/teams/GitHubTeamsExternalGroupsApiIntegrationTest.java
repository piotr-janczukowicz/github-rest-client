package io.github.piotr_janczukowicz.github.api.teams;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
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
class GitHubTeamsExternalGroupsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubTeamsExternalGroupsApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubTeamsExternalGroupsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubTeamsExternalGroupsApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubTeamsExternalGroupsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void externalIdpGroupInfoForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/external-group/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubExternalGroup.class, "external-group.json")));

        final Optional<GitHubExternalGroup> result = call(api -> api.externalIdpGroupInfoForOrg("org", 3_000_000_000L));

        assertThat(result).contains(TeamsCatalogFixtures.externalGroup());
        HTTP.verifyRequested(GET, "/orgs/org/external-group/3000000000");
        HTTP.verifyNoQueryParam(GET, "/orgs/org/external-group/3000000000", "per_page");
        HTTP.verifyNoQueryParam(GET, "/orgs/org/external-group/3000000000", "page");
        HTTP.verifyAbsentBody(GET, "/orgs/org/external-group/3000000000");
    }

    @Test
    void externalIdpGroupInfoForOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/external-group/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubExternalGroup> result = call(api -> api.externalIdpGroupInfoForOrg("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/external-group/3000000000");
    }

    @Test
    void listExternalIdpGroupsForOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/external-groups",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubExternalGroups.class, "external-groups.json"))
                        .header("Link", "<" + base + "/orgs/org/external-groups?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubExternalGroups.class, "external-groups.json")));

        final List<GitHubExternalGroupsGroup> items =
                call(api -> api.listExternalIdpGroupsForOrg("org").all());

        final List<GitHubExternalGroupsGroup> once =
                TeamsCatalogFixtures.externalGroups().groups();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/external-groups", 2);
    }

    @Test
    void listLinkedExternalIdpGroupsToTeamForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/teams/team_slug/external-groups",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubExternalGroups.class, "external-groups.json")));

        final Optional<GitHubExternalGroups> result =
                call(api -> api.listLinkedExternalIdpGroupsToTeamForOrg("org", "team_slug"));

        assertThat(result).contains(TeamsCatalogFixtures.externalGroups());
        HTTP.verifyRequested(GET, "/orgs/org/teams/team_slug/external-groups");
        HTTP.verifyAbsentBody(GET, "/orgs/org/teams/team_slug/external-groups");
    }

    @Test
    void listLinkedExternalIdpGroupsToTeamForOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/teams/team_slug/external-groups", GitHubApiStubSupport.notFound());

        final Optional<GitHubExternalGroups> result =
                call(api -> api.listLinkedExternalIdpGroupsToTeamForOrg("org", "team_slug"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/teams/team_slug/external-groups");
    }

    @Test
    void linkExternalIdpGroupToTeamForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/teams/team_slug/external-groups",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubExternalGroup.class, "external-group.json")));

        final GitHubExternalGroup result = call(api -> api.linkExternalIdpGroupToTeamForOrg(
                "org", "team_slug", TeamsCatalogFixtures.linkExternalIdpGroupToTeamForOrgPayload()));

        assertThat(result).isEqualTo(TeamsCatalogFixtures.externalGroup());
        HTTP.verifyRequested(PATCH, "/orgs/org/teams/team_slug/external-groups");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/teams/team_slug/external-groups",
                GitHubApiStubSupport.json(TeamsCatalogFixtures.linkExternalIdpGroupToTeamForOrgPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/teams/team_slug/external-groups", "Content-Type", "application/json");
    }

    @Test
    void linkExternalIdpGroupToTeamForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/teams/team_slug/external-groups", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubTeamsExternalGroupsApi, Object> request = api -> api.linkExternalIdpGroupToTeamForOrg(
                "org", "team_slug", TeamsCatalogFixtures.linkExternalIdpGroupToTeamForOrgPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/teams/team_slug/external-groups");
    }

    @Test
    void unlinkExternalIdpGroupFromTeamForOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/teams/team_slug/external-groups", GitHubApiStubSupport.noContent());

        run(api -> api.unlinkExternalIdpGroupFromTeamForOrg("org", "team_slug"));

        HTTP.verifyRequested(DELETE, "/orgs/org/teams/team_slug/external-groups");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/teams/team_slug/external-groups");
    }

    @Test
    void unlinkExternalIdpGroupFromTeamForOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/teams/team_slug/external-groups", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubTeamsExternalGroupsApi> request =
                api -> api.unlinkExternalIdpGroupFromTeamForOrg("org", "team_slug");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/teams/team_slug/external-groups");
    }
}
