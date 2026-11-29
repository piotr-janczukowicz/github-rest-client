package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.http.HttpMethod.DELETE;
import static io.github.piotr_janczukowicz.http.HttpMethod.GET;
import static io.github.piotr_janczukowicz.http.HttpMethod.PATCH;
import static io.github.piotr_janczukowicz.http.HttpMethod.POST;
import static io.github.piotr_janczukowicz.http.HttpMethod.PUT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuditLogEvent;
import io.github.piotr_janczukowicz.github.api.common.GitHubInstallation;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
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
class GitHubOrganizationApiIntegrationTest {

    @RegisterExtension
    static final StubHttpServer HTTP = new StubHttpServer();

    private static <R> R call(final IoFunction<GitHubOrganizationApi, R> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            return request.apply(new GitHubOrganizationApi(GitHubCaller.of(client)));
        }
    }

    private static void run(final IoConsumer<GitHubOrganizationApi> request) throws IOException {
        try (GitHubClient client = GitHubApiStubSupport.client(HTTP)) {
            request.accept(new GitHubOrganizationApi(GitHubCaller.of(client)));
        }
    }

    @Test
    void list_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/organizations",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json")
                                        + "]")
                        .header("Link", "<" + base + "/organizations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json") + "]"));

        final List<GitHubOrganizationSimple> items = call(api -> api.list().all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.organizationSimple(), CommonCatalogFixtures.organizationSimple());
        HTTP.verifyRequested(GET, "/organizations", 2);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubOrganizationFull.class, "organization-full.json")));

        final Optional<GitHubOrganizationFull> result = call(api -> api.get("org"));

        assertThat(result).contains(OrganizationsCatalogFixtures.organizationFull());
        HTTP.verifyRequested(GET, "/orgs/org");
        HTTP.verifyAbsentBody(GET, "/orgs/org");
    }

    @Test
    void get_shouldAnswerNotFound_whenResponseIsNotFound() throws Exception {
        HTTP.stub(GET, "/orgs/org", GitHubApiStubSupport.notFound());

        final Optional<GitHubOrganizationFull> result = call(api -> api.get("org"));

        assertThat(result).isEmpty();
        HTTP.verifyRequested(GET, "/orgs/org");
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubOrganizationFull.class, "organization-full.json")));

        final GitHubOrganizationFull result =
                call(api -> api.update("org", OrganizationsCatalogFixtures.updateOrganizationPayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationFull());
        HTTP.verifyRequested(PATCH, "/orgs/org");
        HTTP.verifyBody(
                PATCH,
                "/orgs/org",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.updateOrganizationPayload()));
        HTTP.verifyHeader(PATCH, "/orgs/org", "Content-Type", "application/json");
    }

    @Test
    void update_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationApi, Object> request =
                api -> api.update("org", OrganizationsCatalogFixtures.updateOrganizationPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org");
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                PATCH,
                "/orgs/org",
                GitHubApiStubSupport.okJson(
                        FileUtils.readString(GitHubOrganizationFull.class, "organization-full.json")));

        final GitHubOrganizationFull result = call(api -> api.update("org"));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationFull());
        HTTP.verifyRequested(PATCH, "/orgs/org");
        HTTP.verifyAbsentBody(PATCH, "/orgs/org");
    }

    @Test
    void updateWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PATCH, "/orgs/org", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationApi, Object> request = api -> api.update("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PATCH, "/orgs/org");
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org", GitHubApiStubSupport.noContent());

        run(api -> api.delete("org"));

        HTTP.verifyRequested(DELETE, "/orgs/org");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org");
    }

    @Test
    void delete_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationApi> request = api -> api.delete("org");

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org");
    }

    @Test
    void listAppInstallations_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/installations",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubOrganizationInstallationsPage.class, "organization-installations-page.json"))
                        .header("Link", "<" + base + "/orgs/org/installations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubOrganizationInstallationsPage.class, "organization-installations-page.json")));

        final List<GitHubInstallation> items =
                call(api -> api.listAppInstallations("org").all());

        final List<GitHubInstallation> once =
                OrganizationsCatalogFixtures.organizationInstallationsPage().installations();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/installations", 2);
    }

    @Test
    void getImmutableReleasesSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                GET,
                "/orgs/org/settings/immutable-releases",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubImmutableReleasesOrganizationSettings.class,
                        "immutable-releases-organization-settings.json")));

        final GitHubImmutableReleasesOrganizationSettings result = call(api -> api.getImmutableReleasesSettings("org"));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.immutableReleasesOrganizationSettings());
        HTTP.verifyRequested(GET, "/orgs/org/settings/immutable-releases");
        HTTP.verifyAbsentBody(GET, "/orgs/org/settings/immutable-releases");
    }

    @Test
    void getImmutableReleasesSettings_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(GET, "/orgs/org/settings/immutable-releases", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationApi, Object> request = api -> api.getImmutableReleasesSettings("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(GET, "/orgs/org/settings/immutable-releases");
    }

    @Test
    void setImmutableReleasesSettings_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/settings/immutable-releases", GitHubApiStubSupport.noContent());

        run(api -> api.setImmutableReleasesSettings(
                "org", OrganizationsCatalogFixtures.setImmutableReleasesSettingsPayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/settings/immutable-releases");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/settings/immutable-releases",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.setImmutableReleasesSettingsPayload()));
        HTTP.verifyHeader(PUT, "/orgs/org/settings/immutable-releases", "Content-Type", "application/json");
    }

    @Test
    void setImmutableReleasesSettings_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/settings/immutable-releases", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationApi> request = api -> api.setImmutableReleasesSettings(
                "org", OrganizationsCatalogFixtures.setImmutableReleasesSettingsPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/settings/immutable-releases");
    }

    @Test
    void getImmutableReleasesSettingsRepositories_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/settings/immutable-releases/repositories",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                                GitHubImmutableReleasesSelectedRepositoriesPage.class,
                                "immutable-releases-selected-repositories-page.json"))
                        .header(
                                "Link",
                                "<" + base
                                        + "/orgs/org/settings/immutable-releases/repositories?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubImmutableReleasesSelectedRepositoriesPage.class,
                        "immutable-releases-selected-repositories-page.json")));

        final List<GitHubMinimalRepository> items =
                call(api -> api.getImmutableReleasesSettingsRepositories("org").all());

        final List<GitHubMinimalRepository> once =
                OrganizationsCatalogFixtures.immutableReleasesSelectedRepositoriesPage()
                        .repositories();
        assertThat(items)
                .containsExactlyElementsOf(
                        Stream.concat(once.stream(), once.stream()).toList());
        HTTP.verifyRequested(GET, "/orgs/org/settings/immutable-releases/repositories", 2);
    }

    @Test
    void setImmutableReleasesSettingsRepositories_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(PUT, "/orgs/org/settings/immutable-releases/repositories", GitHubApiStubSupport.noContent());

        run(api -> api.setImmutableReleasesSettingsRepositories(
                "org", OrganizationsCatalogFixtures.setImmutableReleasesSelectedRepositoriesPayload()));

        HTTP.verifyRequested(PUT, "/orgs/org/settings/immutable-releases/repositories");
        HTTP.verifyBody(
                PUT,
                "/orgs/org/settings/immutable-releases/repositories",
                GitHubApiStubSupport.json(
                        OrganizationsCatalogFixtures.setImmutableReleasesSelectedRepositoriesPayload()));
        HTTP.verifyHeader(
                PUT, "/orgs/org/settings/immutable-releases/repositories", "Content-Type", "application/json");
    }

    @Test
    void setImmutableReleasesSettingsRepositories_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(PUT, "/orgs/org/settings/immutable-releases/repositories", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationApi> request = api -> api.setImmutableReleasesSettingsRepositories(
                "org", OrganizationsCatalogFixtures.setImmutableReleasesSelectedRepositoriesPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/settings/immutable-releases/repositories");
    }

    @Test
    void enableSelectedRepositoryImmutableReleasesOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                PUT, "/orgs/org/settings/immutable-releases/repositories/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.enableSelectedRepositoryImmutableReleasesOrganization("org", 3_000_000_000L));

        HTTP.verifyRequested(PUT, "/orgs/org/settings/immutable-releases/repositories/3000000000");
        HTTP.verifyAbsentBody(PUT, "/orgs/org/settings/immutable-releases/repositories/3000000000");
    }

    @Test
    void enableSelectedRepositoryImmutableReleasesOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                PUT, "/orgs/org/settings/immutable-releases/repositories/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationApi> request =
                api -> api.enableSelectedRepositoryImmutableReleasesOrganization("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(PUT, "/orgs/org/settings/immutable-releases/repositories/3000000000");
    }

    @Test
    void disableSelectedRepositoryImmutableReleasesOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(
                DELETE,
                "/orgs/org/settings/immutable-releases/repositories/3000000000",
                GitHubApiStubSupport.noContent());

        run(api -> api.disableSelectedRepositoryImmutableReleasesOrganization("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/settings/immutable-releases/repositories/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/settings/immutable-releases/repositories/3000000000");
    }

    @Test
    void disableSelectedRepositoryImmutableReleasesOrganization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                DELETE,
                "/orgs/org/settings/immutable-releases/repositories/3000000000",
                GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationApi> request =
                api -> api.disableSelectedRepositoryImmutableReleasesOrganization("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/settings/immutable-releases/repositories/3000000000");
    }

    @Test
    void enableOrDisableSecurityProductOnAllOrgRepos_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(POST, "/orgs/org/dependency_graph/enable_all", GitHubApiStubSupport.noContent());

        run(api -> api.enableOrDisableSecurityProductOnAllOrgRepos(
                "org",
                GitHubOrganizationSecurityProduct.DEPENDENCY_GRAPH,
                GitHubOrganizationSecurityProductEnablement.ENABLE_ALL,
                OrganizationsCatalogFixtures.enableOrganizationSecurityProductPayload()));

        HTTP.verifyRequested(POST, "/orgs/org/dependency_graph/enable_all");
        HTTP.verifyBody(
                POST,
                "/orgs/org/dependency_graph/enable_all",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.enableOrganizationSecurityProductPayload()));
        HTTP.verifyHeader(POST, "/orgs/org/dependency_graph/enable_all", "Content-Type", "application/json");
    }

    @Test
    void enableOrDisableSecurityProductOnAllOrgRepos_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/dependency_graph/enable_all", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationApi> request = api -> api.enableOrDisableSecurityProductOnAllOrgRepos(
                "org",
                GitHubOrganizationSecurityProduct.DEPENDENCY_GRAPH,
                GitHubOrganizationSecurityProductEnablement.ENABLE_ALL,
                OrganizationsCatalogFixtures.enableOrganizationSecurityProductPayload());

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/dependency_graph/enable_all");
    }

    @Test
    void enableOrDisableSecurityProductOnAllOrgReposWithoutBody_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        HTTP.stub(POST, "/orgs/org/dependency_graph/enable_all", GitHubApiStubSupport.noContent());

        run(api -> api.enableOrDisableSecurityProductOnAllOrgRepos(
                "org",
                GitHubOrganizationSecurityProduct.DEPENDENCY_GRAPH,
                GitHubOrganizationSecurityProductEnablement.ENABLE_ALL));

        HTTP.verifyRequested(POST, "/orgs/org/dependency_graph/enable_all");
        HTTP.verifyAbsentBody(POST, "/orgs/org/dependency_graph/enable_all");
    }

    @Test
    void enableOrDisableSecurityProductOnAllOrgReposWithoutBody_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/dependency_graph/enable_all", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationApi> request = api -> api.enableOrDisableSecurityProductOnAllOrgRepos(
                "org",
                GitHubOrganizationSecurityProduct.DEPENDENCY_GRAPH,
                GitHubOrganizationSecurityProductEnablement.ENABLE_ALL);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/dependency_graph/enable_all");
    }

    @Test
    void listForAuthenticatedUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/user/orgs",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json")
                                        + "]")
                        .header("Link", "<" + base + "/user/orgs?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json") + "]"));

        final List<GitHubOrganizationSimple> items =
                call(api -> api.listForAuthenticatedUser().all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.organizationSimple(), CommonCatalogFixtures.organizationSimple());
        HTTP.verifyRequested(GET, "/user/orgs", 2);
    }

    @Test
    void listForUser_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/users/username/orgs",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json")
                                        + "]")
                        .header("Link", "<" + base + "/users/username/orgs?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json") + "]"));

        final List<GitHubOrganizationSimple> items =
                call(api -> api.listForUser("username").all());

        assertThat(items)
                .containsExactly(
                        CommonCatalogFixtures.organizationSimple(), CommonCatalogFixtures.organizationSimple());
        HTTP.verifyRequested(GET, "/users/username/orgs", 2);
    }

    @Test
    void getAuditLog_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/audit-log",
                GitHubApiStubSupport.okJson(
                                "[" + FileUtils.readString(GitHubAuditLogEvent.class, "audit-log-event.json") + "]")
                        .header("Link", "<" + base + "/orgs/org/audit-log?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubAuditLogEvent.class, "audit-log-event.json") + "]"));

        final List<GitHubAuditLogEvent> items =
                call(api -> api.getAuditLog("org").all());

        assertThat(items).containsExactly(CommonCatalogFixtures.auditLogEvent(), CommonCatalogFixtures.auditLogEvent());
        HTTP.verifyRequested(GET, "/orgs/org/audit-log", 2);
    }

    @Test
    void listSamlSsoAuthorizations_shouldReadTheNextPage_whenTheResponseNamesIt() throws Exception {
        final String base = GitHubApiStubSupport.baseUrl(HTTP);
        HTTP.stub(
                GET,
                "/orgs/org/credential-authorizations",
                GitHubApiStubSupport.okJson("["
                                + FileUtils.readString(
                                        GitHubCredentialAuthorization.class, "credential-authorization.json")
                                + "]")
                        .header("Link", "<" + base + "/orgs/org/credential-authorizations?page=2>; rel=\"next\""),
                GitHubApiStubSupport.okJson(
                        "[" + FileUtils.readString(GitHubCredentialAuthorization.class, "credential-authorization.json")
                                + "]"));

        final List<GitHubCredentialAuthorization> items =
                call(api -> api.listSamlSsoAuthorizations("org").all());

        assertThat(items)
                .containsExactly(
                        OrganizationsCatalogFixtures.credentialAuthorization(),
                        OrganizationsCatalogFixtures.credentialAuthorization());
        HTTP.verifyRequested(GET, "/orgs/org/credential-authorizations", 2);
    }

    @Test
    void revokeAllCredentialAuthorizations_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/credential-authorizations/revoke-all",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRevokeAllCredentialAuthorizationsResponse.class,
                        "revoke-all-credential-authorizations-response.json")));

        final GitHubRevokeAllCredentialAuthorizationsResponse result =
                call(api -> api.revokeAllCredentialAuthorizations("org"));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.revokeAllCredentialAuthorizationsResponse());
        HTTP.verifyRequested(POST, "/orgs/org/credential-authorizations/revoke-all");
        HTTP.verifyAbsentBody(POST, "/orgs/org/credential-authorizations/revoke-all");
    }

    @Test
    void revokeAllCredentialAuthorizations_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/credential-authorizations/revoke-all", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationApi, Object> request = api -> api.revokeAllCredentialAuthorizations("org");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/credential-authorizations/revoke-all");
    }

    @Test
    void revokeCredentialType_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/credential-authorizations/revoke-credential-type",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRevokeCredentialTypeResponse.class, "revoke-credential-type-response.json")));

        final GitHubRevokeCredentialTypeResponse result = call(
                api -> api.revokeCredentialType("org", OrganizationsCatalogFixtures.revokeCredentialTypePayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.revokeCredentialTypeResponse());
        HTTP.verifyRequested(POST, "/orgs/org/credential-authorizations/revoke-credential-type");
        HTTP.verifyBody(
                POST,
                "/orgs/org/credential-authorizations/revoke-credential-type",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.revokeCredentialTypePayload()));
        HTTP.verifyHeader(
                POST, "/orgs/org/credential-authorizations/revoke-credential-type", "Content-Type", "application/json");
    }

    @Test
    void revokeCredentialType_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/credential-authorizations/revoke-credential-type", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationApi, Object> request =
                api -> api.revokeCredentialType("org", OrganizationsCatalogFixtures.revokeCredentialTypePayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/credential-authorizations/revoke-credential-type");
    }

    @Test
    void removeSamlSsoAuthorization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        HTTP.stub(DELETE, "/orgs/org/credential-authorizations/3000000000", GitHubApiStubSupport.noContent());

        run(api -> api.removeSamlSsoAuthorization("org", 3_000_000_000L));

        HTTP.verifyRequested(DELETE, "/orgs/org/credential-authorizations/3000000000");
        HTTP.verifyAbsentBody(DELETE, "/orgs/org/credential-authorizations/3000000000");
    }

    @Test
    void removeSamlSsoAuthorization_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(DELETE, "/orgs/org/credential-authorizations/3000000000", GitHubApiStubSupport.notFound());
        final IoConsumer<GitHubOrganizationApi> request = api -> api.removeSamlSsoAuthorization("org", 3_000_000_000L);

        final Throwable thrown = catchThrowable(() -> run(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(DELETE, "/orgs/org/credential-authorizations/3000000000");
    }

    @Test
    void revokeCredentialAuthorizationsForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/credential-authorizations/username/revoke",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRevokeCredentialAuthorizationsForUserResponse.class,
                        "revoke-credential-authorizations-for-user-response.json")));

        final GitHubRevokeCredentialAuthorizationsForUserResponse result =
                call(api -> api.revokeCredentialAuthorizationsForUser("org", "username"));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.revokeCredentialAuthorizationsForUserResponse());
        HTTP.verifyRequested(POST, "/orgs/org/credential-authorizations/username/revoke");
        HTTP.verifyAbsentBody(POST, "/orgs/org/credential-authorizations/username/revoke");
    }

    @Test
    void revokeCredentialAuthorizationsForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(POST, "/orgs/org/credential-authorizations/username/revoke", GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationApi, Object> request =
                api -> api.revokeCredentialAuthorizationsForUser("org", "username");

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/credential-authorizations/username/revoke");
    }

    @Test
    void revokeCredentialTypeForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        HTTP.stub(
                POST,
                "/orgs/org/credential-authorizations/username/revoke-credential-type",
                GitHubApiStubSupport.okJson(FileUtils.readString(
                        GitHubRevokeCredentialTypeForUserResponse.class,
                        "revoke-credential-type-for-user-response.json")));

        final GitHubRevokeCredentialTypeForUserResponse result = call(api -> api.revokeCredentialTypeForUser(
                "org", "username", OrganizationsCatalogFixtures.revokeCredentialTypeForUserPayload()));

        assertThat(result).isEqualTo(OrganizationsCatalogFixtures.revokeCredentialTypeForUserResponse());
        HTTP.verifyRequested(POST, "/orgs/org/credential-authorizations/username/revoke-credential-type");
        HTTP.verifyBody(
                POST,
                "/orgs/org/credential-authorizations/username/revoke-credential-type",
                GitHubApiStubSupport.json(OrganizationsCatalogFixtures.revokeCredentialTypeForUserPayload()));
        HTTP.verifyHeader(
                POST,
                "/orgs/org/credential-authorizations/username/revoke-credential-type",
                "Content-Type",
                "application/json");
    }

    @Test
    void revokeCredentialTypeForUser_shouldAnswerNotFound_whenResponseIsNotFound() {
        HTTP.stub(
                POST,
                "/orgs/org/credential-authorizations/username/revoke-credential-type",
                GitHubApiStubSupport.notFound());
        final IoFunction<GitHubOrganizationApi, Object> request = api -> api.revokeCredentialTypeForUser(
                "org", "username", OrganizationsCatalogFixtures.revokeCredentialTypeForUserPayload());

        final Throwable thrown = catchThrowable(() -> call(request));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
        HTTP.verifyRequested(POST, "/orgs/org/credential-authorizations/username/revoke-credential-type");
    }
}
