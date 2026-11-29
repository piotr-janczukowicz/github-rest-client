package io.github.piotr_janczukowicz.github.api.teams;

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
import java.util.Optional;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

@UnitTest
class GitHubTeamsTeamSyncApiTest {

    private final HttpTransport transport = HttpTransportMocks.mock();

    private GitHubTeamsTeamSyncApi api() {
        return new GitHubTeamsTeamSyncApi(GitHubApiTestClients.caller(transport));
    }

    @Test
    void constructor_shouldRefuseNull_whenCallerIsNull() {
        final Throwable thrown = catchThrowable(() -> new GitHubTeamsTeamSyncApi(null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("caller");
    }

    @Test
    void listIdpGroupsForOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubTeamsTeamSyncApi otherFlavor =
                new GitHubTeamsTeamSyncApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listIdpGroupsForOrg("org"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listIdpGroupsForOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubTeamsTeamSyncApi otherFlavor =
                new GitHubTeamsTeamSyncApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listIdpGroupsForOrg("org"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listIdpGroupsForOrg_shouldReturnTheFirstPage_whenCalledWithTheDefaults() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGroupMapping.class, "group-mapping.json")));

        final GitHubPage<GitHubGroupMappingGroup> page = api().listIdpGroupsForOrg("org");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            TeamsCatalogFixtures.groupMapping().groups());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/team-sync/groups");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
        });
    }

    @Test
    void listIdpGroupsForOrg_shouldReturnTheFirstPage_whenAFilterIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGroupMapping.class, "group-mapping.json")));

        final GitHubPage<GitHubGroupMappingGroup> page =
                api().listIdpGroupsForOrg("org", TeamsCatalogFixtures.listIdpGroupsForOrgFilter());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            TeamsCatalogFixtures.groupMapping().groups());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/team-sync/groups");
            softly.assertThat(request.uri()).hasParameter("page", "1");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listIdpGroupsForOrg_shouldReturnTheFirstPage_whenAPageRequestIsGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGroupMapping.class, "group-mapping.json")));

        final GitHubPage<GitHubGroupMappingGroup> page =
                api().listIdpGroupsForOrg("org", GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            TeamsCatalogFixtures.groupMapping().groups());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/team-sync/groups");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
        });
    }

    @Test
    void listIdpGroupsForOrg_shouldReturnTheFirstPage_whenAFilterAndAPageRequestAreGiven() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGroupMapping.class, "group-mapping.json")));

        final GitHubPage<GitHubGroupMappingGroup> page = api().listIdpGroupsForOrg(
                        "org", TeamsCatalogFixtures.listIdpGroupsForOrgFilter(), GitHubPageNumberRequest.of(2));
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(page.items())
                    .containsExactlyElementsOf(
                            TeamsCatalogFixtures.groupMapping().groups());
            softly.assertThat(GitHubApiTestClients.line(request)).isEqualTo("GET /orgs/org/team-sync/groups");
            softly.assertThat(request.uri()).hasParameter("per_page", "100");
            softly.assertThat(request.uri()).hasParameter("page", "2");
            softly.assertThat(request.uri()).hasParameter("q", "q");
        });
    }

    @Test
    void listIdpGroupsForOrg_shouldRefuseNull_whenFilterIsNull() throws Exception {
        final GitHubTeamsTeamSyncApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.listIdpGroupsForOrg("org", (GitHubListIdpGroupsForOrgFilter) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("filter");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listIdpGroupsForOrg_shouldRefuseNull_whenRequestIsNull() throws Exception {
        final GitHubTeamsTeamSyncApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listIdpGroupsForOrg("org", (GitHubPageRequest) null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listIdpGroupsForOrg_shouldRefuse_whenThePageRequestKindIsUnsupported() throws Exception {
        final GitHubTeamsTeamSyncApi api = api();
        final GitHubPageRequest request = GitHubPageRequest.byCursor();

        final Throwable thrown = catchThrowable(() -> api.listIdpGroupsForOrg("org", request));

        assertThat(thrown)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("unsupported pagination request");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listIdpGroupsForOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamsTeamSyncApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listIdpGroupsForOrg(value));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listIdpGroupsInOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubTeamsTeamSyncApi otherFlavor =
                new GitHubTeamsTeamSyncApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listIdpGroupsInOrg("org", "team_slug"));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listIdpGroupsInOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubTeamsTeamSyncApi otherFlavor =
                new GitHubTeamsTeamSyncApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listIdpGroupsInOrg("org", "team_slug"));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listIdpGroupsInOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGroupMapping.class, "group-mapping.json")));

        final Optional<GitHubGroupMapping> result = api().listIdpGroupsInOrg("org", "team_slug");
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(TeamsCatalogFixtures.groupMapping());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /orgs/org/teams/team_slug/team-sync/group-mappings");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listIdpGroupsInOrg_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGroupMapping> result = api().listIdpGroupsInOrg("org", "team_slug");

        assertThat(result).isEmpty();
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void listIdpGroupsInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value) throws Exception {
        final GitHubTeamsTeamSyncApi api = api();

        final Throwable thrown = catchThrowable(() -> api.listIdpGroupsInOrg(value, "team_slug"));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void createOrUpdateIdpGroupConnectionsInOrg_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubTeamsTeamSyncApi otherFlavor =
                new GitHubTeamsTeamSyncApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createOrUpdateIdpGroupConnectionsInOrg(
                "org", "team_slug", TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsInOrgPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createOrUpdateIdpGroupConnectionsInOrg_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubTeamsTeamSyncApi otherFlavor =
                new GitHubTeamsTeamSyncApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createOrUpdateIdpGroupConnectionsInOrg(
                "org", "team_slug", TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsInOrgPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createOrUpdateIdpGroupConnectionsInOrg_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGroupMapping.class, "group-mapping.json")));

        final GitHubGroupMapping result = api().createOrUpdateIdpGroupConnectionsInOrg(
                        "org", "team_slug", TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsInOrgPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(TeamsCatalogFixtures.groupMapping());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /orgs/org/teams/team_slug/team-sync/group-mappings");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"groups\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOrUpdateIdpGroupConnectionsInOrg_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createOrUpdateIdpGroupConnectionsInOrg(
                        "org", "team_slug", TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsInOrgPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createOrUpdateIdpGroupConnectionsInOrg_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubTeamsTeamSyncApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createOrUpdateIdpGroupConnectionsInOrg("org", "team_slug", null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", " "})
    void createOrUpdateIdpGroupConnectionsInOrg_shouldRefuse_whenAPathVariableIsBlank(final String value)
            throws Exception {
        final GitHubTeamsTeamSyncApi api = api();
        final GitHubCreateOrUpdateIdpGroupConnectionsInOrgPayload payload =
                TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsInOrgPayload();

        final Throwable thrown =
                catchThrowable(() -> api.createOrUpdateIdpGroupConnectionsInOrg(value, "team_slug", payload));

        assertThat(thrown).isInstanceOf(IllegalArgumentException.class).hasMessageContaining("org");
        GitHubApiTestClients.verifyNoRequest(transport);
    }

    @Test
    void listIdpGroupsForLegacy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubTeamsTeamSyncApi otherFlavor =
                new GitHubTeamsTeamSyncApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listIdpGroupsForLegacy(3_000_000_000L));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void listIdpGroupsForLegacy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation() throws Exception {
        final GitHubTeamsTeamSyncApi otherFlavor =
                new GitHubTeamsTeamSyncApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.listIdpGroupsForLegacy(3_000_000_000L));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void listIdpGroupsForLegacy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGroupMapping.class, "group-mapping.json")));

        final Optional<GitHubGroupMapping> result = api().listIdpGroupsForLegacy(3_000_000_000L);
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).contains(TeamsCatalogFixtures.groupMapping());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("GET /teams/3000000000/team-sync/group-mappings");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).isEmpty();
        });
    }

    @Test
    void listIdpGroupsForLegacy_shouldReturnEmpty_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Optional<GitHubGroupMapping> result = api().listIdpGroupsForLegacy(3_000_000_000L);

        assertThat(result).isEmpty();
    }

    @Test
    void createOrUpdateIdpGroupConnectionsLegacy_shouldRefuse_whenTheFlavorHasNoSuchOperation() {
        final GitHubTeamsTeamSyncApi otherFlavor =
                new GitHubTeamsTeamSyncApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createOrUpdateIdpGroupConnectionsLegacy(
                3_000_000_000L, TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsLegacyPayload()));

        assertThat(thrown).isInstanceOf(UnsupportedOperationException.class);
    }

    @Test
    void createOrUpdateIdpGroupConnectionsLegacy_shouldSendNoRequest_whenTheFlavorHasNoSuchOperation()
            throws Exception {
        final GitHubTeamsTeamSyncApi otherFlavor =
                new GitHubTeamsTeamSyncApi(GitHubApiTestClients.caller(transport, GitHubFlavor.CLOUD));

        final Throwable thrown = catchThrowable(() -> otherFlavor.createOrUpdateIdpGroupConnectionsLegacy(
                3_000_000_000L, TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsLegacyPayload()));

        GitHubApiTestClients.verifyNoRequest(transport);
        assertThat(thrown).isNotNull();
    }

    @Test
    void createOrUpdateIdpGroupConnectionsLegacy_shouldReturnTheResource_whenResponseIsOk() throws Exception {
        when(transport.execute(any()))
                .thenReturn(response(200, FileUtils.readString(GitHubGroupMapping.class, "group-mapping.json")));

        final GitHubGroupMapping result = api().createOrUpdateIdpGroupConnectionsLegacy(
                        3_000_000_000L, TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsLegacyPayload());
        final HttpRequest request = GitHubApiTestClients.singleRequest(transport);

        assertSoftly(softly -> {
            softly.assertThat(result).isEqualTo(TeamsCatalogFixtures.groupMapping());
            softly.assertThat(GitHubApiTestClients.line(request))
                    .isEqualTo("PATCH /teams/3000000000/team-sync/group-mappings");
            softly.assertThat(GitHubApiTestClients.bodyText(request)).contains("\"groups\":");
            softly.assertThat(request.headers().get("Content-Type")).contains("application/json");
        });
    }

    @Test
    void createOrUpdateIdpGroupConnectionsLegacy_shouldThrowNotFound_whenResponseIsNotFound() throws Exception {
        when(transport.execute(any())).thenReturn(response(404, null));

        final Throwable thrown = catchThrowable(() -> api().createOrUpdateIdpGroupConnectionsLegacy(
                        3_000_000_000L, TeamsCatalogFixtures.createOrUpdateIdpGroupConnectionsLegacyPayload()));

        assertThat(thrown).isInstanceOf(GitHubNotFoundException.class);
    }

    @Test
    void createOrUpdateIdpGroupConnectionsLegacy_shouldRefuseNull_whenPayloadIsNull() throws Exception {
        final GitHubTeamsTeamSyncApi api = api();

        final Throwable thrown =
                catchThrowable(() -> api.createOrUpdateIdpGroupConnectionsLegacy(3_000_000_000L, null));

        assertThat(thrown).isInstanceOf(NullPointerException.class).hasMessageContaining("payload");
        GitHubApiTestClients.verifyNoRequest(transport);
    }
}
