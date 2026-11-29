package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubEnterpriseTeam;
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
class GitHubEnterpriseAdminEnterpriseRolesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminEnterpriseRolesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminEnterpriseRolesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseAdminEnterpriseRolesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseAdminEnterpriseRolesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listEnterpriseRoles_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/enterprise-roles",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubEnterpriseRoleList.class, "enterprise-role-list.json")));

        final GitHubEnterpriseRoleList result = call(api -> api.listEnterpriseRoles("enterprise"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseRoleList());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/enterprise-roles");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/enterprise-roles");
    }

    @Test
    void listEnterpriseRoles_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/enterprises/enterprise/enterprise-roles", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminEnterpriseRolesApi, Object> request =
                api -> api.listEnterpriseRoles("enterprise");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/enterprises/enterprise/enterprise-roles");
    }

    @Test
    void revokeAllEnterpriseRolesTeam_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/enterprises/enterprise/enterprise-roles/teams/team_slug", GitHubApiStubSupport.noContent());

        run(api -> api.revokeAllEnterpriseRolesTeam("enterprise", "team_slug"));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/enterprise-roles/teams/team_slug");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/enterprise-roles/teams/team_slug");
    }

    @Test
    void revokeAllEnterpriseRolesTeam_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/enterprises/enterprise/enterprise-roles/teams/team_slug", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminEnterpriseRolesApi> request =
                api -> api.revokeAllEnterpriseRolesTeam("enterprise", "team_slug");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/enterprise-roles/teams/team_slug");
    }

    @Test
    void assignTeamToEnterpriseRole_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/enterprise-roles/teams/team_slug/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.assignTeamToEnterpriseRole("enterprise", "team_slug", 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/enterprise-roles/teams/team_slug/3000000000");
        HTTP.verifyAbsentBody(PUT, "/enterprises/enterprise/enterprise-roles/teams/team_slug/3000000000");
    }

    @Test
    void assignTeamToEnterpriseRole_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/enterprise-roles/teams/team_slug/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminEnterpriseRolesApi> request =
                api -> api.assignTeamToEnterpriseRole("enterprise", "team_slug", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/enterprise-roles/teams/team_slug/3000000000");
    }

    @Test
    void revokeEnterpriseRoleTeam_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/enterprise-roles/teams/team_slug/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.revokeEnterpriseRoleTeam("enterprise", "team_slug", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/enterprise-roles/teams/team_slug/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/enterprise-roles/teams/team_slug/3000000000");
    }

    @Test
    void revokeEnterpriseRoleTeam_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/enterprise-roles/teams/team_slug/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminEnterpriseRolesApi> request =
                api -> api.revokeEnterpriseRoleTeam("enterprise", "team_slug", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/enterprise-roles/teams/team_slug/3000000000");
    }

    @Test
    void removeAllEnterpriseRolesFromUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/enterprises/enterprise/enterprise-roles/users/username", GitHubApiStubSupport.noContent());

        run(api -> api.removeAllEnterpriseRolesFromUser("enterprise", "username"));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/enterprise-roles/users/username");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/enterprise-roles/users/username");
    }

    @Test
    void removeAllEnterpriseRolesFromUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/enterprises/enterprise/enterprise-roles/users/username", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminEnterpriseRolesApi> request =
                api -> api.removeAllEnterpriseRolesFromUser("enterprise", "username");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/enterprise-roles/users/username");
    }

    @Test
    void assignEnterpriseRoleToUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/enterprise-roles/users/username/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.assignEnterpriseRoleToUser("enterprise", "username", 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/enterprises/enterprise/enterprise-roles/users/username/3000000000");
        HTTP.verifyAbsentBody(PUT, "/enterprises/enterprise/enterprise-roles/users/username/3000000000");
    }

    @Test
    void assignEnterpriseRoleToUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT,
                "/enterprises/enterprise/enterprise-roles/users/username/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminEnterpriseRolesApi> request =
                api -> api.assignEnterpriseRoleToUser("enterprise", "username", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/enterprises/enterprise/enterprise-roles/users/username/3000000000");
    }

    @Test
    void removeEnterpriseUserRoleAssignment_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/enterprise-roles/users/username/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.removeEnterpriseUserRoleAssignment("enterprise", "username", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/enterprise-roles/users/username/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/enterprise-roles/users/username/3000000000");
    }

    @Test
    void removeEnterpriseUserRoleAssignment_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/enterprise-roles/users/username/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminEnterpriseRolesApi> request =
                api -> api.removeEnterpriseUserRoleAssignment("enterprise", "username", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/enterprise-roles/users/username/3000000000");
    }

    @Test
    void getEnterpriseRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/enterprises/enterprise/enterprise-roles/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubEnterpriseRole.class, "enterprise-role.json")));

        final Optional<GitHubEnterpriseRole> result = call(api -> api.getEnterpriseRole("enterprise", 3_000_000_000L));

        assertThat(result).contains(EnterpriseAdminCatalogFixtures.enterpriseRole());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/enterprise-roles/3000000000");
        HTTP.verifyAbsentBody(GET, "/enterprises/enterprise/enterprise-roles/3000000000");
    }

    @Test
    void getEnterpriseRole_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/enterprises/enterprise/enterprise-roles/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubEnterpriseRole> result = call(api -> api.getEnterpriseRole("enterprise", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/enterprises/enterprise/enterprise-roles/3000000000");
    }

    @Test
    void listEnterpriseRoleTeams_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/enterprise-roles/3000000000/teams",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubEnterpriseTeam.class, "enterprise-team.json") + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/enterprise-roles/3000000000/teams?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubEnterpriseTeam.class, "enterprise-team.json") + "]"));

        final List<GitHubEnterpriseTeam> items = call(
                api -> api.listEnterpriseRoleTeams("enterprise", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(CommonCatalogFixtures.enterpriseTeam(), CommonCatalogFixtures.enterpriseTeam());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/enterprise-roles/3000000000/teams", 2);
    }

    @Test
    void listEnterpriseRoleUsers_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/enterprise-roles/3000000000/users",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubEnterpriseUserRoleAssignment.class,
                                        "enterprise-user-role-assignment.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/enterprise-roles/3000000000/users?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubEnterpriseUserRoleAssignment.class, "enterprise-user-role-assignment.json")
                        + "]"));

        final List<GitHubEnterpriseUserRoleAssignment> items = call(
                api -> api.listEnterpriseRoleUsers("enterprise", 3_000_000_000L).all());

        assertThat(items)
                .containsExactly(
                        EnterpriseAdminCatalogFixtures.enterpriseUserRoleAssignment(),
                        EnterpriseAdminCatalogFixtures.enterpriseUserRoleAssignment());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/enterprise-roles/3000000000/users", 2);
    }
}
