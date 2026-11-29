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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubEnterpriseAdminAiControlsApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminAiControlsApi api() {
        return new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminAiControlsApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void getEnterpriseAppsModelPolicies_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getEnterpriseAppsModelPolicies("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getEnterpriseAppsModelPolicies_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getEnterpriseAppsModelPolicies("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getEnterpriseAppsModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetEnterpriseAppsModelPoliciesResponse.class,
                                "get-enterprise-apps-model-policies-response.json")));

        final GitHubGetEnterpriseAppsModelPoliciesResponse result = api().getEnterpriseAppsModelPolicies("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(EnterpriseAdminCatalogFixtures.getEnterpriseAppsModelPoliciesResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/apps/model-policies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getEnterpriseAppsModelPolicies_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getEnterpriseAppsModelPolicies("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEnterpriseAppsModelPolicies_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminAiControlsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getEnterpriseAppsModelPolicies(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateEnterpriseAppsModelPolicies_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateEnterpriseAppsModelPolicies(
                "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateEnterpriseAppsModelPolicies_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateEnterpriseAppsModelPolicies(
                "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateEnterpriseAppsModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubUpdateEnterpriseAppsModelPoliciesResponse.class,
                                "update-enterprise-apps-model-policies-response.json")));

        final GitHubUpdateEnterpriseAppsModelPoliciesResponse result = api().updateEnterpriseAppsModelPolicies(
                        "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/copilot/apps/model-policies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"models\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateEnterpriseAppsModelPolicies_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateEnterpriseAppsModelPolicies(
                        "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateEnterpriseAppsModelPolicies_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminAiControlsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateEnterpriseAppsModelPolicies("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateEnterpriseAppsModelPolicies_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminAiControlsApi api = api();
        final GitHubUpdateEnterpriseAppsModelPoliciesPayload payload =
                EnterpriseAdminCatalogFixtures.updateEnterpriseAppsModelPoliciesPayload();

        final Throwable thrown = catchThrowable(() -> api.updateEnterpriseAppsModelPolicies(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getEnterpriseFeaturePolicies_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getEnterpriseFeaturePolicies("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getEnterpriseFeaturePolicies_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getEnterpriseFeaturePolicies("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getEnterpriseFeaturePolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetEnterpriseFeaturePoliciesResponse.class,
                                "get-enterprise-feature-policies-response.json")));

        final GitHubGetEnterpriseFeaturePoliciesResponse result = api().getEnterpriseFeaturePolicies("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.getEnterpriseFeaturePoliciesResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/feature-policies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getEnterpriseFeaturePolicies_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getEnterpriseFeaturePolicies("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEnterpriseFeaturePolicies_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminAiControlsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getEnterpriseFeaturePolicies(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateEnterpriseFeaturePolicies_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateEnterpriseFeaturePolicies(
                "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseFeaturePoliciesPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateEnterpriseFeaturePolicies_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateEnterpriseFeaturePolicies(
                "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseFeaturePoliciesPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateEnterpriseFeaturePolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubUpdateEnterpriseFeaturePoliciesResponse.class,
                                "update-enterprise-feature-policies-response.json")));

        final GitHubUpdateEnterpriseFeaturePoliciesResponse result = api().updateEnterpriseFeaturePolicies(
                        "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseFeaturePoliciesPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(EnterpriseAdminCatalogFixtures.updateEnterpriseFeaturePoliciesResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/copilot/feature-policies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"default_availability\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateEnterpriseFeaturePolicies_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateEnterpriseFeaturePolicies(
                        "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseFeaturePoliciesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateEnterpriseFeaturePolicies_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminAiControlsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateEnterpriseFeaturePolicies("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateEnterpriseFeaturePolicies_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminAiControlsApi api = api();
        final GitHubUpdateEnterpriseFeaturePoliciesPayload payload =
                EnterpriseAdminCatalogFixtures.updateEnterpriseFeaturePoliciesPayload();

        final Throwable thrown = catchThrowable(() -> api.updateEnterpriseFeaturePolicies(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getEnterpriseFusionModelPolicies_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getEnterpriseFusionModelPolicies("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getEnterpriseFusionModelPolicies_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getEnterpriseFusionModelPolicies("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getEnterpriseFusionModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetEnterpriseFusionModelPoliciesResponse.class,
                                "get-enterprise-fusion-model-policies-response.json")));

        final GitHubGetEnterpriseFusionModelPoliciesResponse result =
                api().getEnterpriseFusionModelPolicies("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(EnterpriseAdminCatalogFixtures.getEnterpriseFusionModelPoliciesResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/fusion/model-policies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getEnterpriseFusionModelPolicies_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getEnterpriseFusionModelPolicies("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEnterpriseFusionModelPolicies_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminAiControlsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getEnterpriseFusionModelPolicies(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateEnterpriseFusionModelPolicies_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateEnterpriseFusionModelPolicies(
                "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateEnterpriseFusionModelPolicies_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateEnterpriseFusionModelPolicies(
                "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateEnterpriseFusionModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubUpdateEnterpriseFusionModelPoliciesResponse.class,
                                "update-enterprise-fusion-model-policies-response.json")));

        final GitHubUpdateEnterpriseFusionModelPoliciesResponse result = api().updateEnterpriseFusionModelPolicies(
                        "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/copilot/fusion/model-policies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"models\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateEnterpriseFusionModelPolicies_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateEnterpriseFusionModelPolicies(
                        "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateEnterpriseFusionModelPolicies_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminAiControlsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateEnterpriseFusionModelPolicies("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateEnterpriseFusionModelPolicies_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubEnterpriseAdminAiControlsApi api = api();
        final GitHubUpdateEnterpriseFusionModelPoliciesPayload payload =
                EnterpriseAdminCatalogFixtures.updateEnterpriseFusionModelPoliciesPayload();

        final Throwable thrown = catchThrowable(() -> api.updateEnterpriseFusionModelPolicies(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getEnterpriseModelPolicies_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getEnterpriseModelPolicies("enterprise"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getEnterpriseModelPolicies_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getEnterpriseModelPolicies("enterprise"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getEnterpriseModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetEnterpriseModelPoliciesResponse.class,
                                "get-enterprise-model-policies-response.json")));

        final GitHubGetEnterpriseModelPoliciesResponse result = api().getEnterpriseModelPolicies("enterprise");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.getEnterpriseModelPoliciesResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/copilot/model-policies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getEnterpriseModelPolicies_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getEnterpriseModelPolicies("enterprise"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEnterpriseModelPolicies_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminAiControlsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getEnterpriseModelPolicies(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateEnterpriseModelPolicies_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateEnterpriseModelPolicies(
                "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateEnterpriseModelPolicies_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateEnterpriseModelPolicies(
                "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateEnterpriseModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubUpdateEnterpriseModelPoliciesResponse.class,
                                "update-enterprise-model-policies-response.json")));

        final GitHubUpdateEnterpriseModelPoliciesResponse result = api().updateEnterpriseModelPolicies(
                        "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/copilot/model-policies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"default_availability\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateEnterpriseModelPolicies_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateEnterpriseModelPolicies(
                        "enterprise", EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateEnterpriseModelPolicies_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminAiControlsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateEnterpriseModelPolicies("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateEnterpriseModelPolicies_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminAiControlsApi api = api();
        final GitHubUpdateEnterpriseModelPoliciesPayload payload =
                EnterpriseAdminCatalogFixtures.updateEnterpriseModelPoliciesPayload();

        final Throwable thrown = catchThrowable(() -> api.updateEnterpriseModelPolicies(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getEnterpriseTeamModelPolicies_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getEnterpriseTeamModelPolicies("enterprise", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getEnterpriseTeamModelPolicies_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.getEnterpriseTeamModelPolicies("enterprise", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getEnterpriseTeamModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetEnterpriseTeamModelPoliciesResponse.class,
                                "get-enterprise-team-model-policies-response.json")));

        final Optional<GitHubGetEnterpriseTeamModelPoliciesResponse> result =
                api().getEnterpriseTeamModelPolicies("enterprise", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(EnterpriseAdminCatalogFixtures.getEnterpriseTeamModelPoliciesResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /enterprises/enterprise/teams/3000000000/copilot/model-policies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getEnterpriseTeamModelPolicies_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGetEnterpriseTeamModelPoliciesResponse> result =
                api().getEnterpriseTeamModelPolicies("enterprise", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getEnterpriseTeamModelPolicies_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminAiControlsApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getEnterpriseTeamModelPolicies(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateEnterpriseTeamModelPolicies_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateEnterpriseTeamModelPolicies(
                "enterprise",
                3_000_000_000L,
                EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateEnterpriseTeamModelPolicies_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminAiControlsApi otherFlavor =
                new GitHubEnterpriseAdminAiControlsApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateEnterpriseTeamModelPolicies(
                "enterprise",
                3_000_000_000L,
                EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateEnterpriseTeamModelPolicies_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubUpdateEnterpriseTeamModelPoliciesResponse.class,
                                "update-enterprise-team-model-policies-response.json")));

        final GitHubUpdateEnterpriseTeamModelPoliciesResponse result = api().updateEnterpriseTeamModelPolicies(
                        "enterprise",
                        3_000_000_000L,
                        EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /enterprises/enterprise/teams/3000000000/copilot/model-policies");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"models\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateEnterpriseTeamModelPolicies_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateEnterpriseTeamModelPolicies(
                        "enterprise",
                        3_000_000_000L,
                        EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateEnterpriseTeamModelPolicies_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminAiControlsApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.updateEnterpriseTeamModelPolicies("enterprise", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateEnterpriseTeamModelPolicies_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminAiControlsApi api = api();
        final GitHubUpdateEnterpriseTeamModelPoliciesPayload payload =
                EnterpriseAdminCatalogFixtures.updateEnterpriseTeamModelPoliciesPayload();

        final Throwable thrown =
                catchThrowable(() -> api.updateEnterpriseTeamModelPolicies(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
