package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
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
import io.github.piotr_janczukowicz.testsupport.IoConsumer;
import io.github.piotr_janczukowicz.testsupport.IoFunction;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.io.IOException;
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.RegisterExtension;

@IntegrationTest
class GitHubOrganizationsCustomRolesApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOrganizationsCustomRolesApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOrganizationsCustomRolesApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubOrganizationsCustomRolesApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubOrganizationsCustomRolesApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void listCustomRoles_shouldThrowUnsupportedOperation_whenCalled() {
        final IoConsumer<GitHubOrganizationsCustomRolesApi> request = api -> api.listCustomRoles("organization_id");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listCustomRepoRoles_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/custom-repository-roles",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubListCustomRepoRolesResponse.class, "list-custom-repo-roles-response.json")));

        final GitHubListCustomRepoRolesResponse result = call(api -> api.listCustomRepoRoles("org"));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.listCustomRepoRolesResponse());
        HTTP.verifyRequested(GET, "/orgs/org/custom-repository-roles");
        HTTP.verifyAbsentBody(GET, "/orgs/org/custom-repository-roles");
    }

    @Test
    void listCustomRepoRoles_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/custom-repository-roles", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsCustomRolesApi, Object> request = api -> api.listCustomRepoRoles("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/custom-repository-roles");
    }

    @Test
    void createCustomRepoRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/custom-repository-roles",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationCustomRepositoryRole.class, "organization-custom-repository-role.json")));

        final GitHubOrganizationCustomRepositoryRole result = call(
                api -> api.createCustomRepoRole("org", OrganizationsCatalogFixtures.createCustomRepoRolePayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationCustomRepositoryRole());
        HTTP.verifyRequested(POST, "/orgs/org/custom-repository-roles");
        HTTP.verifyBody(
                POST,
                "/orgs/org/custom-repository-roles",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.createCustomRepoRolePayload()));
        HTTP.verifyHeader(POST, "/orgs/org/custom-repository-roles", "Content-Type", "application/json");
    }

    @Test
    void createCustomRepoRole_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/custom-repository-roles", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsCustomRolesApi, Object> request =
                api -> api.createCustomRepoRole("org", OrganizationsCatalogFixtures.createCustomRepoRolePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/custom-repository-roles");
    }

    @Test
    void getCustomRepoRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/custom-repository-roles/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationCustomRepositoryRole.class, "organization-custom-repository-role.json")));

        final Optional<GitHubOrganizationCustomRepositoryRole> result =
                call(api -> api.getCustomRepoRole("org", 3_000_000_000L));

        assertThat(result).contains(OrganizationsCatalogFixtures.organizationCustomRepositoryRole());
        HTTP.verifyRequested(GET, "/orgs/org/custom-repository-roles/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/custom-repository-roles/3000000000");
    }

    @Test
    void getCustomRepoRole_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/custom-repository-roles/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubOrganizationCustomRepositoryRole> result =
                call(api -> api.getCustomRepoRole("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/custom-repository-roles/3000000000");
    }

    @Test
    void updateCustomRepoRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/custom-repository-roles/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationCustomRepositoryRole.class, "organization-custom-repository-role.json")));

        final GitHubOrganizationCustomRepositoryRole result = call(api -> api.updateCustomRepoRole(
                "org", 3_000_000_000L, OrganizationsCatalogFixtures.updateCustomRepoRolePayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationCustomRepositoryRole());
        HTTP.verifyRequested(PATCH, "/orgs/org/custom-repository-roles/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/custom-repository-roles/3000000000",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.updateCustomRepoRolePayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/custom-repository-roles/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateCustomRepoRole_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/custom-repository-roles/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsCustomRolesApi, Object> request = api -> api.updateCustomRepoRole(
                "org", 3_000_000_000L, OrganizationsCatalogFixtures.updateCustomRepoRolePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/custom-repository-roles/3000000000");
    }

    @Test
    void deleteCustomRepoRole_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/custom-repository-roles/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteCustomRepoRole("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/custom-repository-roles/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/custom-repository-roles/3000000000");
    }

    @Test
    void deleteCustomRepoRole_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/custom-repository-roles/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsCustomRolesApi> request =
                api -> api.deleteCustomRepoRole("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/custom-repository-roles/3000000000");
    }

    @Test
    void createCustomRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/custom_roles",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationCustomRepositoryRole.class, "organization-custom-repository-role.json")));

        final GitHubOrganizationCustomRepositoryRole result =
                call(api -> api.createCustomRole("org", OrganizationsCatalogFixtures.createCustomRolePayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationCustomRepositoryRole());
        HTTP.verifyRequested(POST, "/orgs/org/custom_roles");
        HTTP.verifyBody(
                POST,
                "/orgs/org/custom_roles",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.createCustomRolePayload()));
        HTTP.verifyHeader(POST, "/orgs/org/custom_roles", "Content-Type", "application/json");
    }

    @Test
    void createCustomRole_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/custom_roles", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsCustomRolesApi, Object> request =
                api -> api.createCustomRole("org", OrganizationsCatalogFixtures.createCustomRolePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/custom_roles");
    }

    @Test
    void getCustomRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/custom_roles/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationCustomRepositoryRole.class, "organization-custom-repository-role.json")));

        final Optional<GitHubOrganizationCustomRepositoryRole> result =
                call(api -> api.getCustomRole("org", 3_000_000_000L));

        assertThat(result).contains(OrganizationsCatalogFixtures.organizationCustomRepositoryRole());
        HTTP.verifyRequested(GET, "/orgs/org/custom_roles/3000000000");
        HTTP.verifyAbsentBody(GET, "/orgs/org/custom_roles/3000000000");
    }

    @Test
    void getCustomRole_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org/custom_roles/3000000000", GitHubApiStubSupport.notFound());

        final Optional<GitHubOrganizationCustomRepositoryRole> result =
                call(api -> api.getCustomRole("org", 3_000_000_000L));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org/custom_roles/3000000000");
    }

    @Test
    void updateCustomRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org/custom_roles/3000000000",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationCustomRepositoryRole.class, "organization-custom-repository-role.json")));

        final GitHubOrganizationCustomRepositoryRole result = call(api ->
                api.updateCustomRole("org", 3_000_000_000L, OrganizationsCatalogFixtures.updateCustomRolePayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationCustomRepositoryRole());
        HTTP.verifyRequested(PATCH, "/orgs/org/custom_roles/3000000000");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org/custom_roles/3000000000",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.updateCustomRolePayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org/custom_roles/3000000000", "Content-Type", "application/json");
    }

    @Test
    void updateCustomRole_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org/custom_roles/3000000000", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationsCustomRolesApi, Object> request = api ->
                api.updateCustomRole("org", 3_000_000_000L, OrganizationsCatalogFixtures.updateCustomRolePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org/custom_roles/3000000000");
    }

    @Test
    void deleteCustomRole_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/custom_roles/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.deleteCustomRole("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/custom_roles/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/custom_roles/3000000000");
    }

    @Test
    void deleteCustomRole_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/custom_roles/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationsCustomRolesApi> request =
                api -> api.deleteCustomRole("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/custom_roles/3000000000");
    }

    @Test
    void listFineGrainedPermissions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/fine_grained_permissions",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubRepositoryFineGrainedPermission.class, "repository-fine-grained-permission.json")
                        + "]"));

        final List<GitHubRepositoryFineGrainedPermission> result = call(api -> api.listFineGrainedPermissions("org"));

        assertThat(result).containsExactly(OrganizationsCatalogFixtures.repositoryFineGrainedPermission());
        HTTP.verifyRequested(GET, "/orgs/org/fine_grained_permissions");
        HTTP.verifyAbsentBody(GET, "/orgs/org/fine_grained_permissions");
    }

    @Test
    void listRepoFineGrainedPermissions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/repository-fine-grained-permissions",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubRepositoryFineGrainedPermission.class, "repository-fine-grained-permission.json")
                        + "]"));

        final List<GitHubRepositoryFineGrainedPermission> result =
                call(api -> api.listRepoFineGrainedPermissions("org"));

        assertThat(result).containsExactly(OrganizationsCatalogFixtures.repositoryFineGrainedPermission());
        HTTP.verifyRequested(GET, "/orgs/org/repository-fine-grained-permissions");
        HTTP.verifyAbsentBody(GET, "/orgs/org/repository-fine-grained-permissions");
    }
}
