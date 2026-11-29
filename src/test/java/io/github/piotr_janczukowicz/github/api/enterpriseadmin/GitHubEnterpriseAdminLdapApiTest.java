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
class GitHubEnterpriseAdminLdapApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubEnterpriseAdminLdapApi api() {
        return new GitHubEnterpriseAdminLdapApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubEnterpriseAdminLdapApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void updateLdapMappingForTeam_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminLdapApi otherFlavor =
                new GitHubEnterpriseAdminLdapApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateLdapMappingForTeam(
                3_000_000_000L, EnterpriseAdminCatalogFixtures.updateLdapMappingForTeamPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateLdapMappingForTeam_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminLdapApi otherFlavor =
                new GitHubEnterpriseAdminLdapApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateLdapMappingForTeam(
                3_000_000_000L, EnterpriseAdminCatalogFixtures.updateLdapMappingForTeamPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateLdapMappingForTeam_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubLdapMappingTeam.class, "ldap-mapping-team.json")));

        final GitHubLdapMappingTeam result = api().updateLdapMappingForTeam(
                        3_000_000_000L, EnterpriseAdminCatalogFixtures.updateLdapMappingForTeamPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.ldapMappingTeam());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /admin/ldap/teams/3000000000/mapping");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"ldap_dn\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateLdapMappingForTeam_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateLdapMappingForTeam(
                        3_000_000_000L, EnterpriseAdminCatalogFixtures.updateLdapMappingForTeamPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateLdapMappingForTeam_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminLdapApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateLdapMappingForTeam(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void syncLdapMappingForTeam_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminLdapApi otherFlavor =
                new GitHubEnterpriseAdminLdapApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.syncLdapMappingForTeam(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void syncLdapMappingForTeam_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminLdapApi otherFlavor =
                new GitHubEnterpriseAdminLdapApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.syncLdapMappingForTeam(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void syncLdapMappingForTeam_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubSyncLdapMappingForTeam.class, "sync-ldap-mapping-for-team.json")));

        final GitHubSyncLdapMappingForTeam result = api().syncLdapMappingForTeam(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.syncLdapMappingForTeam());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /admin/ldap/teams/3000000000/sync");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void syncLdapMappingForTeam_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().syncLdapMappingForTeam(3_000_000_000L));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateLdapMappingForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminLdapApi otherFlavor =
                new GitHubEnterpriseAdminLdapApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateLdapMappingForUser(
                "username", EnterpriseAdminCatalogFixtures.updateLdapMappingForUserPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void updateLdapMappingForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminLdapApi otherFlavor =
                new GitHubEnterpriseAdminLdapApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.updateLdapMappingForUser(
                "username", EnterpriseAdminCatalogFixtures.updateLdapMappingForUserPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void updateLdapMappingForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubLdapMappingUser.class, "ldap-mapping-user.json")));

        final GitHubLdapMappingUser result = api().updateLdapMappingForUser(
                        "username", EnterpriseAdminCatalogFixtures.updateLdapMappingForUserPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.ldapMappingUser());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("PATCH /admin/ldap/users/username/mapping");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"ldap_dn\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void updateLdapMappingForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().updateLdapMappingForUser(
                        "username", EnterpriseAdminCatalogFixtures.updateLdapMappingForUserPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void updateLdapMappingForUser_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubEnterpriseAdminLdapApi api = api();

        final Throwable thrown = catchThrowable(() -> api.updateLdapMappingForUser("username", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void updateLdapMappingForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminLdapApi api = api();
        final GitHubUpdateLdapMappingForUserPayload payload =
                EnterpriseAdminCatalogFixtures.updateLdapMappingForUserPayload();

        final Throwable thrown = catchThrowable(() -> api.updateLdapMappingForUser(value, payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void syncLdapMappingForUser_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubEnterpriseAdminLdapApi otherFlavor =
                new GitHubEnterpriseAdminLdapApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.syncLdapMappingForUser("username"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void syncLdapMappingForUser_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubEnterpriseAdminLdapApi otherFlavor =
                new GitHubEnterpriseAdminLdapApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.syncLdapMappingForUser("username"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void syncLdapMappingForUser_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(
                        200,
                        FileUtils.readString(GitHubSyncLdapMappingForUser.class, "sync-ldap-mapping-for-user.json")));

        final GitHubSyncLdapMappingForUser result = api().syncLdapMappingForUser("username");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(EnterpriseAdminCatalogFixtures.syncLdapMappingForUser());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("POST /admin/ldap/users/username/sync");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void syncLdapMappingForUser_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().syncLdapMappingForUser("username"));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void syncLdapMappingForUser_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubEnterpriseAdminLdapApi api = api();

        final Throwable thrown = catchThrowable(() -> api.syncLdapMappingForUser(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("username");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
