package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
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
class GitHubEnterpriseAdminLdapApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminLdapApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminLdapApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void updateLdapMappingForTeam_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/admin/ldap/teams/3000000000/mapping",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubLdapMappingTeam.class, "ldap-mapping-team.json")));

        final GitHubLdapMappingTeam result = call(api -> api.updateLdapMappingForTeam(
                3_000_000_000L, EnterpriseAdminCatalogFixtures.updateLdapMappingForTeamPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.ldapMappingTeam());
        HTTP.verifyRequested(PATCH, "/admin/ldap/teams/3000000000/mapping");
        HTTP.verifyBody(
                PATCH,
                "/admin/ldap/teams/3000000000/mapping",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.updateLdapMappingForTeamPayload()));
        HTTP.verifyHeader(PATCH, "/admin/ldap/teams/3000000000/mapping", "Content-Type", "application/json");
    }

    @Test
    void updateLdapMappingForTeam_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/admin/ldap/teams/3000000000/mapping", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminLdapApi, Object> request = api -> api.updateLdapMappingForTeam(
                3_000_000_000L, EnterpriseAdminCatalogFixtures.updateLdapMappingForTeamPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/admin/ldap/teams/3000000000/mapping");
    }

    @Test
    void syncLdapMappingForTeam_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/admin/ldap/teams/3000000000/sync",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubSyncLdapMappingForTeam.class, "sync-ldap-mapping-for-team.json")));

        final GitHubSyncLdapMappingForTeam result = call(api -> api.syncLdapMappingForTeam(3_000_000_000L));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.syncLdapMappingForTeam());
        HTTP.verifyRequested(POST, "/admin/ldap/teams/3000000000/sync");
        HTTP.verifyAbsentBody(POST, "/admin/ldap/teams/3000000000/sync");
    }

    @Test
    void syncLdapMappingForTeam_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/admin/ldap/teams/3000000000/sync", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminLdapApi, Object> request =
                api -> api.syncLdapMappingForTeam(3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/admin/ldap/teams/3000000000/sync");
    }

    @Test
    void updateLdapMappingForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/admin/ldap/users/username/mapping",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubLdapMappingUser.class, "ldap-mapping-user.json")));

        final GitHubLdapMappingUser result = call(api -> api.updateLdapMappingForUser(
                "username", EnterpriseAdminCatalogFixtures.updateLdapMappingForUserPayload()));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.ldapMappingUser());
        HTTP.verifyRequested(PATCH, "/admin/ldap/users/username/mapping");
        HTTP.verifyBody(
                PATCH,
                "/admin/ldap/users/username/mapping",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.updateLdapMappingForUserPayload()));
        HTTP.verifyHeader(PATCH, "/admin/ldap/users/username/mapping", "Content-Type", "application/json");
    }

    @Test
    void updateLdapMappingForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/admin/ldap/users/username/mapping", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminLdapApi, Object> request = api -> api.updateLdapMappingForUser(
                "username", EnterpriseAdminCatalogFixtures.updateLdapMappingForUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/admin/ldap/users/username/mapping");
    }

    @Test
    void syncLdapMappingForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/admin/ldap/users/username/sync",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubSyncLdapMappingForUser.class, "sync-ldap-mapping-for-user.json")));

        final GitHubSyncLdapMappingForUser result = call(api -> api.syncLdapMappingForUser("username"));

        assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.syncLdapMappingForUser());
        HTTP.verifyRequested(POST, "/admin/ldap/users/username/sync");
        HTTP.verifyAbsentBody(POST, "/admin/ldap/users/username/sync");
    }

    @Test
    void syncLdapMappingForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/admin/ldap/users/username/sync", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminLdapApi, Object> request = api -> api.syncLdapMappingForUser("username");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/admin/ldap/users/username/sync");
    }
}
