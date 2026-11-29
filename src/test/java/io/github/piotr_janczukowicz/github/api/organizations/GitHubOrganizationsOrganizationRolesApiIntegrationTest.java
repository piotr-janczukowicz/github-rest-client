package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubOrganizationsOrganizationRolesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOrganizationsOrganizationRolesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOrganizationsOrganizationRolesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubOrganizationsOrganizationRolesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubOrganizationsOrganizationRolesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listOrgRoles_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/organization-roles",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubOrganizationRolesPage.class, "organization-roles-page.json")));

        final GitHubOrganizationRolesPage result = call(api -> api.listOrgRoles("org"));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationRolesPage());
        HTTP.verifyRequested(GET, "/orgs/org/organization-roles");
        HTTP.verifyAbsentBody(GET, "/orgs/org/organization-roles");
    }

    @Test
    void listOrgRoles_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/organization-roles", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsOrganizationRolesApi, Object> request = api -> api.listOrgRoles("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/organization-roles");
    }

    @Test
    void revokeAllOrgRolesTeam_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/organization-roles/teams/team_slug", GitHubApiStubSupport.noContent());

        run(api -> api.revokeAllOrgRolesTeam("org", "team_slug"));

        HTTP.verifyRequested(DELETE, "/orgs/org/organization-roles/teams/team_slug");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/organization-roles/teams/team_slug");
    }

    @Test
    void revokeAllOrgRolesTeam_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/organization-roles/teams/team_slug", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsOrganizationRolesApi> request =
                api -> api.revokeAllOrgRolesTeam("org", "team_slug");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/organization-roles/teams/team_slug");
    }

    @Test
    void assignTeamToOrgRole_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/organization-roles/teams/team_slug/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.assignTeamToOrgRole("org", "team_slug", 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/orgs/org/organization-roles/teams/team_slug/3000000000");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/organization-roles/teams/team_slug/3000000000");
    }

    @Test
    void assignTeamToOrgRole_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/organization-roles/teams/team_slug/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsOrganizationRolesApi> request =
                api -> api.assignTeamToOrgRole("org", "team_slug", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/organization-roles/teams/team_slug/3000000000");
    }

    @Test
    void revokeOrgRoleTeam_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/organization-roles/teams/team_slug/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.revokeOrgRoleTeam("org", "team_slug", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/organization-roles/teams/team_slug/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/organization-roles/teams/team_slug/3000000000");
    }

    @Test
    void revokeOrgRoleTeam_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/organization-roles/teams/team_slug/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsOrganizationRolesApi> request =
                api -> api.revokeOrgRoleTeam("org", "team_slug", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/organization-roles/teams/team_slug/3000000000");
    }

    @Test
    void revokeAllOrgRolesUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/organization-roles/users/username", GitHubApiStubSupport.noContent());

        run(api -> api.revokeAllOrgRolesUser("org", "username"));

        HTTP.verifyRequested(DELETE, "/orgs/org/organization-roles/users/username");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/organization-roles/users/username");
    }

    @Test
    void revokeAllOrgRolesUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/organization-roles/users/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsOrganizationRolesApi> request =
                api -> api.revokeAllOrgRolesUser("org", "username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/organization-roles/users/username");
    }

    @Test
    void assignUserToOrgRole_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/organization-roles/users/username/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.assignUserToOrgRole("org", "username", 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/orgs/org/organization-roles/users/username/3000000000");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/organization-roles/users/username/3000000000");
    }

    @Test
    void assignUserToOrgRole_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/organization-roles/users/username/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsOrganizationRolesApi> request =
                api -> api.assignUserToOrgRole("org", "username", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/organization-roles/users/username/3000000000");
    }

    @Test
    void revokeOrgRoleUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/organization-roles/users/username/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.revokeOrgRoleUser("org", "username", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/organization-roles/users/username/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/organization-roles/users/username/3000000000");
    }

    @Test
    void revokeOrgRoleUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/organization-roles/users/username/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsOrganizationRolesApi> request =
                api -> api.revokeOrgRoleUser("org", "username", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/organization-roles/users/username/3000000000");
    }

    @Test
    void getOrgRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/organization-roles/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubOrganizationRole.class, "organization-role.json")));

        final Optional<GitHubOrganizationRole> result = call(api -> api.getOrgRole("org", 3_000_000_000L));

        assertThat(result).contains(OrganizationsCatalogFixtures.organizationRole());
        HTTP.verifyRequested(GET, "/orgs/org/organization-roles/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/organization-roles/3000000000");
    }

    @Test
    void getOrgRole_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/organization-roles/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubOrganizationRole> result = call(api -> api.getOrgRole("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/organization-roles/3000000000");
    }

    @Test
    void listOrgRoleTeams_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/organization-roles/3000000000/teams",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubTeamRoleAssignment.class, "team-role-assignment.json")
                                        + "]")
                        .header(
                                "Link",
                                "<" + base + "/orgs/org/organization-roles/3000000000/teams?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubTeamRoleAssignment.class, "team-role-assignment.json") + "]"));

        final List<GitHubTeamRoleAssignment> items =
                call(api -> api.listOrgRoleTeams("org", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        OrganizationsCatalogFixtures.teamRoleAssignment(),
                        OrganizationsCatalogFixtures.teamRoleAssignment());
        HTTP.verifyRequested(GET, "/orgs/org/organization-roles/3000000000/teams", 2);
    }

    @Test
    void listOrgRoleUsers_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/organization-roles/3000000000/users",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubUserRoleAssignment.class, "user-role-assignment.json")
                                        + "]")
                        .header(
                                "Link",
                                "<" + base + "/orgs/org/organization-roles/3000000000/users?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubUserRoleAssignment.class, "user-role-assignment.json") + "]"));

        final List<GitHubUserRoleAssignment> items =
                call(api -> api.listOrgRoleUsers("org", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        OrganizationsCatalogFixtures.userRoleAssignment(),
                        OrganizationsCatalogFixtures.userRoleAssignment());
        HTTP.verifyRequested(GET, "/orgs/org/organization-roles/3000000000/users", 2);
    }

    @Test
    void listOrganizationFineGrainedPermissions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/organization-fine-grained-permissions",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubOrganizationFineGrainedPermission.class,
                                "organization-fine-grained-permission.json")
                        + "]"));

        final List<GitHubOrganizationFineGrainedPermission> result =
                call(api -> api.listOrganizationFineGrainedPermissions("org"));

        assertThat(result).containsExactly(OrganizationsCatalogFixtures.organizationFineGrainedPermission());
        HTTP.verifyRequested(GET, "/orgs/org/organization-fine-grained-permissions");
        HTTP.verifyAbsentBody(GET, "/orgs/org/organization-fine-grained-permissions");
    }

    @Test
    void createCustomOrganizationRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/organization-roles",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubOrganizationRole.class, "organization-role.json")));

        final GitHubOrganizationRole result = call(api -> api.createCustomOrganizationRole(
                "org", OrganizationsCatalogFixtures.createCustomOrganizationRolePayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationRole());
        HTTP.verifyRequested(POST, "/orgs/org/organization-roles");
        HTTP.verifyBody(
                POST,
                "/orgs/org/organization-roles",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.createCustomOrganizationRolePayload()));
        HTTP.verifyHeader(POST, "/orgs/org/organization-roles", "Content-Type", "application/json");
    }

    @Test
    void createCustomOrganizationRole_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/organization-roles", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsOrganizationRolesApi, Object> request =
                api -> api.createCustomOrganizationRole(
                        "org", OrganizationsCatalogFixtures.createCustomOrganizationRolePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/organization-roles");
    }

    @Test
    void patchCustomOrganizationRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/organization-roles/3000000000",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubOrganizationRole.class, "organization-role.json")));

        final GitHubOrganizationRole result = call(api -> api.patchCustomOrganizationRole(
                "org", 3_000_000_000L, OrganizationsCatalogFixtures.patchCustomOrganizationRolePayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationRole());
        HTTP.verifyRequested(PATCH, "/orgs/org/organization-roles/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/organization-roles/3000000000",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.patchCustomOrganizationRolePayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/organization-roles/3000000000", "Content-Type", "application/json");
    }

    @Test
    void patchCustomOrganizationRole_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/organization-roles/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsOrganizationRolesApi, Object> request =
                api -> api.patchCustomOrganizationRole(
                        "org", 3_000_000_000L, OrganizationsCatalogFixtures.patchCustomOrganizationRolePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/organization-roles/3000000000");
    }

    @Test
    void deleteCustomOrganizationRole_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/organization-roles/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteCustomOrganizationRole("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/organization-roles/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/organization-roles/3000000000");
    }

    @Test
    void deleteCustomOrganizationRole_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/organization-roles/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsOrganizationRolesApi> request =
                api -> api.deleteCustomOrganizationRole("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/organization-roles/3000000000");
    }
}
