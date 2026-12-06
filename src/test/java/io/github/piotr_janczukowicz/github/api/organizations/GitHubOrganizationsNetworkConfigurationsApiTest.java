package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.CommonCatalogFixtures;
import io.github.piotr_janczukowicz.github.api.common.GitHubNetworkConfiguration;
import io.github.piotr_janczukowicz.github.api.common.GitHubNetworkSettings;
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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubOrganizationsNetworkConfigurationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubOrganizationsNetworkConfigurationsApi api() {
        return new GitHubOrganizationsNetworkConfigurationsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubOrganizationsNetworkConfigurationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listNetworkConfigurationsForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsNetworkConfigurationsApi otherFlavor = new GitHubOrganizationsNetworkConfigurationsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listNetworkConfigurationsForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listNetworkConfigurationsForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsNetworkConfigurationsApi otherFlavor = new GitHubOrganizationsNetworkConfigurationsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listNetworkConfigurationsForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listNetworkConfigurationsForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubNetworkConfigurationsPage.class, "network-configurations-page.json")));

        final GitHubPage<GitHubNetworkConfiguration> page = api().listNetworkConfigurationsForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(OrganizationsCatalogFixtures.networkConfigurationsPage()
                            .networkConfigurations());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/settings/network-configurations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listNetworkConfigurationsForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubNetworkConfigurationsPage.class, "network-configurations-page.json")));

        final GitHubPage<GitHubNetworkConfiguration> page =
                api().listNetworkConfigurationsForOrg("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(OrganizationsCatalogFixtures.networkConfigurationsPage()
                            .networkConfigurations());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/settings/network-configurations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listNetworkConfigurationsForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationsNetworkConfigurationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNetworkConfigurationsForOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNetworkConfigurationsForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationsNetworkConfigurationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listNetworkConfigurationsForOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listNetworkConfigurationsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsNetworkConfigurationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNetworkConfigurationsForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createNetworkConfigurationForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsNetworkConfigurationsApi otherFlavor = new GitHubOrganizationsNetworkConfigurationsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createNetworkConfigurationForOrg(
                "org", OrganizationsCatalogFixtures.createNetworkConfigurationPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createNetworkConfigurationForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsNetworkConfigurationsApi otherFlavor = new GitHubOrganizationsNetworkConfigurationsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createNetworkConfigurationForOrg(
                "org", OrganizationsCatalogFixtures.createNetworkConfigurationPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createNetworkConfigurationForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubNetworkConfiguration.class, "network-configuration.json")));

        final GitHubNetworkConfiguration result = api().createNetworkConfigurationForOrg(
                        "org", OrganizationsCatalogFixtures.createNetworkConfigurationPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.networkConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /orgs/org/settings/network-configurations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createNetworkConfigurationForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createNetworkConfigurationForOrg(
                        "org", OrganizationsCatalogFixtures.createNetworkConfigurationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createNetworkConfigurationForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsNetworkConfigurationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createNetworkConfigurationForOrg("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createNetworkConfigurationForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsNetworkConfigurationsApi api = api();
        final GitHubCreateNetworkConfigurationPayload payload =
                OrganizationsCatalogFixtures.createNetworkConfigurationPayload();

        final Throwable thrown = catchThrowable(() -> api.createNetworkConfigurationForOrg(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getNetworkConfigurationForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsNetworkConfigurationsApi otherFlavor = new GitHubOrganizationsNetworkConfigurationsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getNetworkConfigurationForOrg("org", "network_configuration_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getNetworkConfigurationForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsNetworkConfigurationsApi otherFlavor = new GitHubOrganizationsNetworkConfigurationsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getNetworkConfigurationForOrg("org", "network_configuration_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getNetworkConfigurationForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubNetworkConfiguration.class, "network-configuration.json")));

        final Optional<GitHubNetworkConfiguration> result =
                api().getNetworkConfigurationForOrg("org", "network_configuration_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.networkConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/settings/network-configurations/network_configuration_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getNetworkConfigurationForOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubNetworkConfiguration> result =
                api().getNetworkConfigurationForOrg("org", "network_configuration_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getNetworkConfigurationForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsNetworkConfigurationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getNetworkConfigurationForOrg(value, "network_configuration_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateNetworkConfigurationForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsNetworkConfigurationsApi otherFlavor = new GitHubOrganizationsNetworkConfigurationsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateNetworkConfigurationForOrg(
                "org", "network_configuration_id", OrganizationsCatalogFixtures.updateNetworkConfigurationPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateNetworkConfigurationForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsNetworkConfigurationsApi otherFlavor = new GitHubOrganizationsNetworkConfigurationsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateNetworkConfigurationForOrg(
                "org", "network_configuration_id", OrganizationsCatalogFixtures.updateNetworkConfigurationPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateNetworkConfigurationForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubNetworkConfiguration.class, "network-configuration.json")));

        final GitHubNetworkConfiguration result = api().updateNetworkConfigurationForOrg(
                        "org",
                        "network_configuration_id",
                        OrganizationsCatalogFixtures.updateNetworkConfigurationPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.networkConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/settings/network-configurations/network_configuration_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateNetworkConfigurationForOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateNetworkConfigurationForOrg(
                        "org",
                        "network_configuration_id",
                        OrganizationsCatalogFixtures.updateNetworkConfigurationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateNetworkConfigurationForOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsNetworkConfigurationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateNetworkConfigurationForOrg("org", "network_configuration_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateNetworkConfigurationForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsNetworkConfigurationsApi api = api();
        final GitHubUpdateNetworkConfigurationPayload payload =
                OrganizationsCatalogFixtures.updateNetworkConfigurationPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateNetworkConfigurationForOrg(value, "network_configuration_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteNetworkConfigurationFromOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsNetworkConfigurationsApi otherFlavor = new GitHubOrganizationsNetworkConfigurationsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteNetworkConfigurationFromOrg("org", "network_configuration_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteNetworkConfigurationFromOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsNetworkConfigurationsApi otherFlavor = new GitHubOrganizationsNetworkConfigurationsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.deleteNetworkConfigurationFromOrg("org", "network_configuration_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteNetworkConfigurationFromOrg_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteNetworkConfigurationFromOrg("org", "network_configuration_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/settings/network-configurations/network_configuration_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteNetworkConfigurationFromOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().deleteNetworkConfigurationFromOrg("org", "network_configuration_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteNetworkConfigurationFromOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsNetworkConfigurationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteNetworkConfigurationFromOrg(value, "network_configuration_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getNetworkSettingsForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsNetworkConfigurationsApi otherFlavor = new GitHubOrganizationsNetworkConfigurationsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getNetworkSettingsForOrg("org", "network_settings_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getNetworkSettingsForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsNetworkConfigurationsApi otherFlavor = new GitHubOrganizationsNetworkConfigurationsApi(
                GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getNetworkSettingsForOrg("org", "network_settings_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getNetworkSettingsForOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubNetworkSettings.class, "network-settings.json")));

        final Optional<GitHubNetworkSettings> result = api().getNetworkSettingsForOrg("org", "network_settings_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.networkSettings());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/settings/network-settings/network_settings_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getNetworkSettingsForOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubNetworkSettings> result = api().getNetworkSettingsForOrg("org", "network_settings_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getNetworkSettingsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsNetworkConfigurationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getNetworkSettingsForOrg(value, "network_settings_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
