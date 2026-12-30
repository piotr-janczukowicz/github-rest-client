package io.github.piotr_janczukowicz.github.api.copilot;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import io.github.piotr_janczukowicz.github.api.common.GitHubMinimalRepository;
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
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubCopilotCodingAgentManagementApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubCopilotCodingAgentManagementApi api() {
        return new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubCopilotCodingAgentManagementApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void setEnterpriseCodingAgentPolicy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setEnterpriseCodingAgentPolicy(
                "enterprise", CopilotCatalogFixtures.setEnterpriseCodingAgentPolicyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setEnterpriseCodingAgentPolicy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setEnterpriseCodingAgentPolicy(
                "enterprise", CopilotCatalogFixtures.setEnterpriseCodingAgentPolicyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setEnterpriseCodingAgentPolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setEnterpriseCodingAgentPolicy(
                        "enterprise", CopilotCatalogFixtures.setEnterpriseCodingAgentPolicyPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/copilot/policies/coding_agent");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"policy_state\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setEnterpriseCodingAgentPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setEnterpriseCodingAgentPolicy(
                        "enterprise", CopilotCatalogFixtures.setEnterpriseCodingAgentPolicyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setEnterpriseCodingAgentPolicy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setEnterpriseCodingAgentPolicy("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setEnterpriseCodingAgentPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();
        final GitHubSetEnterpriseCodingAgentPolicyPayload payload =
                CopilotCatalogFixtures.setEnterpriseCodingAgentPolicyPayload();

        final Throwable thrown = catchThrowable(() -> api.setEnterpriseCodingAgentPolicy(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addOrganizationsToEnterpriseCodingAgentPolicy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addOrganizationsToEnterpriseCodingAgentPolicy(
                "enterprise", CopilotCatalogFixtures.addOrganizationsToEnterpriseCodingAgentPolicyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void addOrganizationsToEnterpriseCodingAgentPolicy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addOrganizationsToEnterpriseCodingAgentPolicy(
                "enterprise", CopilotCatalogFixtures.addOrganizationsToEnterpriseCodingAgentPolicyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void addOrganizationsToEnterpriseCodingAgentPolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().addOrganizationsToEnterpriseCodingAgentPolicy(
                        "enterprise", CopilotCatalogFixtures.addOrganizationsToEnterpriseCodingAgentPolicyPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/copilot/policies/coding_agent/organizations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"organizations\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addOrganizationsToEnterpriseCodingAgentPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().addOrganizationsToEnterpriseCodingAgentPolicy(
                        "enterprise", CopilotCatalogFixtures.addOrganizationsToEnterpriseCodingAgentPolicyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addOrganizationsToEnterpriseCodingAgentPolicy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.addOrganizationsToEnterpriseCodingAgentPolicy("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addOrganizationsToEnterpriseCodingAgentPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();
        final GitHubAddOrganizationsToEnterpriseCodingAgentPolicyPayload payload =
                CopilotCatalogFixtures.addOrganizationsToEnterpriseCodingAgentPolicyPayload();

        final Throwable thrown =
                catchThrowable(() -> api.addOrganizationsToEnterpriseCodingAgentPolicy(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeOrganizationsFromEnterpriseCodingAgentPolicy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeOrganizationsFromEnterpriseCodingAgentPolicy(
                "enterprise", CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCodingAgentPolicyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeOrganizationsFromEnterpriseCodingAgentPolicy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.removeOrganizationsFromEnterpriseCodingAgentPolicy(
                "enterprise", CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCodingAgentPolicyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeOrganizationsFromEnterpriseCodingAgentPolicy_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeOrganizationsFromEnterpriseCodingAgentPolicy(
                        "enterprise",
                        CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCodingAgentPolicyPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/copilot/policies/coding_agent/organizations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"organizations\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void removeOrganizationsFromEnterpriseCodingAgentPolicy_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removeOrganizationsFromEnterpriseCodingAgentPolicy(
                        "enterprise",
                        CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCodingAgentPolicyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void removeOrganizationsFromEnterpriseCodingAgentPolicy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.removeOrganizationsFromEnterpriseCodingAgentPolicy("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeOrganizationsFromEnterpriseCodingAgentPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();
        final GitHubRemoveOrganizationsFromEnterpriseCodingAgentPolicyPayload payload =
                CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCodingAgentPolicyPayload();

        final Throwable thrown =
                catchThrowable(() -> api.removeOrganizationsFromEnterpriseCodingAgentPolicy(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setEnterpriseCopilotInTheCloudPolicy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setEnterpriseCopilotInTheCloudPolicy(
                "enterprise", CopilotCatalogFixtures.setEnterpriseCopilotInTheCloudPolicyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setEnterpriseCopilotInTheCloudPolicy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setEnterpriseCopilotInTheCloudPolicy(
                "enterprise", CopilotCatalogFixtures.setEnterpriseCopilotInTheCloudPolicyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setEnterpriseCopilotInTheCloudPolicy_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setEnterpriseCopilotInTheCloudPolicy(
                        "enterprise", CopilotCatalogFixtures.setEnterpriseCopilotInTheCloudPolicyPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /enterprises/enterprise/copilot/policies/copilot_in_the_cloud");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"policy_state\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setEnterpriseCopilotInTheCloudPolicy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setEnterpriseCopilotInTheCloudPolicy(
                        "enterprise", CopilotCatalogFixtures.setEnterpriseCopilotInTheCloudPolicyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setEnterpriseCopilotInTheCloudPolicy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setEnterpriseCopilotInTheCloudPolicy("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setEnterpriseCopilotInTheCloudPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();
        final GitHubSetEnterpriseCopilotInTheCloudPolicyPayload payload =
                CopilotCatalogFixtures.setEnterpriseCopilotInTheCloudPolicyPayload();

        final Throwable thrown = catchThrowable(() -> api.setEnterpriseCopilotInTheCloudPolicy(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void addOrganizationsToEnterpriseCopilotInTheCloudPolicy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addOrganizationsToEnterpriseCopilotInTheCloudPolicy(
                "enterprise", CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void addOrganizationsToEnterpriseCopilotInTheCloudPolicy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.addOrganizationsToEnterpriseCopilotInTheCloudPolicy(
                "enterprise", CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void addOrganizationsToEnterpriseCopilotInTheCloudPolicy_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().addOrganizationsToEnterpriseCopilotInTheCloudPolicy(
                        "enterprise",
                        CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("POST /enterprises/enterprise/copilot/policies/copilot_in_the_cloud/organizations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"organizations\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void addOrganizationsToEnterpriseCopilotInTheCloudPolicy_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().addOrganizationsToEnterpriseCopilotInTheCloudPolicy(
                        "enterprise",
                        CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void addOrganizationsToEnterpriseCopilotInTheCloudPolicy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.addOrganizationsToEnterpriseCopilotInTheCloudPolicy("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void addOrganizationsToEnterpriseCopilotInTheCloudPolicy_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();
        final GitHubAddOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload payload =
                CopilotCatalogFixtures.addOrganizationsToEnterpriseCopilotInTheCloudPolicyPayload();

        final Throwable thrown =
                catchThrowable(() -> api.addOrganizationsToEnterpriseCopilotInTheCloudPolicy(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void removeOrganizationsFromEnterpriseCopilotInTheCloudPolicy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.removeOrganizationsFromEnterpriseCopilotInTheCloudPolicy(
                        "enterprise",
                        CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void removeOrganizationsFromEnterpriseCopilotInTheCloudPolicy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.removeOrganizationsFromEnterpriseCopilotInTheCloudPolicy(
                        "enterprise",
                        CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void removeOrganizationsFromEnterpriseCopilotInTheCloudPolicy_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().removeOrganizationsFromEnterpriseCopilotInTheCloudPolicy(
                        "enterprise",
                        CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /enterprises/enterprise/copilot/policies/copilot_in_the_cloud/organizations");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"organizations\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void removeOrganizationsFromEnterpriseCopilotInTheCloudPolicy_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().removeOrganizationsFromEnterpriseCopilotInTheCloudPolicy(
                        "enterprise",
                        CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void removeOrganizationsFromEnterpriseCopilotInTheCloudPolicy_shouldRefuseNull_whenPayloadIsNull()
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.removeOrganizationsFromEnterpriseCopilotInTheCloudPolicy("enterprise", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void removeOrganizationsFromEnterpriseCopilotInTheCloudPolicy_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();
        final GitHubRemoveOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload payload =
                CopilotCatalogFixtures.removeOrganizationsFromEnterpriseCopilotInTheCloudPolicyPayload();

        final Throwable thrown =
                catchThrowable(() -> api.removeOrganizationsFromEnterpriseCopilotInTheCloudPolicy(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("enterprise");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCopilotCodingAgentPermissionsOrganization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCopilotCodingAgentPermissionsOrganization("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCopilotCodingAgentPermissionsOrganization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCopilotCodingAgentPermissionsOrganization("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCopilotCodingAgentPermissionsOrganization_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubGetCopilotCodingAgentPermissionsOrganizationResponse.class,
                                "get-copilot-coding-agent-permissions-organization-response.json")));

        final GitHubGetCopilotCodingAgentPermissionsOrganizationResponse result =
                api().getCopilotCodingAgentPermissionsOrganization("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result)
                    .isEqualTo(CopilotCatalogFixtures.getCopilotCodingAgentPermissionsOrganizationResponse());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/copilot/coding-agent/permissions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCopilotCodingAgentPermissionsOrganization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().getCopilotCodingAgentPermissionsOrganization("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCopilotCodingAgentPermissionsOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCopilotCodingAgentPermissionsOrganization(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setCopilotCodingAgentPermissionsOrganization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setCopilotCodingAgentPermissionsOrganization(
                "org", CopilotCatalogFixtures.setCopilotCodingAgentPermissionsOrganizationPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setCopilotCodingAgentPermissionsOrganization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(() -> otherFlavor.setCopilotCodingAgentPermissionsOrganization(
                "org", CopilotCatalogFixtures.setCopilotCodingAgentPermissionsOrganizationPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setCopilotCodingAgentPermissionsOrganization_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setCopilotCodingAgentPermissionsOrganization(
                        "org", CopilotCatalogFixtures.setCopilotCodingAgentPermissionsOrganizationPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/copilot/coding-agent/permissions");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"enabled_repositories\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setCopilotCodingAgentPermissionsOrganization_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setCopilotCodingAgentPermissionsOrganization(
                        "org", CopilotCatalogFixtures.setCopilotCodingAgentPermissionsOrganizationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setCopilotCodingAgentPermissionsOrganization_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();

        final Throwable thrown = catchThrowable(() -> api.setCopilotCodingAgentPermissionsOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setCopilotCodingAgentPermissionsOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();
        final GitHubSetCopilotCodingAgentPermissionsOrganizationPayload payload =
                CopilotCatalogFixtures.setCopilotCodingAgentPermissionsOrganizationPayload();

        final Throwable thrown = catchThrowable(() -> api.setCopilotCodingAgentPermissionsOrganization(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCopilotCodingAgentSelectedRepositoriesForOrganization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listCopilotCodingAgentSelectedRepositoriesForOrganization("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listCopilotCodingAgentSelectedRepositoriesForOrganization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.listCopilotCodingAgentSelectedRepositoriesForOrganization("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listCopilotCodingAgentSelectedRepositoriesForOrganization_shouldReturnTheFirstPage_whenCalledWithTheDefaults()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponse.class,
                                "list-copilot-coding-agent-selected-repositories-for-organization-response.json")));

        final GitHubPage<GitHubMinimalRepository> page =
                api().listCopilotCodingAgentSelectedRepositoriesForOrganization("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CopilotCatalogFixtures.listCopilotCodingAgentSelectedRepositoriesForOrganizationResponse()
                                    .repositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/copilot/coding-agent/permissions/repositories");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listCopilotCodingAgentSelectedRepositoriesForOrganization_shouldReturnTheFirstPage_whenAPageRequestIsGiven()
            throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListCopilotCodingAgentSelectedRepositoriesForOrganizationResponse.class,
                                "list-copilot-coding-agent-selected-repositories-for-organization-response.json")));

        final GitHubPage<GitHubMinimalRepository> page =
                api().listCopilotCodingAgentSelectedRepositoriesForOrganization("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            CopilotCatalogFixtures.listCopilotCodingAgentSelectedRepositoriesForOrganizationResponse()
                                    .repositories());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/copilot/coding-agent/permissions/repositories");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listCopilotCodingAgentSelectedRepositoriesForOrganization_shouldRefuseNull_whenRequestIsNull()
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listCopilotCodingAgentSelectedRepositoriesForOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listCopilotCodingAgentSelectedRepositoriesForOrganization_shouldRefuse_whenThePageRequestKindIsUnsupported()
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown =
                catchThrowable(() -> api.listCopilotCodingAgentSelectedRepositoriesForOrganization("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("does not accept a CURSOR page request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCopilotCodingAgentSelectedRepositoriesForOrganization_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listCopilotCodingAgentSelectedRepositoriesForOrganization(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void setCopilotCodingAgentSelectedRepositoriesForOrganization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.setCopilotCodingAgentSelectedRepositoriesForOrganization(
                        "org",
                        CopilotCatalogFixtures.setCopilotCodingAgentSelectedRepositoriesForOrganizationPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void setCopilotCodingAgentSelectedRepositoriesForOrganization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown =
                catchThrowable(() -> otherFlavor.setCopilotCodingAgentSelectedRepositoriesForOrganization(
                        "org",
                        CopilotCatalogFixtures.setCopilotCodingAgentSelectedRepositoriesForOrganizationPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void setCopilotCodingAgentSelectedRepositoriesForOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().setCopilotCodingAgentSelectedRepositoriesForOrganization(
                        "org",
                        CopilotCatalogFixtures.setCopilotCodingAgentSelectedRepositoriesForOrganizationPayload());

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/copilot/coding-agent/permissions/repositories");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"selected_repository_ids\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void setCopilotCodingAgentSelectedRepositoriesForOrganization_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().setCopilotCodingAgentSelectedRepositoriesForOrganization(
                        "org",
                        CopilotCatalogFixtures.setCopilotCodingAgentSelectedRepositoriesForOrganizationPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void setCopilotCodingAgentSelectedRepositoriesForOrganization_shouldRefuseNull_whenPayloadIsNull()
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.setCopilotCodingAgentSelectedRepositoriesForOrganization("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void setCopilotCodingAgentSelectedRepositoriesForOrganization_shouldRefuse_whenAPathVariableIsBlank(
            final String value) throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();
        final GitHubSetCopilotCodingAgentSelectedRepositoriesForOrganizationPayload payload =
                CopilotCatalogFixtures.setCopilotCodingAgentSelectedRepositoriesForOrganizationPayload();

        final Throwable thrown =
                catchThrowable(() -> api.setCopilotCodingAgentSelectedRepositoriesForOrganization(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void enableCopilotCodingAgentForRepositoryInOrganization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.enableCopilotCodingAgentForRepositoryInOrganization("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void enableCopilotCodingAgentForRepositoryInOrganization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.enableCopilotCodingAgentForRepositoryInOrganization("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void enableCopilotCodingAgentForRepositoryInOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().enableCopilotCodingAgentForRepositoryInOrganization("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/copilot/coding-agent/permissions/repositories/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void enableCopilotCodingAgentForRepositoryInOrganization_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().enableCopilotCodingAgentForRepositoryInOrganization("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void enableCopilotCodingAgentForRepositoryInOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.enableCopilotCodingAgentForRepositoryInOrganization(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void disableCopilotCodingAgentForRepositoryInOrganization_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.disableCopilotCodingAgentForRepositoryInOrganization("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void disableCopilotCodingAgentForRepositoryInOrganization_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi otherFlavor =
                new GitHubCopilotCodingAgentManagementApi(GitHubApiTestClients.caller(transport, GitHubFlavor.GHES));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.disableCopilotCodingAgentForRepositoryInOrganization("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void disableCopilotCodingAgentForRepositoryInOrganization_shouldSendTheRequest_whenResponseIsNoContent()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().disableCopilotCodingAgentForRepositoryInOrganization("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/copilot/coding-agent/permissions/repositories/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void disableCopilotCodingAgentForRepositoryInOrganization_shouldThrowNotFound_whenResponseIsNotFound()
            throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown =
                catchThrowable(() -> api().disableCopilotCodingAgentForRepositoryInOrganization("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void disableCopilotCodingAgentForRepositoryInOrganization_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubCopilotCodingAgentManagementApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.disableCopilotCodingAgentForRepositoryInOrganization(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
