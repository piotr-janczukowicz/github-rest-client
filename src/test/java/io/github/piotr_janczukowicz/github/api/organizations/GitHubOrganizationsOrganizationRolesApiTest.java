package io.github.piotr_janczukowicz.github.api.organizations;

import static io.github.piotr_janczukowicz.test.http.HttpResponses.response;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.catchThrowable;
import static org.assertj.core.api.SoftAssertions.assertSoftly;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubOrganizationsOrganizationRolesApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubOrganizationsOrganizationRolesApi api() {
        return new GitHubOrganizationsOrganizationRolesApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubOrganizationsOrganizationRolesApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listOrgRoles_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200, FileUtils.readString(GitHubOrganizationRolesPage.class, "organization-roles-page.json")));

        final GitHubOrganizationRolesPage result = api().listOrgRoles("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationRolesPage());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/organization-roles");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listOrgRoles_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().listOrgRoles("org"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listOrgRoles_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgRoles(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revokeAllOrgRolesTeam_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().revokeAllOrgRolesTeam("org", "team_slug");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/organization-roles/teams/team_slug");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void revokeAllOrgRolesTeam_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().revokeAllOrgRolesTeam("org", "team_slug"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void revokeAllOrgRolesTeam_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revokeAllOrgRolesTeam(value, "team_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void assignTeamToOrgRole_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().assignTeamToOrgRole("org", "team_slug", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/organization-roles/teams/team_slug/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void assignTeamToOrgRole_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().assignTeamToOrgRole("org", "team_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void assignTeamToOrgRole_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.assignTeamToOrgRole(value, "team_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revokeOrgRoleTeam_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().revokeOrgRoleTeam("org", "team_slug", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/organization-roles/teams/team_slug/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void revokeOrgRoleTeam_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().revokeOrgRoleTeam("org", "team_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void revokeOrgRoleTeam_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revokeOrgRoleTeam(value, "team_slug", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revokeAllOrgRolesUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().revokeAllOrgRolesUser("org", "username");

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/organization-roles/users/username");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void revokeAllOrgRolesUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().revokeAllOrgRolesUser("org", "username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void revokeAllOrgRolesUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revokeAllOrgRolesUser(value, "username"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void assignUserToOrgRole_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().assignUserToOrgRole("org", "username", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PUT /orgs/org/organization-roles/users/username/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void assignUserToOrgRole_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().assignUserToOrgRole("org", "username", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void assignUserToOrgRole_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.assignUserToOrgRole(value, "username", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void revokeOrgRoleUser_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().revokeOrgRoleUser("org", "username", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/organization-roles/users/username/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void revokeOrgRoleUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().revokeOrgRoleUser("org", "username", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void revokeOrgRoleUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.revokeOrgRoleUser(value, "username", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void getOrgRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubOrganizationRole.class, "organization-role.json")));

        final Optional<GitHubOrganizationRole> result = api().getOrgRole("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(OrganizationsCatalogFixtures.organizationRole());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/organization-roles/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void getOrgRole_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubOrganizationRole> result = api().getOrgRole("org", 3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void getOrgRole_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.getOrgRole(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgRoleTeams_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubTeamRoleAssignment.class, "team-role-assignment.json") + "]"));

        final GitHubPage<GitHubTeamRoleAssignment> page = api().listOrgRoleTeams("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.teamRoleAssignment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/organization-roles/3000000000/teams");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listOrgRoleTeams_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubTeamRoleAssignment.class, "team-role-assignment.json") + "]"));

        final GitHubPage<GitHubTeamRoleAssignment> page =
                api().listOrgRoleTeams("org", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.teamRoleAssignment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/organization-roles/3000000000/teams");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listOrgRoleTeams_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgRoleTeams("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgRoleTeams_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listOrgRoleTeams("org", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("unsupported pagination request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listOrgRoleTeams_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgRoleTeams(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgRoleUsers_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubUserRoleAssignment.class, "user-role-assignment.json") + "]"));

        final GitHubPage<GitHubUserRoleAssignment> page = api().listOrgRoleUsers("org", 3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.userRoleAssignment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/organization-roles/3000000000/users");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listOrgRoleUsers_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "[" + FileUtils.readString(GitHubUserRoleAssignment.class, "user-role-assignment.json") + "]"));

        final GitHubPage<GitHubUserRoleAssignment> page =
                api().listOrgRoleUsers("org", 3_000_000_000L, GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items()).containsExactly(OrganizationsCatalogFixtures.userRoleAssignment());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/organization-roles/3000000000/users");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listOrgRoleUsers_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgRoleUsers("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrgRoleUsers_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listOrgRoleUsers("org", 3_000_000_000L, request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("unsupported pagination request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listOrgRoleUsers_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrgRoleUsers(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listOrganizationFineGrainedPermissions_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsOrganizationRolesApi otherFlavor =
                new GitHubOrganizationsOrganizationRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listOrganizationFineGrainedPermissions("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listOrganizationFineGrainedPermissions_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsOrganizationRolesApi otherFlavor =
                new GitHubOrganizationsOrganizationRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listOrganizationFineGrainedPermissions("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listOrganizationFineGrainedPermissions_shouldReturnTheItems_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        "["
                                + FileUtils.readString(
                                        GitHubOrganizationFineGrainedPermission.class,
                                        "organization-fine-grained-permission.json")
                                + "]"));

        final List<GitHubOrganizationFineGrainedPermission> result =
                api().listOrganizationFineGrainedPermissions("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).containsExactly(OrganizationsCatalogFixtures.organizationFineGrainedPermission());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/organization-fine-grained-permissions");
        });
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listOrganizationFineGrainedPermissions_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listOrganizationFineGrainedPermissions(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createCustomOrganizationRole_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsOrganizationRolesApi otherFlavor =
                new GitHubOrganizationsOrganizationRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createCustomOrganizationRole(
                "org", OrganizationsCatalogFixtures.createCustomOrganizationRolePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createCustomOrganizationRole_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsOrganizationRolesApi otherFlavor =
                new GitHubOrganizationsOrganizationRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createCustomOrganizationRole(
                "org", OrganizationsCatalogFixtures.createCustomOrganizationRolePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createCustomOrganizationRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubOrganizationRole.class, "organization-role.json")));

        final GitHubOrganizationRole result = api().createCustomOrganizationRole(
                        "org", OrganizationsCatalogFixtures.createCustomOrganizationRolePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationRole());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /orgs/org/organization-roles");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createCustomOrganizationRole_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createCustomOrganizationRole(
                        "org", OrganizationsCatalogFixtures.createCustomOrganizationRolePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createCustomOrganizationRole_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.createCustomOrganizationRole("org", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createCustomOrganizationRole_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();
        final GitHubCreateCustomOrganizationRolePayload payload =
                OrganizationsCatalogFixtures.createCustomOrganizationRolePayload();

        final Throwable thrown = catchThrowable(() -> api.createCustomOrganizationRole(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void patchCustomOrganizationRole_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsOrganizationRolesApi otherFlavor =
                new GitHubOrganizationsOrganizationRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.patchCustomOrganizationRole(
                "org", 3_000_000_000L, OrganizationsCatalogFixtures.patchCustomOrganizationRolePayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void patchCustomOrganizationRole_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsOrganizationRolesApi otherFlavor =
                new GitHubOrganizationsOrganizationRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.patchCustomOrganizationRole(
                "org", 3_000_000_000L, OrganizationsCatalogFixtures.patchCustomOrganizationRolePayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void patchCustomOrganizationRole_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(
                        response(200, FileUtils.readString(GitHubOrganizationRole.class, "organization-role.json")));

        final GitHubOrganizationRole result = api().patchCustomOrganizationRole(
                        "org", 3_000_000_000L, OrganizationsCatalogFixtures.patchCustomOrganizationRolePayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(OrganizationsCatalogFixtures.organizationRole());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/organization-roles/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"name\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void patchCustomOrganizationRole_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().patchCustomOrganizationRole(
                        "org", 3_000_000_000L, OrganizationsCatalogFixtures.patchCustomOrganizationRolePayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void patchCustomOrganizationRole_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.patchCustomOrganizationRole("org", 3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void patchCustomOrganizationRole_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();
        final GitHubPatchCustomOrganizationRolePayload payload =
                OrganizationsCatalogFixtures.patchCustomOrganizationRolePayload();

        final Throwable thrown = catchThrowable(() -> api.patchCustomOrganizationRole(value, 3_000_000_000L, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void deleteCustomOrganizationRole_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubOrganizationsOrganizationRolesApi otherFlavor =
                new GitHubOrganizationsOrganizationRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteCustomOrganizationRole("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void deleteCustomOrganizationRole_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubOrganizationsOrganizationRolesApi otherFlavor =
                new GitHubOrganizationsOrganizationRolesApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.deleteCustomOrganizationRole("org", 3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void deleteCustomOrganizationRole_shouldSendTheRequest_whenResponseIsNoContent() throws Exception {
        when(transport.execute(any())).thenReturn(response(204, null));

        api().deleteCustomOrganizationRole("org", 3_000_000_000L);

        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);
        assertSoftly(softly -> {
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("DELETE /orgs/org/organization-roles/3000000000");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void deleteCustomOrganizationRole_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().deleteCustomOrganizationRole("org", 3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void deleteCustomOrganizationRole_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubOrganizationsOrganizationRolesApi api = api();

        final Throwable thrown = catchThrowable(() -> api.deleteCustomOrganizationRole(value, 3_000_000_000L));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
