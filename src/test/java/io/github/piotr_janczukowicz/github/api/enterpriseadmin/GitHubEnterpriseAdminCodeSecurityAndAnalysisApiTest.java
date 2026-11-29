package io.github.piotr_janczukowicz.github.api.enterpriseadmin;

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
class GitHubEnterpriseAdminCodeSecurityAndAnalysisApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminCodeSecurityAndAnalysisApi api() {
        return new GitHubEnterpriseAdminCodeSecurityAndAnalysisApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminCodeSecurityAndAnalysisApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getSecurityAnalysisSettingsForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCodeSecurityAndAnalysisApi otherFlavor =
                new GitHubEnterpriseAdminCodeSecurityAndAnalysisApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getSecurityAnalysisSettingsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getSecurityAnalysisSettingsForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminCodeSecurityAndAnalysisApi otherFlavor =
                new GitHubEnterpriseAdminCodeSecurityAndAnalysisApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getSecurityAnalysisSettingsForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getSecurityAnalysisSettingsForEnterprise_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubEnterpriseSecurityAnalysisSettings.class,
                                "enterprise-security-analysis-settings.json")));

        final GitHubEnterpriseSecurityAnalysisSettings result =
                api().getSecurityAnalysisSettingsForEnterprise("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.enterpriseSecurityAnalysisSettings());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/code_security_and_analysis");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getSecurityAnalysisSettingsForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getSecurityAnalysisSettingsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getSecurityAnalysisSettingsForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminCodeSecurityAndAnalysisApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getSecurityAnalysisSettingsForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void patchSecurityAnalysisSettingsForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCodeSecurityAndAnalysisApi otherFlavor =
                new GitHubEnterpriseAdminCodeSecurityAndAnalysisApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.patchSecurityAnalysisSettingsForEnterprise(
                "enterprise", EnterpriseAdminCatalogFixtures.patchSecurityAnalysisSettingsForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void patchSecurityAnalysisSettingsForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminCodeSecurityAndAnalysisApi otherFlavor =
                new GitHubEnterpriseAdminCodeSecurityAndAnalysisApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.patchSecurityAnalysisSettingsForEnterprise(
                "enterprise", EnterpriseAdminCatalogFixtures.patchSecurityAnalysisSettingsForEnterprisePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void patchSecurityAnalysisSettingsForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().patchSecurityAnalysisSettingsForEnterprise(
                        "enterprise",
                        EnterpriseAdminCatalogFixtures.patchSecurityAnalysisSettingsForEnterprisePayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/code_security_and_analysis");
            softly.assertThat(GitHubApiTestClients.bodyText(request))
                    .contains("\"advanced_security_enabled_for_new_repositories\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void patchSecurityAnalysisSettingsForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().patchSecurityAnalysisSettingsForEnterprise(
                        "enterprise",
                        EnterpriseAdminCatalogFixtures.patchSecurityAnalysisSettingsForEnterprisePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void patchSecurityAnalysisSettingsForEnterprise_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminCodeSecurityAndAnalysisApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.patchSecurityAnalysisSettingsForEnterprise("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void patchSecurityAnalysisSettingsForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminCodeSecurityAndAnalysisApi api = api();
        final GitHubPatchSecurityAnalysisSettingsForEnterprisePayload payload =
                EnterpriseAdminCatalogFixtures.patchSecurityAnalysisSettingsForEnterprisePayload();

        final Throwable thrown = catchThrowable(() -> api.patchSecurityAnalysisSettingsForEnterprise(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void patchSecurityAnalysisSettingsForEnterpriseWithoutBody_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCodeSecurityAndAnalysisApi otherFlavor =
                new GitHubEnterpriseAdminCodeSecurityAndAnalysisApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.patchSecurityAnalysisSettingsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void patchSecurityAnalysisSettingsForEnterpriseWithoutBody_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminCodeSecurityAndAnalysisApi otherFlavor =
                new GitHubEnterpriseAdminCodeSecurityAndAnalysisApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.patchSecurityAnalysisSettingsForEnterprise("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void patchSecurityAnalysisSettingsForEnterpriseWithoutBody_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().patchSecurityAnalysisSettingsForEnterprise("enterprise");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/code_security_and_analysis");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void patchSecurityAnalysisSettingsForEnterpriseWithoutBody_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().patchSecurityAnalysisSettingsForEnterprise("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void patchSecurityAnalysisSettingsForEnterpriseWithoutBody_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminCodeSecurityAndAnalysisApi api = api();

        final Throwable thrown = catchThrowable(() -> api.patchSecurityAnalysisSettingsForEnterprise(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void postSecurityProductEnablementForEnterprise_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminCodeSecurityAndAnalysisApi otherFlavor =
                new GitHubEnterpriseAdminCodeSecurityAndAnalysisApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.postSecurityProductEnablementForEnterprise(
                "enterprise",
                GitHubEnterpriseSecurityProduct.ADVANCED_SECURITY,
                GitHubEnterpriseSecurityProductEnablement.ENABLE_ALL));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void postSecurityProductEnablementForEnterprise_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubEnterpriseAdminCodeSecurityAndAnalysisApi otherFlavor =
                new GitHubEnterpriseAdminCodeSecurityAndAnalysisApi(
                        GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.postSecurityProductEnablementForEnterprise(
                "enterprise",
                GitHubEnterpriseSecurityProduct.ADVANCED_SECURITY,
                GitHubEnterpriseSecurityProductEnablement.ENABLE_ALL));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void postSecurityProductEnablementForEnterprise_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().postSecurityProductEnablementForEnterprise(
                        "enterprise",
                        GitHubEnterpriseSecurityProduct.ADVANCED_SECURITY,
                        GitHubEnterpriseSecurityProductEnablement.ENABLE_ALL);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/advanced_security/enable_all");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void postSecurityProductEnablementForEnterprise_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().postSecurityProductEnablementForEnterprise(
                        "enterprise",
                        GitHubEnterpriseSecurityProduct.ADVANCED_SECURITY,
                        GitHubEnterpriseSecurityProductEnablement.ENABLE_ALL));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void postSecurityProductEnablementForEnterprise_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminCodeSecurityAndAnalysisApi api = api();

        final Throwable thrown = catchThrowable(() -> api.postSecurityProductEnablementForEnterprise(
                value,
                GitHubEnterpriseSecurityProduct.ADVANCED_SECURITY,
                GitHubEnterpriseSecurityProductEnablement.ENABLE_ALL));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
