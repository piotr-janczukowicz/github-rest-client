package io.github.piotr_janczukowicz.github.api.organizations;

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
import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubOrganizationsCustomRolesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubOrganizationsCustomRolesApi api() {
        return new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubOrganizationsCustomRolesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listCustomRoles_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCustomRoles("organization_id"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listCustomRoles_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCustomRoles("organization_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listCustomRoles_shouldThrowUnsupportedOperation_whenCalled() throws Exception {
        final Throwable thrown = catchThrowable(() -> api().listCustomRoles("organization_id"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listCustomRepoRoles_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCustomRepoRoles("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listCustomRepoRoles_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listCustomRepoRoles("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listCustomRepoRoles_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubListCustomRepoRolesResponse.class, "list-custom-repo-roles-response.json")));

        final GitHubListCustomRepoRolesResponse result = api().listCustomRepoRoles("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.listCustomRepoRolesResponse());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/custom-repository-roles");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listCustomRepoRoles_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listCustomRepoRoles("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listCustomRepoRoles_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsCustomRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listCustomRepoRoles(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createCustomRepoRole_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.createCustomRepoRole("org", OrganizationsCatalogFixtures.createCustomRepoRolePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createCustomRepoRole_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() ->
                otherFlavor.createCustomRepoRole("org", OrganizationsCatalogFixtures.createCustomRepoRolePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createCustomRepoRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationCustomRepositoryRole.class,
                                "organization-custom-repository-role.json")));

        final GitHubOrganizationCustomRepositoryRole result =
                api().createCustomRepoRole("org", OrganizationsCatalogFixtures.createCustomRepoRolePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationCustomRepositoryRole());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /orgs/org/custom-repository-roles");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createCustomRepoRole_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createCustomRepoRole("org", OrganizationsCatalogFixtures.createCustomRepoRolePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createCustomRepoRole_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsCustomRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createCustomRepoRole("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createCustomRepoRole_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsCustomRolesApi api = api();
        final GitHubCreateCustomRepoRolePayload payload = OrganizationsCatalogFixtures.createCustomRepoRolePayload();

        final Throwable thrown = catchThrowable(() -> api.createCustomRepoRole(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCustomRepoRole_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCustomRepoRole("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCustomRepoRole_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCustomRepoRole("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCustomRepoRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationCustomRepositoryRole.class,
                                "organization-custom-repository-role.json")));

        final Optional<GitHubOrganizationCustomRepositoryRole> result = api().getCustomRepoRole("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(OrganizationsCatalogFixtures.organizationCustomRepositoryRole());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/custom-repository-roles/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCustomRepoRole_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubOrganizationCustomRepositoryRole> result = api().getCustomRepoRole("org", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCustomRepoRole_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsCustomRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCustomRepoRole(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateCustomRepoRole_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateCustomRepoRole(
                "org", 3_000_000_000L, OrganizationsCatalogFixtures.updateCustomRepoRolePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateCustomRepoRole_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateCustomRepoRole(
                "org", 3_000_000_000L, OrganizationsCatalogFixtures.updateCustomRepoRolePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateCustomRepoRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationCustomRepositoryRole.class,
                                "organization-custom-repository-role.json")));

        final GitHubOrganizationCustomRepositoryRole result = api().updateCustomRepoRole(
                        "org", 3_000_000_000L, OrganizationsCatalogFixtures.updateCustomRepoRolePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationCustomRepositoryRole());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/custom-repository-roles/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateCustomRepoRole_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateCustomRepoRole(
                        "org", 3_000_000_000L, OrganizationsCatalogFixtures.updateCustomRepoRolePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateCustomRepoRole_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsCustomRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateCustomRepoRole("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateCustomRepoRole_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsCustomRolesApi api = api();
        final GitHubUpdateCustomRepoRolePayload payload = OrganizationsCatalogFixtures.updateCustomRepoRolePayload();

        final Throwable thrown = catchThrowable(() -> api.updateCustomRepoRole(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteCustomRepoRole_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteCustomRepoRole("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteCustomRepoRole_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteCustomRepoRole("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteCustomRepoRole_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteCustomRepoRole("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/custom-repository-roles/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteCustomRepoRole_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteCustomRepoRole("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteCustomRepoRole_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsCustomRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteCustomRepoRole(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createCustomRole_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createCustomRole("org", OrganizationsCatalogFixtures.createCustomRolePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createCustomRole_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(
                () -> otherFlavor.createCustomRole("org", OrganizationsCatalogFixtures.createCustomRolePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createCustomRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationCustomRepositoryRole.class,
                                "organization-custom-repository-role.json")));

        final GitHubOrganizationCustomRepositoryRole result =
                api().createCustomRole("org", OrganizationsCatalogFixtures.createCustomRolePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationCustomRepositoryRole());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /orgs/org/custom_roles");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createCustomRole_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(
                () -> api().createCustomRole("org", OrganizationsCatalogFixtures.createCustomRolePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createCustomRole_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsCustomRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createCustomRole("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createCustomRole_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsCustomRolesApi api = api();
        final GitHubCreateCustomRolePayload payload = OrganizationsCatalogFixtures.createCustomRolePayload();

        final Throwable thrown = catchThrowable(() -> api.createCustomRole(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getCustomRole_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCustomRole("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void getCustomRole_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.getCustomRole("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void getCustomRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationCustomRepositoryRole.class,
                                "organization-custom-repository-role.json")));

        final Optional<GitHubOrganizationCustomRepositoryRole> result = api().getCustomRole("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(OrganizationsCatalogFixtures.organizationCustomRepositoryRole());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/custom_roles/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getCustomRole_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubOrganizationCustomRepositoryRole> result = api().getCustomRole("org", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getCustomRole_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsCustomRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getCustomRole(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void updateCustomRole_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateCustomRole(
                "org", 3_000_000_000L, OrganizationsCatalogFixtures.updateCustomRolePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateCustomRole_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateCustomRole(
                "org", 3_000_000_000L, OrganizationsCatalogFixtures.updateCustomRolePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateCustomRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(
                                GitHubOrganizationCustomRepositoryRole.class,
                                "organization-custom-repository-role.json")));

        final GitHubOrganizationCustomRepositoryRole result =
                api().updateCustomRole("org", 3_000_000_000L, OrganizationsCatalogFixtures.updateCustomRolePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationCustomRepositoryRole());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /orgs/org/custom_roles/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateCustomRole_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() ->
                api().updateCustomRole("org", 3_000_000_000L, OrganizationsCatalogFixtures.updateCustomRolePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateCustomRole_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsCustomRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateCustomRole("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateCustomRole_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsCustomRolesApi api = api();
        final GitHubUpdateCustomRolePayload payload = OrganizationsCatalogFixtures.updateCustomRolePayload();

        final Throwable thrown = catchThrowable(() -> api.updateCustomRole(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteCustomRole_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteCustomRole("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteCustomRole_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteCustomRole("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteCustomRole_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteCustomRole("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("DELETE /orgs/org/custom_roles/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteCustomRole_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteCustomRole("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteCustomRole_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsCustomRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteCustomRole(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listFineGrainedPermissions_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listFineGrainedPermissions("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listFineGrainedPermissions_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listFineGrainedPermissions("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listFineGrainedPermissions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubRepositoryFineGrainedPermission.class,
                                        "repository-fine-grained-permission.json")
                                + "]"));

        final List<GitHubRepositoryFineGrainedPermission> result = api().listFineGrainedPermissions("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(OrganizationsCatalogFixtures.repositoryFineGrainedPermission());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/fine_grained_permissions");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listFineGrainedPermissions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsCustomRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listFineGrainedPermissions(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listRepoFineGrainedPermissions_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listRepoFineGrainedPermissions("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listRepoFineGrainedPermissions_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsCustomRolesApi otherFlavor =
                new GitHubOrganizationsCustomRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listRepoFineGrainedPermissions("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listRepoFineGrainedPermissions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubRepositoryFineGrainedPermission.class,
                                        "repository-fine-grained-permission.json")
                                + "]"));

        final List<GitHubRepositoryFineGrainedPermission> result = api().listRepoFineGrainedPermissions("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(OrganizationsCatalogFixtures.repositoryFineGrainedPermission());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/repository-fine-grained-permissions");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listRepoFineGrainedPermissions_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsCustomRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listRepoFineGrainedPermissions(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
