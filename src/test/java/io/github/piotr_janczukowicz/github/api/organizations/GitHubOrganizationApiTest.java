package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubAuditLogEvent;
import io.github.piotr_janczukowicz.github.api.common.GitHubInstallation;
import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
import io.github.piotr_janczukowicz.github.api.common.GitHubOrganizationSimple;
import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.pagination.GitHubCursorRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPage;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageNumberRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubPageRequest;
import io.github.piotr_janczukowicz.github.pagination.GitHubSinceRequest;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubOrganizationApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubOrganizationApi api() {
        return new GitHubOrganizationApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubOrganizationApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void list_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json") + "]"));

        final GitHubPage<GitHubOrganizationSimple> page = api().list();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.organizationSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /organizations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void list_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json") + "]"));

        final GitHubPage<GitHubOrganizationSimple> page = api().list(GitHubSinceRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.organizationSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /organizations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("since", "2");
        });
    }

    @Test
    void list_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.list(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void list_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.list(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void get_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubOrganizationFull.class, "organization-full.json")));

        final Optional<GitHubOrganizationFull> result = api().get("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(OrganizationsCatalogFixtures.organizationFull());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void get_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubOrganizationFull> result = api().get("org");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void get_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.get(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void update_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubOrganizationFull.class, "organization-full.json")));

        final GitHubOrganizationFull result =
                api().update("org", OrganizationsCatalogFixtures.updateOrganizationPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationFull());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /orgs/org");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"billing_email\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void update_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().update("org", OrganizationsCatalogFixtures.updateOrganizationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void update_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.update("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void update_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationApi api = api();
        final GitHubUpdateOrganizationPayload payload = OrganizationsCatalogFixtures.updateOrganizationPayload();

        final Throwable thrown = catchThrowable(() -> api.update(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateWithoutBody_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubOrganizationFull.class, "organization-full.json")));

        final GitHubOrganizationFull result = api().update("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationFull());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /orgs/org");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void updateWithoutBody_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().update("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.update(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void delete_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().delete("org");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /orgs/org");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void delete_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().delete("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void delete_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.delete(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAppInstallations_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationInstallationsPage.class, "organization-installations-page.json")));

        final GitHubPage<GitHubInstallation> page = api().listAppInstallations("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(OrganizationsCatalogFixtures.organizationInstallationsPage()
                            .installations());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/installations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listAppInstallations_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationInstallationsPage.class, "organization-installations-page.json")));

        final GitHubPage<GitHubInstallation> page = api().listAppInstallations("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(OrganizationsCatalogFixtures.organizationInstallationsPage()
                            .installations());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/installations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listAppInstallations_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAppInstallations("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listAppInstallations_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listAppInstallations("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listAppInstallations_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listAppInstallations(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getImmutableReleasesSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubImmutableReleasesOrganizationSettings.class,
                                "immutable-releases-organization-settings.json")));

        final GitHubImmutableReleasesOrganizationSettings result = api().getImmutableReleasesSettings("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.immutableReleasesOrganizationSettings());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/settings/immutable-releases");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getImmutableReleasesSettings_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getImmutableReleasesSettings("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getImmutableReleasesSettings_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getImmutableReleasesSettings(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setImmutableReleasesSettings_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setImmutableReleasesSettings("org", OrganizationsCatalogFixtures.setImmutableReleasesSettingsPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/settings/immutable-releases");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"enforced_repositories\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setImmutableReleasesSettings_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setImmutableReleasesSettings(
                        "org", OrganizationsCatalogFixtures.setImmutableReleasesSettingsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setImmutableReleasesSettings_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setImmutableReleasesSettings("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setImmutableReleasesSettings_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationApi api = api();
        final GitHubSetImmutableReleasesSettingsPayload payload =
                OrganizationsCatalogFixtures.setImmutableReleasesSettingsPayload();

        final Throwable thrown = catchThrowable(() -> api.setImmutableReleasesSettings(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getImmutableReleasesSettingsRepositories_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubImmutableReleasesSelectedRepositoriesPage.class,
                                "immutable-releases-selected-repositories-page.json")));

        final GitHubPage<GitHubMinimalRepository> page = api().getImmutableReleasesSettingsRepositories("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(OrganizationsCatalogFixtures.immutableReleasesSelectedRepositoriesPage()
                            .repositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/settings/immutable-releases/repositories");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getImmutableReleasesSettingsRepositories_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubImmutableReleasesSelectedRepositoriesPage.class,
                                "immutable-releases-selected-repositories-page.json")));

        final GitHubPage<GitHubMinimalRepository> page =
                api().getImmutableReleasesSettingsRepositories("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(OrganizationsCatalogFixtures.immutableReleasesSelectedRepositoriesPage()
                            .repositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/settings/immutable-releases/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void getImmutableReleasesSettingsRepositories_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getImmutableReleasesSettingsRepositories("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getImmutableReleasesSettingsRepositories_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.getImmutableReleasesSettingsRepositories("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getImmutableReleasesSettingsRepositories_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getImmutableReleasesSettingsRepositories(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setImmutableReleasesSettingsRepositories_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setImmutableReleasesSettingsRepositories(
                        "org", OrganizationsCatalogFixtures.setImmutableReleasesSelectedRepositoriesPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/settings/immutable-releases/repositories");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_repository_ids\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setImmutableReleasesSettingsRepositories_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setImmutableReleasesSettingsRepositories(
                        "org", OrganizationsCatalogFixtures.setImmutableReleasesSelectedRepositoriesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setImmutableReleasesSettingsRepositories_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setImmutableReleasesSettingsRepositories("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setImmutableReleasesSettingsRepositories_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubOrganizationApi api = api();
        final GitHubSetImmutableReleasesSelectedRepositoriesPayload payload =
                OrganizationsCatalogFixtures.setImmutableReleasesSelectedRepositoriesPayload();

        final Throwable thrown = catchThrowable(() -> api.setImmutableReleasesSettingsRepositories(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void enableSelectedRepositoryImmutableReleasesOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().enableSelectedRepositoryImmutableReleasesOrganization("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/settings/immutable-releases/repositories/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void enableSelectedRepositoryImmutableReleasesOrganization_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().enableSelectedRepositoryImmutableReleasesOrganization("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void enableSelectedRepositoryImmutableReleasesOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.enableSelectedRepositoryImmutableReleasesOrganization(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void disableSelectedRepositoryImmutableReleasesOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().disableSelectedRepositoryImmutableReleasesOrganization("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/settings/immutable-releases/repositories/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void disableSelectedRepositoryImmutableReleasesOrganization_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().disableSelectedRepositoryImmutableReleasesOrganization("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void disableSelectedRepositoryImmutableReleasesOrganization_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.disableSelectedRepositoryImmutableReleasesOrganization(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void enableOrDisableSecurityProductOnAllOrgRepos_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().enableOrDisableSecurityProductOnAllOrgRepos(
                        "org",
                        GitHubOrganizationSecurityProduct.DEPENDENCY_GRAPH,
                        GitHubOrganizationSecurityProductEnablement.ENABLE_ALL,
                        OrganizationsCatalogFixtures.enableOrganizationSecurityProductPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/dependency_graph/enable_all");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"query_suite\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void enableOrDisableSecurityProductOnAllOrgRepos_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().enableOrDisableSecurityProductOnAllOrgRepos(
                        "org",
                        GitHubOrganizationSecurityProduct.DEPENDENCY_GRAPH,
                        GitHubOrganizationSecurityProductEnablement.ENABLE_ALL,
                        OrganizationsCatalogFixtures.enableOrganizationSecurityProductPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void enableOrDisableSecurityProductOnAllOrgRepos_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.enableOrDisableSecurityProductOnAllOrgRepos(
                "org",
                GitHubOrganizationSecurityProduct.DEPENDENCY_GRAPH,
                GitHubOrganizationSecurityProductEnablement.ENABLE_ALL,
                null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void enableOrDisableSecurityProductOnAllOrgRepos_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubOrganizationApi api = api();
        final GitHubEnableOrganizationSecurityProductPayload payload =
                OrganizationsCatalogFixtures.enableOrganizationSecurityProductPayload();

        final Throwable thrown = catchThrowable(() -> api.enableOrDisableSecurityProductOnAllOrgRepos(
                value,
                GitHubOrganizationSecurityProduct.DEPENDENCY_GRAPH,
                GitHubOrganizationSecurityProductEnablement.ENABLE_ALL,
                payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void enableOrDisableSecurityProductOnAllOrgReposWithoutBody_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().enableOrDisableSecurityProductOnAllOrgRepos(
                        "org",
                        GitHubOrganizationSecurityProduct.DEPENDENCY_GRAPH,
                        GitHubOrganizationSecurityProductEnablement.ENABLE_ALL);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/dependency_graph/enable_all");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void enableOrDisableSecurityProductOnAllOrgReposWithoutBody_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().enableOrDisableSecurityProductOnAllOrgRepos(
                        "org",
                        GitHubOrganizationSecurityProduct.DEPENDENCY_GRAPH,
                        GitHubOrganizationSecurityProductEnablement.ENABLE_ALL));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void enableOrDisableSecurityProductOnAllOrgReposWithoutBody_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.enableOrDisableSecurityProductOnAllOrgRepos(
                value,
                GitHubOrganizationSecurityProduct.DEPENDENCY_GRAPH,
                GitHubOrganizationSecurityProductEnablement.ENABLE_ALL));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForAuthenticatedUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json") + "]"));

        final GitHubPage<GitHubOrganizationSimple> page = api().listForAuthenticatedUser();
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.organizationSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/orgs");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForAuthenticatedUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json") + "]"));

        final GitHubPage<GitHubOrganizationSimple> page = api().listForAuthenticatedUser(GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.organizationSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /user/orgs");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listForAuthenticatedUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForAuthenticatedUser(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForAuthenticatedUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listForAuthenticatedUser(request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForUser_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json") + "]"));

        final GitHubPage<GitHubOrganizationSimple> page = api().listForUser("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.organizationSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/orgs");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listForUser_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubOrganizationSimple.class, "organization-simple.json") + "]"));

        final GitHubPage<GitHubOrganizationSimple> page = api().listForUser("username", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.organizationSimple());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /users/username/orgs");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listForUser_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForUser("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listForUser_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listForUser("username", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listForUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAuditLog_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationApi otherFlavor =
                new GitHubOrganizationApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAuditLog("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getAuditLog_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationApi otherFlavor =
                new GitHubOrganizationApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getAuditLog("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getAuditLog_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubAuditLogEvent.class, "audit-log-event.json") + "]"));

        final GitHubPage<GitHubAuditLogEvent> page = api().getAuditLog("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.auditLogEvent());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/audit-log");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void getAuditLog_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubAuditLogEvent.class, "audit-log-event.json") + "]"));

        final GitHubPage<GitHubAuditLogEvent> page =
                api().getAuditLog("org", OrganizationsCatalogFixtures.getAuditLogFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.auditLogEvent());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/audit-log");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("phrase", "phrase");
        });
    }

    @Test
    void getAuditLog_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubAuditLogEvent.class, "audit-log-event.json") + "]"));

        final GitHubPage<GitHubAuditLogEvent> page = api().getAuditLog("org", GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.auditLogEvent());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/audit-log");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
        });
    }

    @Test
    void getAuditLog_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, "[" + FileUtils.readString(GitHubAuditLogEvent.class, "audit-log-event.json") + "]"));

        final GitHubPage<GitHubAuditLogEvent> page = api().getAuditLog(
                        "org", OrganizationsCatalogFixtures.getAuditLogFilter(), GitHubCursorRequest.after("c"));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(CommonCatalogFixtures.auditLogEvent());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/audit-log");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("after", "c");
            softly.assertThat(request.uri()).hasParameter("phrase", "phrase");
        });
    }

    @Test
    void getAuditLog_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAuditLog("org", (GitHubGetAuditLogFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAuditLog_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAuditLog("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getAuditLog_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byPage();

        final Throwable thrown = catchThrowable(() -> api.getAuditLog("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a PAGE page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getAuditLog_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getAuditLog(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSamlSsoAuthorizations_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationApi otherFlavor =
                new GitHubOrganizationApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listSamlSsoAuthorizations("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listSamlSsoAuthorizations_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationApi otherFlavor =
                new GitHubOrganizationApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listSamlSsoAuthorizations("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listSamlSsoAuthorizations_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubCredentialAuthorization.class, "credential-authorization.json")
                                + "]"));

        final GitHubPage<GitHubCredentialAuthorization> page = api().listSamlSsoAuthorizations("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.credentialAuthorization());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/credential-authorizations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listSamlSsoAuthorizations_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubCredentialAuthorization.class, "credential-authorization.json")
                                + "]"));

        final GitHubPage<GitHubCredentialAuthorization> page =
                api().listSamlSsoAuthorizations("org", OrganizationsCatalogFixtures.listSamlSsoAuthorizationsFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.credentialAuthorization());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/credential-authorizations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("login", "login");
        });
    }

    @Test
    void listSamlSsoAuthorizations_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubCredentialAuthorization.class, "credential-authorization.json")
                                + "]"));

        final GitHubPage<GitHubCredentialAuthorization> page =
                api().listSamlSsoAuthorizations("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.credentialAuthorization());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/credential-authorizations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listSamlSsoAuthorizations_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubCredentialAuthorization.class, "credential-authorization.json")
                                + "]"));

        final GitHubPage<GitHubCredentialAuthorization> page = api().listSamlSsoAuthorizations(
                        "org",
                        OrganizationsCatalogFixtures.listSamlSsoAuthorizationsFilter(),
                        GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.credentialAuthorization());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/credential-authorizations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("login", "login");
        });
    }

    @Test
    void listSamlSsoAuthorizations_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.listSamlSsoAuthorizations("org", (GitHubListSamlSsoAuthorizationsFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSamlSsoAuthorizations_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSamlSsoAuthorizations("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listSamlSsoAuthorizations_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listSamlSsoAuthorizations("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listSamlSsoAuthorizations_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listSamlSsoAuthorizations(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revokeAllCredentialAuthorizations_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationApi otherFlavor =
                new GitHubOrganizationApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.revokeAllCredentialAuthorizations("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void revokeAllCredentialAuthorizations_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationApi otherFlavor =
                new GitHubOrganizationApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.revokeAllCredentialAuthorizations("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void revokeAllCredentialAuthorizations_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRevokeAllCredentialAuthorizationsResponse.class,
                                "revoke-all-credential-authorizations-response.json")));

        final GitHubRevokeAllCredentialAuthorizationsResponse result = api().revokeAllCredentialAuthorizations("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(OrganizationsCatalogFixtures.revokeAllCredentialAuthorizationsResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/credential-authorizations/revoke-all");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void revokeAllCredentialAuthorizations_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().revokeAllCredentialAuthorizations("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void revokeAllCredentialAuthorizations_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revokeAllCredentialAuthorizations(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revokeCredentialType_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationApi otherFlavor =
                new GitHubOrganizationApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.revokeCredentialType("org", OrganizationsCatalogFixtures.revokeCredentialTypePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void revokeCredentialType_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationApi otherFlavor =
                new GitHubOrganizationApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.revokeCredentialType("org", OrganizationsCatalogFixtures.revokeCredentialTypePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void revokeCredentialType_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRevokeCredentialTypeResponse.class, "revoke-credential-type-response.json")));

        final GitHubRevokeCredentialTypeResponse result =
                api().revokeCredentialType("org", OrganizationsCatalogFixtures.revokeCredentialTypePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.revokeCredentialTypeResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/credential-authorizations/revoke-credential-type");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"credential_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void revokeCredentialType_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().revokeCredentialType("org", OrganizationsCatalogFixtures.revokeCredentialTypePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void revokeCredentialType_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revokeCredentialType("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void revokeCredentialType_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationApi api = api();
        final GitHubRevokeCredentialTypePayload payload = OrganizationsCatalogFixtures.revokeCredentialTypePayload();

        final Throwable thrown = catchThrowable(() -> api.revokeCredentialType(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeSamlSsoAuthorization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationApi otherFlavor =
                new GitHubOrganizationApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeSamlSsoAuthorization("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeSamlSsoAuthorization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationApi otherFlavor =
                new GitHubOrganizationApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeSamlSsoAuthorization("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeSamlSsoAuthorization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeSamlSsoAuthorization("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/credential-authorizations/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void removeSamlSsoAuthorization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removeSamlSsoAuthorization("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeSamlSsoAuthorization_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.removeSamlSsoAuthorization(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revokeCredentialAuthorizationsForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationApi otherFlavor =
                new GitHubOrganizationApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.revokeCredentialAuthorizationsForUser("org", "username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void revokeCredentialAuthorizationsForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationApi otherFlavor =
                new GitHubOrganizationApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.revokeCredentialAuthorizationsForUser("org", "username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void revokeCredentialAuthorizationsForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRevokeCredentialAuthorizationsForUserResponse.class,
                                "revoke-credential-authorizations-for-user-response.json")));

        final GitHubRevokeCredentialAuthorizationsForUserResponse result =
                api().revokeCredentialAuthorizationsForUser("org", "username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(OrganizationsCatalogFixtures.revokeCredentialAuthorizationsForUserResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/credential-authorizations/username/revoke");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void revokeCredentialAuthorizationsForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().revokeCredentialAuthorizationsForUser("org", "username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void revokeCredentialAuthorizationsForUser_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revokeCredentialAuthorizationsForUser(value, "username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revokeCredentialTypeForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationApi otherFlavor =
                new GitHubOrganizationApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.revokeCredentialTypeForUser(
                "org", "username", OrganizationsCatalogFixtures.revokeCredentialTypeForUserPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void revokeCredentialTypeForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationApi otherFlavor =
                new GitHubOrganizationApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.revokeCredentialTypeForUser(
                "org", "username", OrganizationsCatalogFixtures.revokeCredentialTypeForUserPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void revokeCredentialTypeForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRevokeCredentialTypeForUserResponse.class,
                                "revoke-credential-type-for-user-response.json")));

        final GitHubRevokeCredentialTypeForUserResponse result = api().revokeCredentialTypeForUser(
                        "org", "username", OrganizationsCatalogFixtures.revokeCredentialTypeForUserPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.revokeCredentialTypeForUserResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/credential-authorizations/username/revoke-credential-type");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"credential_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void revokeCredentialTypeForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().revokeCredentialTypeForUser(
                        "org", "username", OrganizationsCatalogFixtures.revokeCredentialTypeForUserPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void revokeCredentialTypeForUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revokeCredentialTypeForUser("org", "username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void revokeCredentialTypeForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationApi api = api();
        final GitHubRevokeCredentialTypeForUserPayload payload =
                OrganizationsCatalogFixtures.revokeCredentialTypeForUserPayload();

        final Throwable thrown = catchThrowable(() -> api.revokeCredentialTypeForUser(value, "username", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
