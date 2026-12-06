package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubInstallation;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.List;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubEnterpriseAdminOrganizationInstallationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminOrganizationInstallationsApi api() {
        return new GitHubEnterpriseAdminOrganizationInstallationsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminOrganizationInstallationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void installableOrganizations_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminOrganizationInstallationsApi otherFlavor =
                new GitHubEnterpriseAdminOrganizationInstallationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.installableOrganizations("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void installableOrganizations_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi otherFlavor =
                new GitHubEnterpriseAdminOrganizationInstallationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.installableOrganizations("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void installableOrganizations_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubInstallableOrganization.class, "installable-organization.json")
                                + "]"));

        final GitHubPage<GitHubInstallableOrganization> page = api().installableOrganizations("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.installableOrganization());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/apps/installable_organizations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void installableOrganizations_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubInstallableOrganization.class, "installable-organization.json")
                                + "]"));

        final GitHubPage<GitHubInstallableOrganization> page =
                api().installableOrganizations("enterprise", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.installableOrganization());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/apps/installable_organizations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void installableOrganizations_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.installableOrganizations("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void installableOrganizations_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.installableOrganizations("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void installableOrganizations_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.installableOrganizations(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void installableOrganizationAccessibleRepositories_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminOrganizationInstallationsApi otherFlavor =
                new GitHubEnterpriseAdminOrganizationInstallationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.installableOrganizationAccessibleRepositories("enterprise", "org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void installableOrganizationAccessibleRepositories_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi otherFlavor =
                new GitHubEnterpriseAdminOrganizationInstallationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.installableOrganizationAccessibleRepositories("enterprise", "org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void installableOrganizationAccessibleRepositories_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubAccessibleRepository.class, "accessible-repository.json")
                                + "]"));

        final GitHubPage<GitHubAccessibleRepository> page =
                api().installableOrganizationAccessibleRepositories("enterprise", "org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.accessibleRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "GET /enterprises/enterprise/apps/installable_organizations/org/accessible_repositories");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void installableOrganizationAccessibleRepositories_shouldReturnTheFirstPage_whenAPageRequestIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubAccessibleRepository.class, "accessible-repository.json")
                                + "]"));

        final GitHubPage<GitHubAccessibleRepository> page =
                api().installableOrganizationAccessibleRepositories("enterprise", "org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.accessibleRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "GET /enterprises/enterprise/apps/installable_organizations/org/accessible_repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void installableOrganizationAccessibleRepositories_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.installableOrganizationAccessibleRepositories("enterprise", "org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void installableOrganizationAccessibleRepositories_shouldRefuse_whenThePageRequestKindIsUnsupported()
            throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.installableOrganizationAccessibleRepositories("enterprise", "org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void installableOrganizationAccessibleRepositories_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.installableOrganizationAccessibleRepositories(value, "org"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void organizationInstallations_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminOrganizationInstallationsApi otherFlavor =
                new GitHubEnterpriseAdminOrganizationInstallationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.organizationInstallations("enterprise", "org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void organizationInstallations_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi otherFlavor =
                new GitHubEnterpriseAdminOrganizationInstallationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.organizationInstallations("enterprise", "org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void organizationInstallations_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubEnterpriseOrganizationInstallation.class,
                                        "enterprise-organization-installation.json")
                                + "]"));

        final GitHubPage<GitHubEnterpriseOrganizationInstallation> page =
                api().organizationInstallations("enterprise", "org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(EnterpriseAdminCatalogFixtures.enterpriseOrganizationInstallation());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/apps/organizations/org/installations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void organizationInstallations_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubEnterpriseOrganizationInstallation.class,
                                        "enterprise-organization-installation.json")
                                + "]"));

        final GitHubPage<GitHubEnterpriseOrganizationInstallation> page =
                api().organizationInstallations("enterprise", "org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactly(EnterpriseAdminCatalogFixtures.enterpriseOrganizationInstallation());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/apps/organizations/org/installations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void organizationInstallations_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.organizationInstallations("enterprise", "org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void organizationInstallations_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.organizationInstallations("enterprise", "org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void organizationInstallations_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.organizationInstallations(value, "org"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createInstallation_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminOrganizationInstallationsApi otherFlavor =
                new GitHubEnterpriseAdminOrganizationInstallationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createInstallation(
                "enterprise", "org", EnterpriseAdminCatalogFixtures.createInstallationPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createInstallation_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi otherFlavor =
                new GitHubEnterpriseAdminOrganizationInstallationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createInstallation(
                "enterprise", "org", EnterpriseAdminCatalogFixtures.createInstallationPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createInstallation_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubInstallation.class, "installation.json")));

        final GitHubInstallation result = api().createInstallation(
                        "enterprise", "org", EnterpriseAdminCatalogFixtures.createInstallationPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.installation());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/apps/organizations/org/installations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"client_id\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createInstallation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createInstallation(
                        "enterprise", "org", EnterpriseAdminCatalogFixtures.createInstallationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createInstallation_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createInstallation("enterprise", "org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createInstallation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();
        final GitHubCreateInstallationPayload payload = EnterpriseAdminCatalogFixtures.createInstallationPayload();

        final Throwable thrown = catchThrowable(() -> api.createInstallation(value, "org", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteInstallation_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminOrganizationInstallationsApi otherFlavor =
                new GitHubEnterpriseAdminOrganizationInstallationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteInstallation("enterprise", "org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteInstallation_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi otherFlavor =
                new GitHubEnterpriseAdminOrganizationInstallationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteInstallation("enterprise", "org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteInstallation_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteInstallation("enterprise", "org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/apps/organizations/org/installations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteInstallation_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteInstallation("enterprise", "org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteInstallation_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteInstallation(value, "org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void organizationInstallationRepositories_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminOrganizationInstallationsApi otherFlavor =
                new GitHubEnterpriseAdminOrganizationInstallationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.organizationInstallationRepositories("enterprise", "org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void organizationInstallationRepositories_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi otherFlavor =
                new GitHubEnterpriseAdminOrganizationInstallationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.organizationInstallationRepositories("enterprise", "org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void organizationInstallationRepositories_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubAccessibleRepository.class, "accessible-repository.json")
                                + "]"));

        final GitHubPage<GitHubAccessibleRepository> page =
                api().organizationInstallationRepositories("enterprise", "org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.accessibleRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "GET /enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void organizationInstallationRepositories_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubAccessibleRepository.class, "accessible-repository.json")
                                + "]"));

        final GitHubPage<GitHubAccessibleRepository> page = api().organizationInstallationRepositories(
                        "enterprise", "org", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(EnterpriseAdminCatalogFixtures.accessibleRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "GET /enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void organizationInstallationRepositories_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.organizationInstallationRepositories("enterprise", "org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void organizationInstallationRepositories_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(
                () -> api.organizationInstallationRepositories("enterprise", "org", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void organizationInstallationRepositories_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.organizationInstallationRepositories(value, "org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void changeInstallationRepositoryAccessSelection_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminOrganizationInstallationsApi otherFlavor =
                new GitHubEnterpriseAdminOrganizationInstallationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.changeInstallationRepositoryAccessSelection(
                "enterprise",
                "org",
                3_000_000_000L,
                EnterpriseAdminCatalogFixtures.changeRepositoryAccessSelectionPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void changeInstallationRepositoryAccessSelection_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi otherFlavor =
                new GitHubEnterpriseAdminOrganizationInstallationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.changeInstallationRepositoryAccessSelection(
                "enterprise",
                "org",
                3_000_000_000L,
                EnterpriseAdminCatalogFixtures.changeRepositoryAccessSelectionPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void changeInstallationRepositoryAccessSelection_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubInstallation.class, "installation.json")));

        final GitHubInstallation result = api().changeInstallationRepositoryAccessSelection(
                        "enterprise",
                        "org",
                        3_000_000_000L,
                        EnterpriseAdminCatalogFixtures.changeRepositoryAccessSelectionPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.installation());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "PATCH /enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"repository_selection\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void changeInstallationRepositoryAccessSelection_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().changeInstallationRepositoryAccessSelection(
                        "enterprise",
                        "org",
                        3_000_000_000L,
                        EnterpriseAdminCatalogFixtures.changeRepositoryAccessSelectionPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void changeInstallationRepositoryAccessSelection_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.changeInstallationRepositoryAccessSelection("enterprise", "org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void changeInstallationRepositoryAccessSelection_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();
        final GitHubChangeRepositoryAccessSelectionPayload payload =
                EnterpriseAdminCatalogFixtures.changeRepositoryAccessSelectionPayload();

        final Throwable thrown = catchThrowable(
                () -> api.changeInstallationRepositoryAccessSelection(value, "org", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void grantRepositoryAccessToInstallation_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminOrganizationInstallationsApi otherFlavor =
                new GitHubEnterpriseAdminOrganizationInstallationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.grantRepositoryAccessToInstallation(
                "enterprise", "org", 3_000_000_000L, EnterpriseAdminCatalogFixtures.grantRepositoryAccessPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void grantRepositoryAccessToInstallation_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi otherFlavor =
                new GitHubEnterpriseAdminOrganizationInstallationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.grantRepositoryAccessToInstallation(
                "enterprise", "org", 3_000_000_000L, EnterpriseAdminCatalogFixtures.grantRepositoryAccessPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void grantRepositoryAccessToInstallation_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubAccessibleRepository.class, "accessible-repository.json")
                                + "]"));

        final List<GitHubAccessibleRepository> result = api().grantRepositoryAccessToInstallation(
                        "enterprise",
                        "org",
                        3_000_000_000L,
                        EnterpriseAdminCatalogFixtures.grantRepositoryAccessPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.accessibleRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "PATCH /enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories/add");
        });
    }

    @Test
    void grantRepositoryAccessToInstallation_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.grantRepositoryAccessToInstallation("enterprise", "org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void grantRepositoryAccessToInstallation_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();
        final GitHubGrantRepositoryAccessPayload payload =
                EnterpriseAdminCatalogFixtures.grantRepositoryAccessPayload();

        final Throwable thrown =
                catchThrowable(() -> api.grantRepositoryAccessToInstallation(value, "org", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeRepositoryAccessToInstallation_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminOrganizationInstallationsApi otherFlavor =
                new GitHubEnterpriseAdminOrganizationInstallationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeRepositoryAccessToInstallation(
                "enterprise", "org", 3_000_000_000L, EnterpriseAdminCatalogFixtures.removeRepositoryAccessPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeRepositoryAccessToInstallation_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi otherFlavor =
                new GitHubEnterpriseAdminOrganizationInstallationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeRepositoryAccessToInstallation(
                "enterprise", "org", 3_000_000_000L, EnterpriseAdminCatalogFixtures.removeRepositoryAccessPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeRepositoryAccessToInstallation_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubAccessibleRepository.class, "accessible-repository.json")
                                + "]"));

        final List<GitHubAccessibleRepository> result = api().removeRepositoryAccessToInstallation(
                        "enterprise",
                        "org",
                        3_000_000_000L,
                        EnterpriseAdminCatalogFixtures.removeRepositoryAccessPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(EnterpriseAdminCatalogFixtures.accessibleRepository());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo(
                            "PATCH /enterprises/enterprise/apps/organizations/org/installations/3000000000/repositories/remove");
        });
    }

    @Test
    void removeRepositoryAccessToInstallation_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.removeRepositoryAccessToInstallation("enterprise", "org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeRepositoryAccessToInstallation_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminOrganizationInstallationsApi api = api();
        final GitHubRemoveRepositoryAccessPayload payload =
                EnterpriseAdminCatalogFixtures.removeRepositoryAccessPayload();

        final Throwable thrown =
                catchThrowable(() -> api.removeRepositoryAccessToInstallation(value, "org", 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
