package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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
class GitHubEnterpriseAdminNetworkConfigurationsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminNetworkConfigurationsApi api() {
        return new GitHubEnterpriseAdminNetworkConfigurationsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminNetworkConfigurationsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listNetworkConfigurationsForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminNetworkConfigurationsApi otherFlavor =
                new GitHubEnterpriseAdminNetworkConfigurationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listNetworkConfigurationsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listNetworkConfigurationsForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminNetworkConfigurationsApi otherFlavor =
                new GitHubEnterpriseAdminNetworkConfigurationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listNetworkConfigurationsForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listNetworkConfigurationsForEnterprise_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubEnterpriseNetworkConfigurationsPage.class,
                                "enterprise-network-configurations-page.json")));

        final GitHubPage<GitHubNetworkConfiguration> page = api().listNetworkConfigurationsForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(EnterpriseAdminCatalogFixtures.enterpriseNetworkConfigurationsPage()
                            .networkConfigurations());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/network-configurations");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listNetworkConfigurationsForEnterprise_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubEnterpriseNetworkConfigurationsPage.class,
                                "enterprise-network-configurations-page.json")));

        final GitHubPage<GitHubNetworkConfiguration> page =
                api().listNetworkConfigurationsForEnterprise("enterprise", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(EnterpriseAdminCatalogFixtures.enterpriseNetworkConfigurationsPage()
                            .networkConfigurations());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/network-configurations");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listNetworkConfigurationsForEnterprise_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubEnterpriseAdminNetworkConfigurationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNetworkConfigurationsForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listNetworkConfigurationsForEnterprise_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubEnterpriseAdminNetworkConfigurationsApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listNetworkConfigurationsForEnterprise("enterprise", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listNetworkConfigurationsForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminNetworkConfigurationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listNetworkConfigurationsForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createNetworkConfigurationForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminNetworkConfigurationsApi otherFlavor =
                new GitHubEnterpriseAdminNetworkConfigurationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createNetworkConfigurationForEnterprise(
                "enterprise", EnterpriseAdminCatalogFixtures.createNetworkConfigurationForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createNetworkConfigurationForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminNetworkConfigurationsApi otherFlavor =
                new GitHubEnterpriseAdminNetworkConfigurationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createNetworkConfigurationForEnterprise(
                "enterprise", EnterpriseAdminCatalogFixtures.createNetworkConfigurationForEnterprisePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createNetworkConfigurationForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubNetworkConfiguration.class, "network-configuration.json")));

        final GitHubNetworkConfiguration result = api().createNetworkConfigurationForEnterprise(
                        "enterprise", EnterpriseAdminCatalogFixtures.createNetworkConfigurationForEnterprisePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.networkConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/network-configurations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createNetworkConfigurationForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createNetworkConfigurationForEnterprise(
                        "enterprise", EnterpriseAdminCatalogFixtures.createNetworkConfigurationForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createNetworkConfigurationForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminNetworkConfigurationsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createNetworkConfigurationForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createNetworkConfigurationForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminNetworkConfigurationsApi api = api();
        final GitHubCreateNetworkConfigurationForEnterprisePayload payload =
                EnterpriseAdminCatalogFixtures.createNetworkConfigurationForEnterprisePayload();

        final Throwable thrown = catchThrowable(() -> api.createNetworkConfigurationForEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getNetworkConfigurationForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminNetworkConfigurationsApi otherFlavor =
                new GitHubEnterpriseAdminNetworkConfigurationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getNetworkConfigurationForEnterprise("enterprise", "network_configuration_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getNetworkConfigurationForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminNetworkConfigurationsApi otherFlavor =
                new GitHubEnterpriseAdminNetworkConfigurationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.getNetworkConfigurationForEnterprise("enterprise", "network_configuration_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getNetworkConfigurationForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubNetworkConfiguration.class, "network-configuration.json")));

        final Optional<GitHubNetworkConfiguration> result =
                api().getNetworkConfigurationForEnterprise("enterprise", "network_configuration_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.networkConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/network-configurations/network_configuration_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getNetworkConfigurationForEnterprise_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubNetworkConfiguration> result =
                api().getNetworkConfigurationForEnterprise("enterprise", "network_configuration_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getNetworkConfigurationForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminNetworkConfigurationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getNetworkConfigurationForEnterprise(value, "network_configuration_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateNetworkConfigurationForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminNetworkConfigurationsApi otherFlavor =
                new GitHubEnterpriseAdminNetworkConfigurationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateNetworkConfigurationForEnterprise(
                "enterprise",
                "network_configuration_id",
                EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateNetworkConfigurationForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminNetworkConfigurationsApi otherFlavor =
                new GitHubEnterpriseAdminNetworkConfigurationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateNetworkConfigurationForEnterprise(
                "enterprise",
                "network_configuration_id",
                EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateNetworkConfigurationForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubNetworkConfiguration.class, "network-configuration.json")));

        final GitHubNetworkConfiguration result = api().updateNetworkConfigurationForEnterprise(
                        "enterprise",
                        "network_configuration_id",
                        EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CommonCatalogFixtures.networkConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/network-configurations/network_configuration_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateNetworkConfigurationForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateNetworkConfigurationForEnterprise(
                        "enterprise",
                        "network_configuration_id",
                        EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateNetworkConfigurationForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminNetworkConfigurationsApi api = api();

        final Throwable thrown = catchThrowable(
                () -> api.updateNetworkConfigurationForEnterprise("enterprise", "network_configuration_id", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateNetworkConfigurationForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminNetworkConfigurationsApi api = api();
        final GitHubUpdateNetworkConfigurationForEnterprisePayload payload =
                EnterpriseAdminCatalogFixtures.updateNetworkConfigurationForEnterprisePayload();

        final Throwable thrown = catchThrowable(
                () -> api.updateNetworkConfigurationForEnterprise(value, "network_configuration_id", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteNetworkConfigurationFromEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminNetworkConfigurationsApi otherFlavor =
                new GitHubEnterpriseAdminNetworkConfigurationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.deleteNetworkConfigurationFromEnterprise("enterprise", "network_configuration_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteNetworkConfigurationFromEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminNetworkConfigurationsApi otherFlavor =
                new GitHubEnterpriseAdminNetworkConfigurationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.deleteNetworkConfigurationFromEnterprise("enterprise", "network_configuration_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteNetworkConfigurationFromEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteNetworkConfigurationFromEnterprise("enterprise", "network_configuration_id");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/network-configurations/network_configuration_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteNetworkConfigurationFromEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().deleteNetworkConfigurationFromEnterprise("enterprise", "network_configuration_id"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteNetworkConfigurationFromEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminNetworkConfigurationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.deleteNetworkConfigurationFromEnterprise(value, "network_configuration_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getNetworkSettingsForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminNetworkConfigurationsApi otherFlavor =
                new GitHubEnterpriseAdminNetworkConfigurationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getNetworkSettingsForEnterprise("enterprise", "network_settings_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getNetworkSettingsForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminNetworkConfigurationsApi otherFlavor =
                new GitHubEnterpriseAdminNetworkConfigurationsApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getNetworkSettingsForEnterprise("enterprise", "network_settings_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getNetworkSettingsForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubNetworkSettings.class, "network-settings.json")));

        final Optional<GitHubNetworkSettings> result =
                api().getNetworkSettingsForEnterprise("enterprise", "network_settings_id");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(CommonCatalogFixtures.networkSettings());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/network-settings/network_settings_id");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getNetworkSettingsForEnterprise_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubNetworkSettings> result =
                api().getNetworkSettingsForEnterprise("enterprise", "network_settings_id");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getNetworkSettingsForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminNetworkConfigurationsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.getNetworkSettingsForEnterprise(value, "network_settings_id"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
