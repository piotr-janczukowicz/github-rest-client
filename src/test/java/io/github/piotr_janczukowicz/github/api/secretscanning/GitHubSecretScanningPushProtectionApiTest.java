package io.github.piotr_janczukowicz.github.api.secretscanning;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.client.GitHubFlavor;
import io.github.piotr_janczukowicz.github.client.exception.GitHubNotFoundException;
import io.github.piotr_janczukowicz.github.test.GitHubApiTestClients;
import io.github.piotr_janczukowicz.http.HttpRequest;
import io.github.piotr_janczukowicz.http.transport.HttpTransport;
import io.github.piotr_janczukowicz.test.http.HttpTransportMocks;
import io.github.piotr_janczukowicz.testsupport.UnitTest;
import io.github.piotr_janczukowicz.util.FileUtils;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubSecretScanningPushProtectionApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubSecretScanningPushProtectionApi api() {
        return new GitHubSecretScanningPushProtectionApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubSecretScanningPushProtectionApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listOrgPatternConfigs_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSecretScanningPatternConfiguration.class,
                                "secret-scanning-pattern-configuration.json")));

        final GitHubSecretScanningPatternConfiguration result = api().listOrgPatternConfigs("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecretScanningCatalogFixtures.secretScanningPatternConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/secret-scanning/pattern-configurations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listOrgPatternConfigs_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listOrgPatternConfigs("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listOrgPatternConfigs_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningPushProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgPatternConfigs(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateOrgPatternConfigs_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubUpdateSecretScanningPatternConfigsResult.class,
                                "update-secret-scanning-pattern-configs-result.json")));

        final GitHubUpdateSecretScanningPatternConfigsResult result = api().updateOrgPatternConfigs(
                        "org", SecretScanningCatalogFixtures.updateSecretScanningPatternConfigsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(SecretScanningCatalogFixtures.updateSecretScanningPatternConfigsResult());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/secret-scanning/pattern-configurations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"pattern_config_version\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateOrgPatternConfigs_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateOrgPatternConfigs(
                        "org", SecretScanningCatalogFixtures.updateSecretScanningPatternConfigsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateOrgPatternConfigs_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningPushProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateOrgPatternConfigs("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateOrgPatternConfigs_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningPushProtectionApi api = api();
        final GitHubUpdateSecretScanningPatternConfigsPayload payload =
                SecretScanningCatalogFixtures.updateSecretScanningPatternConfigsPayload();

        final Throwable thrown = catchThrowable(() -> api.updateOrgPatternConfigs(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listEnterprisePatternConfigs_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningPushProtectionApi otherFlavor =
                new GitHubSecretScanningPushProtectionApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listEnterprisePatternConfigs("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listEnterprisePatternConfigs_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningPushProtectionApi otherFlavor =
                new GitHubSecretScanningPushProtectionApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listEnterprisePatternConfigs("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listEnterprisePatternConfigs_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubSecretScanningPatternConfiguration.class,
                                "secret-scanning-pattern-configuration.json")));

        final GitHubSecretScanningPatternConfiguration result = api().listEnterprisePatternConfigs("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecretScanningCatalogFixtures.secretScanningPatternConfiguration());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/secret-scanning/pattern-configurations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listEnterprisePatternConfigs_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listEnterprisePatternConfigs("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listEnterprisePatternConfigs_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningPushProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listEnterprisePatternConfigs(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateEnterprisePatternConfigs_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubSecretScanningPushProtectionApi otherFlavor =
                new GitHubSecretScanningPushProtectionApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateEnterprisePatternConfigs(
                "enterprise", SecretScanningCatalogFixtures.updateEnterprisePatternConfigsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateEnterprisePatternConfigs_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubSecretScanningPushProtectionApi otherFlavor =
                new GitHubSecretScanningPushProtectionApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateEnterprisePatternConfigs(
                "enterprise", SecretScanningCatalogFixtures.updateEnterprisePatternConfigsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateEnterprisePatternConfigs_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubUpdateEnterprisePatternConfigsResult.class,
                                "update-enterprise-pattern-configs-result.json")));

        final GitHubUpdateEnterprisePatternConfigsResult result = api().updateEnterprisePatternConfigs(
                        "enterprise", SecretScanningCatalogFixtures.updateEnterprisePatternConfigsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(SecretScanningCatalogFixtures.updateEnterprisePatternConfigsResult());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/secret-scanning/pattern-configurations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"pattern_config_version\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateEnterprisePatternConfigs_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateEnterprisePatternConfigs(
                        "enterprise", SecretScanningCatalogFixtures.updateEnterprisePatternConfigsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateEnterprisePatternConfigs_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubSecretScanningPushProtectionApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateEnterprisePatternConfigs("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateEnterprisePatternConfigs_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubSecretScanningPushProtectionApi api = api();
        final GitHubUpdateEnterprisePatternConfigsPayload payload =
                SecretScanningCatalogFixtures.updateEnterprisePatternConfigsPayload();

        final Throwable thrown = catchThrowable(() -> api.updateEnterprisePatternConfigs(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
