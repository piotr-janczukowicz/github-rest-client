package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubInstallation;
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
class GitHubEnterpriseAdminOrganizationInstallationsApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubEnterpriseAdminOrganizationInstallationsApi, R> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubEnterpriseAdminOrganizationInstallationsApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubEnterpriseAdminOrganizationInstallationsApi> request)
            throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubEnterpriseAdminOrganizationInstallationsApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void installableOrganizations_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/apps/installable_organizations",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubInstallableOrganization.class, "installable-organization.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/apps/installable_organizations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubInstallableOrganization.class, "installable-organization.json")
                                + "]"));

        final List<GitHubInstallableOrganization> items =
                call(api -> api.installableOrganizations("enterprise").all());

        assertThat(items)
                .containsExactly(
                        EnterpriseAdminCatalogFixtures.installableOrganization(),
                        EnterpriseAdminCatalogFixtures.installableOrganization());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/apps/installable_organizations", 2);
    }

    @Test
    void installableOrganizationAccessibleRepositories_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/apps/installable_organizations/org/accessible_repositories",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubAccessibleRepository.class, "accessible-repository.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/apps/installable_organizations/org/accessible_repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubAccessibleRepository.class, "accessible-repository.json") + "]"));

        final List<GitHubAccessibleRepository> items =
                call(api -> api.installableOrganizationAccessibleRepositories("enterprise", "org")
                        .all());

        assertThat(items)
                .containsExactly(
                        EnterpriseAdminCatalogFixtures.accessibleRepository(),
                        EnterpriseAdminCatalogFixtures.accessibleRepository());
        HTTP.verifyRequested(
                GET, "/enterprises/enterprise/apps/installable_organizations/org/accessible_repositories", 2);
    }

    @Test
    void organizationInstallations_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/apps/organizations/org/installations",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubEnterpriseOrganizationInstallation.class,
                                        "enterprise-organization-installation.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/apps/organizations/org/installations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(
                                GitHubEnterpriseOrganizationInstallation.class,
                                "enterprise-organization-installation.json")
                        + "]"));

        final List<GitHubEnterpriseOrganizationInstallation> items =
                call(api -> api.organizationInstallations("enterprise", "org").all());

        assertThat(items)
                .containsExactly(
                        EnterpriseAdminCatalogFixtures.enterpriseOrganizationInstallation(),
                        EnterpriseAdminCatalogFixtures.enterpriseOrganizationInstallation());
        HTTP.verifyRequested(GET, "/enterprises/enterprise/apps/organizations/org/installations", 2);
    }

    @Test
    void createInstallation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/enterprises/enterprise/apps/organizations/org/installations",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubInstallation.class, "installation.json")));

        final GitHubInstallation result = call(api -> api.createInstallation(
                "enterprise", "org", EnterpriseAdminCatalogFixtures.createInstallationPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.installation());
        HTTP.verifyRequested(POST, "/enterprises/enterprise/apps/organizations/org/installations");
        HTTP.verifyBody(
                POST,
                "/enterprises/enterprise/apps/organizations/org/installations",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.createInstallationPayload()));
        HTTP.verifyHeader(
                POST,
                "/enterprises/enterprise/apps/organizations/org/installations",
                "Content-Type",
                "application/json");
    }

    @Test
    void createInstallation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST, "/enterprises/enterprise/apps/organizations/org/installations", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminOrganizationInstallationsApi, Object> request = api ->
                api.createInstallation("enterprise", "org", EnterpriseAdminCatalogFixtures.createInstallationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/enterprises/enterprise/apps/organizations/org/installations");
    }

    @Test
    void deleteInstallation_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/apps/organizations/org/installations/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.deleteInstallation("enterprise", "org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/apps/organizations/org/installations/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/enterprises/enterprise/apps/organizations/org/installations/3000000000");
    }

    @Test
    void deleteInstallation_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/enterprises/enterprise/apps/organizations/org/installations/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubEnterpriseAdminOrganizationInstallationsApi> request =
                api -> api.deleteInstallation("enterprise", "org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/enterprises/enterprise/apps/organizations/org/installations/3000000000");
    }

    @Test
    void organizationInstallationRepositories_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(GitHubAccessibleRepository.class, "accessible-repository.json")
                                + "]")
                        .header(
                                "Link",
                                "<" + base
                                        + "/enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubAccessibleRepository.class, "accessible-repository.json") + "]"));

        final List<GitHubAccessibleRepository> items =
                call(api -> api.organizationInstallationRepositories("enterprise", "org", 3_000_000_000L)
                        .all());

        assertThat(items)
                .containsExactly(
                        EnterpriseAdminCatalogFixtures.accessibleRepository(),
                        EnterpriseAdminCatalogFixtures.accessibleRepository());
        HTTP.verifyRequested(
                GET, "/enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories", 2);
    }

    @Test
    void changeInstallationRepositoryAccessSelection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories",
                GitHubApiStubSupport.okJson(FileUtils.readString(GitHubInstallation.class, "installation.json")));

        final GitHubInstallation result = call(api -> api.changeInstallationRepositoryAccessSelection(
                "enterprise",
                "org",
                3_000_000_000L,
                EnterpriseAdminCatalogFixtures.changeRepositoryAccessSelectionPayload()));

        assertThat(result).isEqualTo(CommonCatalogFixtures.installation());
        HTTP.verifyRequested(
                PATCH, "/enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.changeRepositoryAccessSelectionPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories",
                "Content-Type",
                "application/json");
    }

    @Test
    void changeInstallationRepositoryAccessSelection_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubEnterpriseAdminOrganizationInstallationsApi, Object> request =
                api -> api.changeInstallationRepositoryAccessSelection(
                        "enterprise",
                        "org",
                        3_000_000_000L,
                        EnterpriseAdminCatalogFixtures.changeRepositoryAccessSelectionPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(
                PATCH, "/enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories");
    }

    @Test
    void grantRepositoryAccessToInstallation_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories/add",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubAccessibleRepository.class, "accessible-repository.json") + "]"));

        final List<GitHubAccessibleRepository> result = call(api -> api.grantRepositoryAccessToInstallation(
                "enterprise", "org", 3_000_000_000L, EnterpriseAdminCatalogFixtures.grantRepositoryAccessPayload()));

        assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.accessibleRepository());
        HTTP.verifyRequested(
                PATCH, "/enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories/add");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories/add",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.grantRepositoryAccessPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories/add",
                "Content-Type",
                "application/json");
    }

    @Test
    void removeRepositoryAccessToInstallation_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories/remove",
                GitHubApiStubSupport.okJson("["
                        + FileUtils.readString(GitHubAccessibleRepository.class, "accessible-repository.json") + "]"));

        final List<GitHubAccessibleRepository> result = call(api -> api.removeRepositoryAccessToInstallation(
                "enterprise", "org", 3_000_000_000L, EnterpriseAdminCatalogFixtures.removeRepositoryAccessPayload()));

        assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.accessibleRepository());
        HTTP.verifyRequested(
                PATCH, "/enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories/remove");
        HTTP.verifyBody(
                PATCH,
                "/enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories/remove",
                GitHubApiStubSupport.json(EnterpriseAdminCatalogFixtures.removeRepositoryAccessPayload()));
        HTTP.verifyHeader(
                PATCH,
                "/enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories/remove",
                "Content-Type",
                "application/json");
    }
}
