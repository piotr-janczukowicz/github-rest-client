package io.github.piotr_janczukowicz.github.api.copilot;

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
class GitHubCopilotCodeReviewApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCopilotCodeReviewApi api() {
        return new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCopilotCodeReviewApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getEnterpriseCodeReviewPolicy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getEnterpriseCodeReviewPolicy("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getEnterpriseCodeReviewPolicy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getEnterpriseCodeReviewPolicy("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getEnterpriseCodeReviewPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubEnterpriseCopilotCodeReviewPolicy.class,
                                "enterprise-copilot-code-review-policy.json")));

        final GitHubEnterpriseCopilotCodeReviewPolicy result = api().getEnterpriseCodeReviewPolicy("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.enterpriseCopilotCodeReviewPolicy());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/policies/code-review");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getEnterpriseCodeReviewPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getEnterpriseCodeReviewPolicy("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEnterpriseCodeReviewPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotCodeReviewApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getEnterpriseCodeReviewPolicy(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setEnterpriseCodeReviewPolicy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setEnterpriseCodeReviewPolicy(
                "enterprise", CopilotCatalogFixtures.setEnterpriseCodeReviewPolicyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setEnterpriseCodeReviewPolicy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setEnterpriseCodeReviewPolicy(
                "enterprise", CopilotCatalogFixtures.setEnterpriseCodeReviewPolicyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setEnterpriseCodeReviewPolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setEnterpriseCodeReviewPolicy(
                        "enterprise", CopilotCatalogFixtures.setEnterpriseCodeReviewPolicyPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/copilot/policies/code-review");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"policy_state\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setEnterpriseCodeReviewPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setEnterpriseCodeReviewPolicy(
                        "enterprise", CopilotCatalogFixtures.setEnterpriseCodeReviewPolicyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setEnterpriseCodeReviewPolicy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotCodeReviewApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setEnterpriseCodeReviewPolicy("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setEnterpriseCodeReviewPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotCodeReviewApi api = api();
        final GitHubSetEnterpriseCodeReviewPolicyPayload payload =
                CopilotCatalogFixtures.setEnterpriseCodeReviewPolicyPayload();

        final Throwable thrown = catchThrowable(() -> api.setEnterpriseCodeReviewPolicy(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOrganizationCodeReviewRunner_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrganizationCodeReviewRunner("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getOrganizationCodeReviewRunner_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrganizationCodeReviewRunner("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getOrganizationCodeReviewRunner_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationCopilotCodeReviewRunner.class,
                                "organization-copilot-code-review-runner.json")));

        final GitHubOrganizationCopilotCodeReviewRunner result = api().getOrganizationCodeReviewRunner("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.organizationCopilotCodeReviewRunner());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/copilot/code-review/runner");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOrganizationCodeReviewRunner_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getOrganizationCodeReviewRunner("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrganizationCodeReviewRunner_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotCodeReviewApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrganizationCodeReviewRunner(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setOrganizationCodeReviewRunner_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setOrganizationCodeReviewRunner(
                "org", CopilotCatalogFixtures.setOrganizationCodeReviewRunnerPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setOrganizationCodeReviewRunner_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setOrganizationCodeReviewRunner(
                "org", CopilotCatalogFixtures.setOrganizationCodeReviewRunnerPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setOrganizationCodeReviewRunner_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationCopilotCodeReviewRunner.class,
                                "organization-copilot-code-review-runner.json")));

        final GitHubOrganizationCopilotCodeReviewRunner result = api().setOrganizationCodeReviewRunner(
                        "org", CopilotCatalogFixtures.setOrganizationCodeReviewRunnerPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.organizationCopilotCodeReviewRunner());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PUT /orgs/org/copilot/code-review/runner");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"runner_type\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setOrganizationCodeReviewRunner_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setOrganizationCodeReviewRunner(
                        "org", CopilotCatalogFixtures.setOrganizationCodeReviewRunnerPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setOrganizationCodeReviewRunner_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotCodeReviewApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setOrganizationCodeReviewRunner("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setOrganizationCodeReviewRunner_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotCodeReviewApi api = api();
        final GitHubSetOrganizationCodeReviewRunnerPayload payload =
                CopilotCatalogFixtures.setOrganizationCodeReviewRunnerPayload();

        final Throwable thrown = catchThrowable(() -> api.setOrganizationCodeReviewRunner(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOrganizationCodeReviewSettings_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrganizationCodeReviewSettings("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getOrganizationCodeReviewSettings_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrganizationCodeReviewSettings("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getOrganizationCodeReviewSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationCopilotCodeReviewSettings.class,
                                "organization-copilot-code-review-settings.json")));

        final GitHubOrganizationCopilotCodeReviewSettings result = api().getOrganizationCodeReviewSettings("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.organizationCopilotCodeReviewSettings());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/copilot/code-review/settings");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOrganizationCodeReviewSettings_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getOrganizationCodeReviewSettings("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrganizationCodeReviewSettings_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotCodeReviewApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrganizationCodeReviewSettings(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateOrganizationCodeReviewSettings_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateOrganizationCodeReviewSettings(
                "org", CopilotCatalogFixtures.updateOrganizationCodeReviewSettingsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateOrganizationCodeReviewSettings_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateOrganizationCodeReviewSettings(
                "org", CopilotCatalogFixtures.updateOrganizationCodeReviewSettingsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateOrganizationCodeReviewSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationCopilotCodeReviewSettings.class,
                                "organization-copilot-code-review-settings.json")));

        final GitHubOrganizationCopilotCodeReviewSettings result = api().updateOrganizationCodeReviewSettings(
                        "org", CopilotCatalogFixtures.updateOrganizationCodeReviewSettingsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.organizationCopilotCodeReviewSettings());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/copilot/code-review/settings");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"default_review_effort\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateOrganizationCodeReviewSettings_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateOrganizationCodeReviewSettings(
                        "org", CopilotCatalogFixtures.updateOrganizationCodeReviewSettingsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateOrganizationCodeReviewSettings_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotCodeReviewApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateOrganizationCodeReviewSettings("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateOrganizationCodeReviewSettings_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotCodeReviewApi api = api();
        final GitHubUpdateOrganizationCodeReviewSettingsPayload payload =
                CopilotCatalogFixtures.updateOrganizationCodeReviewSettingsPayload();

        final Throwable thrown = catchThrowable(() -> api.updateOrganizationCodeReviewSettings(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOrganizationCodeReviewPolicy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrganizationCodeReviewPolicy("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getOrganizationCodeReviewPolicy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getOrganizationCodeReviewPolicy("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getOrganizationCodeReviewPolicy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationCopilotCodeReviewPolicy.class,
                                "organization-copilot-code-review-policy.json")));

        final GitHubOrganizationCopilotCodeReviewPolicy result = api().getOrganizationCodeReviewPolicy("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.organizationCopilotCodeReviewPolicy());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/copilot/policies/code-review");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOrganizationCodeReviewPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getOrganizationCodeReviewPolicy("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrganizationCodeReviewPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotCodeReviewApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrganizationCodeReviewPolicy(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setOrganizationCodeReviewPolicy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setOrganizationCodeReviewPolicy(
                "org", CopilotCatalogFixtures.setOrganizationCodeReviewPolicyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setOrganizationCodeReviewPolicy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setOrganizationCodeReviewPolicy(
                "org", CopilotCatalogFixtures.setOrganizationCodeReviewPolicyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setOrganizationCodeReviewPolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setOrganizationCodeReviewPolicy("org", CopilotCatalogFixtures.setOrganizationCodeReviewPolicyPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/copilot/policies/code-review");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"state\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setOrganizationCodeReviewPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setOrganizationCodeReviewPolicy(
                        "org", CopilotCatalogFixtures.setOrganizationCodeReviewPolicyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setOrganizationCodeReviewPolicy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotCodeReviewApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setOrganizationCodeReviewPolicy("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setOrganizationCodeReviewPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotCodeReviewApi api = api();
        final GitHubSetOrganizationCodeReviewPolicyPayload payload =
                CopilotCatalogFixtures.setOrganizationCodeReviewPolicyPayload();

        final Throwable thrown = catchThrowable(() -> api.setOrganizationCodeReviewPolicy(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getRepositoryCodeReviewSettings_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRepositoryCodeReviewSettings("owner", "repo"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getRepositoryCodeReviewSettings_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getRepositoryCodeReviewSettings("owner", "repo"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getRepositoryCodeReviewSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRepositoryCopilotCodeReviewSettings.class,
                                "repository-copilot-code-review-settings.json")));

        final GitHubRepositoryCopilotCodeReviewSettings result = api().getRepositoryCodeReviewSettings("owner", "repo");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.repositoryCopilotCodeReviewSettings());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /repos/owner/repo/copilot/code-review/settings");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getRepositoryCodeReviewSettings_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getRepositoryCodeReviewSettings("owner", "repo"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getRepositoryCodeReviewSettings_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotCodeReviewApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getRepositoryCodeReviewSettings(value, "repo"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateRepositoryCodeReviewSettings_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateRepositoryCodeReviewSettings(
                "owner", "repo", CopilotCatalogFixtures.updateRepositoryCodeReviewSettingsPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateRepositoryCodeReviewSettings_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotCodeReviewApi otherFlavor =
                new GitHubCopilotCodeReviewApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateRepositoryCodeReviewSettings(
                "owner", "repo", CopilotCatalogFixtures.updateRepositoryCodeReviewSettingsPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateRepositoryCodeReviewSettings_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubRepositoryCopilotCodeReviewSettings.class,
                                "repository-copilot-code-review-settings.json")));

        final GitHubRepositoryCopilotCodeReviewSettings result = api().updateRepositoryCodeReviewSettings(
                        "owner", "repo", CopilotCatalogFixtures.updateRepositoryCodeReviewSettingsPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(CopilotCatalogFixtures.repositoryCopilotCodeReviewSettings());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /repos/owner/repo/copilot/code-review/settings");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"review_effort\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateRepositoryCodeReviewSettings_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateRepositoryCodeReviewSettings(
                        "owner", "repo", CopilotCatalogFixtures.updateRepositoryCodeReviewSettingsPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateRepositoryCodeReviewSettings_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotCodeReviewApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateRepositoryCodeReviewSettings("owner", "repo", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateRepositoryCodeReviewSettings_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotCodeReviewApi api = api();
        final GitHubUpdateRepositoryCodeReviewSettingsPayload payload =
                CopilotCatalogFixtures.updateRepositoryCodeReviewSettingsPayload();

        final Throwable thrown = catchThrowable(() -> api.updateRepositoryCodeReviewSettings(value, "repo", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("owner");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
