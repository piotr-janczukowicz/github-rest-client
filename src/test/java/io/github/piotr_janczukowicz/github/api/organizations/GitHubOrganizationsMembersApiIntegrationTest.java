package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationInvitation;
import io.github.piotr_janczukowicz.github.api.common.GitHubSimpleUser;
import io.github.piotr_janczukowicz.github.api.common.GitHubTeam;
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
class GitHubOrganizationsMembersApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOrganizationsMembersApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOrganizationsMembersApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubOrganizationsMembersApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubOrganizationsMembersApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listFailedInvitations_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/failed_invitations",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubOrganizationInvitation.class, "organization-invitation.json")
                                + "]")
                        .header("Link", "<" + base + "/orgs/org/failed_invitations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubOrganizationInvitation.class, "organization-invitation.json")
                                + "]"));

        final List<GitHubOrganizationInvitation> items =
                call(api -> api.listFailedInvitations("org").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.organizationInvitation(), CommonCatalogFixtures.organizationInvitation());
        HTTP.verifyRequested(GET, "/orgs/org/failed_invitations", 2);
    }

    @Test
    void listPendingInvitations_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/invitations",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubOrganizationInvitation.class, "organization-invitation.json")
                                + "]")
                        .header("Link", "<" + base + "/orgs/org/invitations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubOrganizationInvitation.class, "organization-invitation.json")
                                + "]"));

        final List<GitHubOrganizationInvitation> items =
                call(api -> api.listPendingInvitations("org").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.organizationInvitation(), CommonCatalogFixtures.organizationInvitation());
        HTTP.verifyRequested(GET, "/orgs/org/invitations", 2);
    }

    @Test
    void createInvitation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/invitations",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubOrganizationInvitation.class, "organization-invitation.json")));

        final GitHubOrganizationInvitation result = call(
                api -> api.createInvitation("org", OrganizationsCatalogFixtures.createOrganizationInvitationPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.organizationInvitation());
        HTTP.verifyRequested(POST, "/orgs/org/invitations");
        HTTP.verifyBody(
                POST,
                "/orgs/org/invitations",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.createOrganizationInvitationPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/invitations", "Content-Type", "application/json");
    }

    @Test
    void createInvitation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/invitations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsMembersApi, Object> request =
                api -> api.createInvitation("org", OrganizationsCatalogFixtures.createOrganizationInvitationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/invitations");
    }

    @Test
    void createInvitationWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/invitations",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubOrganizationInvitation.class, "organization-invitation.json")));

        final GitHubOrganizationInvitation result = call(api -> api.createInvitation("org"));

        assertThat(result).isEqualTo(CommonCatalogFixtures.organizationInvitation());
        HTTP.verifyRequested(POST, "/orgs/org/invitations");
        HTTP.verifyAbsentBody(POST, "/orgs/org/invitations");
    }

    @Test
    void createInvitationWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/invitations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsMembersApi, Object> request = api -> api.createInvitation("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/invitations");
    }

    @Test
    void cancelInvitation_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/invitations/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.cancelInvitation("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/invitations/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/invitations/3000000000");
    }

    @Test
    void cancelInvitation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/invitations/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsMembersApi> request = api -> api.cancelInvitation("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/invitations/3000000000");
    }

    @Test
    void listInvitationTeams_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/invitations/3000000000/teams",
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/invitations/3000000000/teams?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("[" + FileUtils.readString(GitHubTeam.class, "team.json") + "]"));

        final List<GitHubTeam> items =
                call(api -> api.listInvitationTeams("org", 3_000_000_000L).all());

        assertThat(items).containsExactly(CommonCatalogFixtures.team(), CommonCatalogFixtures.team());
        HTTP.verifyRequested(GET, "/orgs/org/invitations/3000000000/teams", 2);
    }

    @Test
    void listMembers_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/members",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/members?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> items = call(api -> api.listMembers("org").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.simpleUser(), CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(GET, "/orgs/org/members", 2);
    }

    @Test
    void checkMembershipForUser_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(GET, "/orgs/org/members/username", 200);

        final boolean exists = call(api -> api.checkMembershipForUser("org", "username"));

        assertThat(exists).isTrue();
    }

    @Test
    void removeMember_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/members/username", GitHubApiStubSupport.noContent());

        run(api -> api.removeMember("org", "username"));

        HTTP.verifyRequested(DELETE, "/orgs/org/members/username");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/members/username");
    }

    @Test
    void removeMember_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/members/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsMembersApi> request = api -> api.removeMember("org", "username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/members/username");
    }

    @Test
    void getMembershipForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/memberships/username",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubOrgMembership.class, "org-membership.json")));

        final Optional<GitHubOrgMembership> result = call(api -> api.getMembershipForUser("org", "username"));

        assertThat(result).contains(OrganizationsCatalogFixtures.orgMembership());
        HTTP.verifyRequested(GET, "/orgs/org/memberships/username");
        HTTP.verifyAbsentBody(GET, "/orgs/org/memberships/username");
    }

    @Test
    void getMembershipForUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/memberships/username", GitHubApiStubSupport.notFound());

        final Optional<GitHubOrgMembership> result = call(api -> api.getMembershipForUser("org", "username"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/memberships/username");
    }

    @Test
    void setMembershipForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/memberships/username",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubOrgMembership.class, "org-membership.json")));

        final GitHubOrgMembership result = call(api -> api.setMembershipForUser(
                "org", "username", OrganizationsCatalogFixtures.setOrganizationMembershipPayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.orgMembership());
        HTTP.verifyRequested(PUT, "/orgs/org/memberships/username");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/memberships/username",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.setOrganizationMembershipPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/memberships/username", "Content-Type", "application/json");
    }

    @Test
    void setMembershipForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/memberships/username", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsMembersApi, Object> request = api -> api.setMembershipForUser(
                "org", "username", OrganizationsCatalogFixtures.setOrganizationMembershipPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/memberships/username");
    }

    @Test
    void setMembershipForUserWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PUT,
                "/orgs/org/memberships/username",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubOrgMembership.class, "org-membership.json")));

        final GitHubOrgMembership result = call(api -> api.setMembershipForUser("org", "username"));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.orgMembership());
        HTTP.verifyRequested(PUT, "/orgs/org/memberships/username");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/memberships/username");
    }

    @Test
    void setMembershipForUserWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/memberships/username", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsMembersApi, Object> request =
                api -> api.setMembershipForUser("org", "username");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/memberships/username");
    }

    @Test
    void removeMembershipForUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/memberships/username", GitHubApiStubSupport.noContent());

        run(api -> api.removeMembershipForUser("org", "username"));

        HTTP.verifyRequested(DELETE, "/orgs/org/memberships/username");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/memberships/username");
    }

    @Test
    void removeMembershipForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/memberships/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsMembersApi> request = api -> api.removeMembershipForUser("org", "username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/memberships/username");
    }

    @Test
    void listPublicMembers_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/public_members",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/public_members?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubSimpleUser.class, "simple-user.json") + "]"));

        final List<GitHubSimpleUser> items =
                call(api -> api.listPublicMembers("org").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.simpleUser(), CommonCatalogFixtures.simpleUser());
        HTTP.verifyRequested(GET, "/orgs/org/public_members", 2);
    }

    @Test
    void checkPublicMembershipForUser_shouldReturnTrue_whenTheResourceExists() throws Exception {
        HTTP.stub(GET, "/orgs/org/public_members/username", 200);

        final boolean exists = call(api -> api.checkPublicMembershipForUser("org", "username"));

        assertThat(exists).isTrue();
    }

    @Test
    void setPublicMembershipForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/public_members/username", GitHubApiStubSupport.noContent());

        run(api -> api.setPublicMembershipForAuthenticatedUser("org", "username"));

        HTTP.verifyRequested(PUT, "/orgs/org/public_members/username");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/public_members/username");
    }

    @Test
    void setPublicMembershipForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/public_members/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsMembersApi> request =
                api -> api.setPublicMembershipForAuthenticatedUser("org", "username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/public_members/username");
    }

    @Test
    void removePublicMembershipForAuthenticatedUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/public_members/username", GitHubApiStubSupport.noContent());

        run(api -> api.removePublicMembershipForAuthenticatedUser("org", "username"));

        HTTP.verifyRequested(DELETE, "/orgs/org/public_members/username");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/public_members/username");
    }

    @Test
    void removePublicMembershipForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/public_members/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsMembersApi> request =
                api -> api.removePublicMembershipForAuthenticatedUser("org", "username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/public_members/username");
    }

    @Test
    void listMembershipsForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/memberships/orgs",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubOrgMembership.class, "org-membership.json") + "]")
                        .header("Link", "<" + base + "/user/memberships/orgs?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubOrgMembership.class, "org-membership.json") + "]"));

        final List<GitHubOrgMembership> items =
                call(api -> api.listMembershipsForAuthenticatedUser().all());

        assertThat(items)
                .containsExactly(
                        OrganizationsCatalogFixtures.orgMembership(), OrganizationsCatalogFixtures.orgMembership());
        HTTP.verifyRequested(GET, "/user/memberships/orgs", 2);
    }

    @Test
    void getMembershipForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/user/memberships/orgs/org",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubOrgMembership.class, "org-membership.json")));

        final Optional<GitHubOrgMembership> result = call(api -> api.getMembershipForAuthenticatedUser("org"));

        assertThat(result).contains(OrganizationsCatalogFixtures.orgMembership());
        HTTP.verifyRequested(GET, "/user/memberships/orgs/org");
        HTTP.verifyAbsentBody(GET, "/user/memberships/orgs/org");
    }

    @Test
    void getMembershipForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/user/memberships/orgs/org", GitHubApiStubSupport.notFound());

        final Optional<GitHubOrgMembership> result = call(api -> api.getMembershipForAuthenticatedUser("org"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/user/memberships/orgs/org");
    }

    @Test
    void updateMembershipForAuthenticatedUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/user/memberships/orgs/org",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubOrgMembership.class, "org-membership.json")));

        final GitHubOrgMembership result = call(api -> api.updateMembershipForAuthenticatedUser(
                "org", OrganizationsCatalogFixtures.updateAuthenticatedOrganizationMembershipPayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.orgMembership());
        HTTP.verifyRequested(PATCH, "/user/memberships/orgs/org");
        HTTP.verifyBody(
                PATCH,
                "/user/memberships/orgs/org",
                GitHubApiStubSupport.json(
                        OrganizationsCatalogFixtures.updateAuthenticatedOrganizationMembershipPayload()));
        HTTP.verifyHeader(PATCH, "/user/memberships/orgs/org", "Content-Type", "application/json");
    }

    @Test
    void updateMembershipForAuthenticatedUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/user/memberships/orgs/org", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsMembersApi, Object> request =
                api -> api.updateMembershipForAuthenticatedUser(
                        "org", OrganizationsCatalogFixtures.updateAuthenticatedOrganizationMembershipPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/user/memberships/orgs/org");
    }
}
