package io.github.piotr_janczukowicz.github.api.teams;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationInvitation;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubTeamsMembersApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubTeamsMembersApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubTeamsMembersApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubTeamsMembersApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubTeamsMembersApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listPendingInvitationsInOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/teams/team_slug/invitations",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubOrganizationInvitation.class, "organization-invitation.json")
                                + "]")
                        .header("Link", "<" + base + "/orgs/org/teams/team_slug/invitations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubOrganizationInvitation.class, "organization-invitation.json")
                                + "]"));

        final List<GitHubOrganizationInvitation> items =
                call(api -> api.listPendingInvitationsInOrg("org", "team_slug").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.organizationInvitation(), CommonCatalogFixtures.organizationInvitation());
        HTTP.verifyRequested(GET, "/orgs/org/teams/team_slug/invitations", 2);
    }

    @Test
    void listMembersInOrg_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/teams/team_slug/members",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubTeamMember.class, "team-member.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/teams/team_slug/members?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubTeamMember.class, "team-member.json") + "]"));

        final List<GitHubTeamMember> items =
                call(api -> api.listMembersInOrg("org", "team_slug").all());

        assertThat(items).containsExactly(TeamsCatalogFixtures.teamMember(), TeamsCatalogFixtures.teamMember());
        HTTP.verifyRequested(GET, "/orgs/org/teams/team_slug/members", 2);
    }

    @Test
    void getMembershipForUserInOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/teams/team_slug/memberships/username",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubTeamMembership.class, "team-membership.json")));

        final Optional<GitHubTeamMembership> result =
                call(api -> api.getMembershipForUserInOrg("org", "team_slug", "username"));

        assertThat(result).contains(TeamsCatalogFixtures.teamMembership());
        HTTP.verifyRequested(GET, "/orgs/org/teams/team_slug/memberships/username");
        HTTP.verifyAbsentBody(GET, "/orgs/org/teams/team_slug/memberships/username");
    }

    @Test
    void getMembershipForUserInOrg_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/teams/team_slug/memberships/username", GitHubApiStubSupport.notFound());

        final Optional<GitHubTeamMembership> result =
                call(api -> api.getMembershipForUserInOrg("org", "team_slug", "username"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/teams/team_slug/memberships/username");
    }

    @Test
    void addOrUpdateMembershipForUserInOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/teams/team_slug/memberships/username",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubTeamMembership.class, "team-membership.json")));

        final GitHubTeamMembership result = call(api -> api.addOrUpdateMembershipForUserInOrg(
                "org", "team_slug", "username", TeamsCatalogFixtures.upsertTeamMembershipPayload()));

        assertThat(result).isEqualTo(TeamsCatalogFixtures.teamMembership());
        HTTP.verifyRequested(PUT, "/orgs/org/teams/team_slug/memberships/username");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/teams/team_slug/memberships/username",
                GitHubApiStubSupport.json(TeamsCatalogFixtures.upsertTeamMembershipPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/teams/team_slug/memberships/username", "Content-Type", "application/json");
    }

    @Test
    void addOrUpdateMembershipForUserInOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/teams/team_slug/memberships/username", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubTeamsMembersApi, Object> request = api -> api.addOrUpdateMembershipForUserInOrg(
                "org", "team_slug", "username", TeamsCatalogFixtures.upsertTeamMembershipPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/teams/team_slug/memberships/username");
    }

    @Test
    void addOrUpdateMembershipForUserInOrgWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/teams/team_slug/memberships/username",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubTeamMembership.class, "team-membership.json")));

        final GitHubTeamMembership result =
                call(api -> api.addOrUpdateMembershipForUserInOrg("org", "team_slug", "username"));

        assertThat(result).isEqualTo(TeamsCatalogFixtures.teamMembership());
        HTTP.verifyRequested(PUT, "/orgs/org/teams/team_slug/memberships/username");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/teams/team_slug/memberships/username");
    }

    @Test
    void addOrUpdateMembershipForUserInOrgWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/teams/team_slug/memberships/username", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubTeamsMembersApi, Object> request =
                api -> api.addOrUpdateMembershipForUserInOrg("org", "team_slug", "username");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/teams/team_slug/memberships/username");
    }

    @Test
    void removeMembershipForUserInOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/teams/team_slug/memberships/username", GitHubApiStubSupport.noContent());

        run(api -> api.removeMembershipForUserInOrg("org", "team_slug", "username"));

        HTTP.verifyRequested(DELETE, "/orgs/org/teams/team_slug/memberships/username");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/teams/team_slug/memberships/username");
    }

    @Test
    void removeMembershipForUserInOrg_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/teams/team_slug/memberships/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubTeamsMembersApi> request =
                api -> api.removeMembershipForUserInOrg("org", "team_slug", "username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/teams/team_slug/memberships/username");
    }

    @Test
    void listPendingInvitationsLegacy_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/teams/3000000000/invitations",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubOrganizationInvitation.class, "organization-invitation.json")
                                + "]")
                        .header("Link", "<" + base + "/teams/3000000000/invitations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubOrganizationInvitation.class, "organization-invitation.json")
                                + "]"));

        final List<GitHubOrganizationInvitation> items =
                call(api -> api.listPendingInvitationsLegacy(3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.organizationInvitation(), CommonCatalogFixtures.organizationInvitation());
        HTTP.verifyRequested(GET, "/teams/3000000000/invitations", 2);
    }

    @Test
    void listMembersLegacy_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/teams/3000000000/members",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubTeamMember.class, "team-member.json") + "]")
                        .header("Link", "<" + base + "/teams/3000000000/members?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubTeamMember.class, "team-member.json") + "]"));

        final List<GitHubTeamMember> items =
                call(api -> api.listMembersLegacy(3_000_000_000L).all());

        assertThat(items).containsExactly(TeamsCatalogFixtures.teamMember(), TeamsCatalogFixtures.teamMember());
        HTTP.verifyRequested(GET, "/teams/3000000000/members", 2);
    }

    @Test
    void getMemberLegacy_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(GET, "/teams/3000000000/members/username", 200);

        final boolean exists = call(api -> api.getMemberLegacy(3_000_000_000L, "username"));

        assertThat(exists).isTrue();
    }

    @Test
    void addMemberLegacy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/teams/3000000000/members/username", GitHubApiStubSupport.noContent());

        run(api -> api.addMemberLegacy(3_000_000_000L, "username"));

        HTTP.verifyRequested(PUT, "/teams/3000000000/members/username");
        HTTP.verifyAbsentBody(PUT, "/teams/3000000000/members/username");
    }

    @Test
    void addMemberLegacy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/teams/3000000000/members/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubTeamsMembersApi> request = api -> api.addMemberLegacy(3_000_000_000L, "username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/teams/3000000000/members/username");
    }

    @Test
    void removeMemberLegacy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/teams/3000000000/members/username", GitHubApiStubSupport.noContent());

        run(api -> api.removeMemberLegacy(3_000_000_000L, "username"));

        HTTP.verifyRequested(DELETE, "/teams/3000000000/members/username");
        HTTP.verifyAbsentBody(DELETE, "/teams/3000000000/members/username");
    }

    @Test
    void removeMemberLegacy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/teams/3000000000/members/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubTeamsMembersApi> request = api -> api.removeMemberLegacy(3_000_000_000L, "username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/teams/3000000000/members/username");
    }

    @Test
    void getMembershipForUserLegacy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/teams/3000000000/memberships/username",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubTeamMembership.class, "team-membership.json")));

        final Optional<GitHubTeamMembership> result =
                call(api -> api.getMembershipForUserLegacy(3_000_000_000L, "username"));

        assertThat(result).contains(TeamsCatalogFixtures.teamMembership());
        HTTP.verifyRequested(GET, "/teams/3000000000/memberships/username");
        HTTP.verifyAbsentBody(GET, "/teams/3000000000/memberships/username");
    }

    @Test
    void getMembershipForUserLegacy_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/teams/3000000000/memberships/username", GitHubApiStubSupport.notFound());

        final Optional<GitHubTeamMembership> result =
                call(api -> api.getMembershipForUserLegacy(3_000_000_000L, "username"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/teams/3000000000/memberships/username");
    }

    @Test
    void addOrUpdateMembershipForUserLegacy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/teams/3000000000/memberships/username",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubTeamMembership.class, "team-membership.json")));

        final GitHubTeamMembership result = call(api -> api.addOrUpdateMembershipForUserLegacy(
                3_000_000_000L, "username", TeamsCatalogFixtures.upsertTeamMembershipPayload()));

        assertThat(result).isEqualTo(TeamsCatalogFixtures.teamMembership());
        HTTP.verifyRequested(PUT, "/teams/3000000000/memberships/username");
        HTTP.verifyBody(
                PUT,
                "/teams/3000000000/memberships/username",
                GitHubApiStubSupport.json(TeamsCatalogFixtures.upsertTeamMembershipPayload()));
        HTTP.verifyHeader(PUT, "/teams/3000000000/memberships/username", "Content-Type", "application/json");
    }

    @Test
    void addOrUpdateMembershipForUserLegacy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/teams/3000000000/memberships/username", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubTeamsMembersApi, Object> request = api -> api.addOrUpdateMembershipForUserLegacy(
                3_000_000_000L, "username", TeamsCatalogFixtures.upsertTeamMembershipPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/teams/3000000000/memberships/username");
    }

    @Test
    void addOrUpdateMembershipForUserLegacyWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/teams/3000000000/memberships/username",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubTeamMembership.class, "team-membership.json")));

        final GitHubTeamMembership result =
                call(api -> api.addOrUpdateMembershipForUserLegacy(3_000_000_000L, "username"));

        assertThat(result).isEqualTo(TeamsCatalogFixtures.teamMembership());
        HTTP.verifyRequested(PUT, "/teams/3000000000/memberships/username");
        HTTP.verifyAbsentBody(PUT, "/teams/3000000000/memberships/username");
    }

    @Test
    void addOrUpdateMembershipForUserLegacyWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/teams/3000000000/memberships/username", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubTeamsMembersApi, Object> request =
                api -> api.addOrUpdateMembershipForUserLegacy(3_000_000_000L, "username");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/teams/3000000000/memberships/username");
    }

    @Test
    void removeMembershipForUserLegacy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/teams/3000000000/memberships/username", GitHubApiStubSupport.noContent());

        run(api -> api.removeMembershipForUserLegacy(3_000_000_000L, "username"));

        HTTP.verifyRequested(DELETE, "/teams/3000000000/memberships/username");
        HTTP.verifyAbsentBody(DELETE, "/teams/3000000000/memberships/username");
    }

    @Test
    void removeMembershipForUserLegacy_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/teams/3000000000/memberships/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubTeamsMembersApi> request =
                api -> api.removeMembershipForUserLegacy(3_000_000_000L, "username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/teams/3000000000/memberships/username");
    }
}
